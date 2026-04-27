package pages.BedManagement;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.DataGenerator;

public class BookBed {
	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	DataGenerator dataGen;

	public BookBed(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.js = (JavascriptExecutor) driver;
		this.dataGen = new DataGenerator(driver);
	}
	private static List<String> usedBedNumbers = new ArrayList<>();
	public void bookBed(String encounterNo, String dynamicBedNo) {
		// 1. Navigation to Inpatient Ward
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Book Bed']"))).click();
		WebElement inpatientTab = wait.until(
				ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(.,'Inpatient Ward')]")));
		// Inpatient
		js.executeScript("arguments[0].click();", inpatientTab);

		System.out.println("⏳ Scanning for AVAILABLE beds...");
		

		// 2. SEARCH: Scroll Down to look for existing 'AVAILABLE' beds
		WebElement bedToBook = null;
	    boolean bedFound = false;

	    // 2. SEARCH: Scroll Down to look for 'AVAILABLE' beds we haven't used yet
	    for (int i = 0; i < 5; i++) {
	        List<WebElement> availableLabels = driver.findElements(By.xpath("//p[text()='AVAILABLE']"));
	        
	        for (WebElement label : availableLabels) {
	            // Get the Bed ID/Number from the same card
	            WebElement card = label.findElement(By.xpath("./ancestor::div[contains(@id, 'bed_Layout_bedinfo_Card')]"));
	            // Find the bed number text (Assuming it's in a <p> tag inside the card)
	            String foundBedNo = card.findElement(By.xpath(".//p[1]")).getText(); 

	            // ONLY pick this bed if it's NOT in our 'usedBedNumbers' list
	            if (!usedBedNumbers.contains(foundBedNo)) {
	                bedToBook = card;
	                dynamicBedNo = foundBedNo; // Update our tracking variable
	                usedBedNumbers.add(foundBedNo); // Mark it as used immediately
	                bedFound = true;
	                break;
	            }
	        }

	        if (bedFound) break;

	        js.executeScript("window.scrollBy(0, 600);");
	        try { Thread.sleep(1000); } catch (InterruptedException e) {}
	    }

		// 3. DECISION: If no bed found, Scroll UP and CREATE
		if (!bedFound) {
			System.out.println("⚠️ No beds found. Scrolling UP to click ADD BED...");

			String serialBedNo = dataGen.getNextBedSerial();
			dynamicBedNo = serialBedNo;
			System.out.println("🚀 Creating Serial Bed: " + dynamicBedNo);

			// This is the crucial part: Scroll to the top (0,0) so the Add Bed button isn't
			// hidden
			js.executeScript("window.scrollTo(0, 0);");
			try {
				Thread.sleep(800);
			} catch (InterruptedException e) {
			}

			// Call your method to create a new bed
			createNewBed(dynamicBedNo);

			// 4. SEARCH AGAIN: Find the specific bed you just created (e.g., Bed 917)
			System.out.println("🔍 Searching for newly created Bed: " + dynamicBedNo);

			// We scroll down specifically to find your dynamic number
			boolean foundNewBed = false;
			for (int j = 0; j < 6; j++) {
				By newBedXpath = By.xpath(
						"//p[text()='" + dynamicBedNo + "']/ancestor::div[contains(@id, 'bed_Layout_bedinfo_Card')]");
				List<WebElement> newBeds = driver.findElements(newBedXpath);

				if (!newBeds.isEmpty()) {
					bedToBook = newBeds.get(0);
					try { Thread.sleep(500); } catch (InterruptedException e) {} 
				    foundNewBed = true;
					break;
				}
				js.executeScript("window.scrollBy(0, 600);");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {
				}
			}

			if (!foundNewBed) {
				throw new RuntimeException("❌ Failed to find the newly created bed: " + dynamicBedNo);
			}
		}

		// 5. CLICK: Enhanced Click Logic for the found bed
		System.out.println("🖱️ Attempting to open Bed: " + dynamicBedNo);

		// Ensure the element is fresh and scrolled into the dead center
		js.executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", bedToBook);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
		}

		// Use a loop to click until the 'Assign' tab appears (Max 3 attempts)
		boolean clickedSuccessfully = false;
		for (int attempt = 0; attempt < 3; attempt++) {
			js.executeScript("arguments[0].click();", bedToBook);

			try {
				// Short wait to see if the Assign screen loads
				WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
				WebElement assignTab = shortWait.until(
						ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Assign')]")));

				// If we reach here, the click worked!
				js.executeScript("arguments[0].click();", assignTab);
				clickedSuccessfully = true;
				System.out.println("✅ Successfully reached Assign screen on attempt " + (attempt + 1));
				break;
			} catch (TimeoutException e) {
				System.out.println("⚠️ Click didn't register. Retrying... (Attempt " + (attempt + 2) + ")");
			}
		}

		if (!clickedSuccessfully) {
			throw new RuntimeException(
					"❌ Failed to navigate to Assign screen even after multiple clicks on Bed " + dynamicBedNo);
		}

		// 6. FINAL STEP: Assign Patient
		WebElement assignTab = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'Assign')]")));
		js.executeScript("arguments[0].click();", assignTab);

		System.out.println("⏳ Filling patient details on Assign screen...");

		wait.until(d -> {
			try {
				WebElement patientInput = d.findElement(By.name("patientNumber"));

				// 1. Force Clear
				patientInput.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
				patientInput.sendKeys(org.openqa.selenium.Keys.BACK_SPACE);

				// 2. Type the number and press TAB to "click outside" the box
				patientInput.sendKeys(encounterNo + org.openqa.selenium.Keys.TAB);

				// 3. Verification: Only stop if the field matches the number
				return patientInput.getAttribute("value").contains(encounterNo);
			} catch (StaleElementReferenceException e) {
				return false;
			}
		});

		System.out.println("🖱️ Pressed TAB to trigger details load. Searching for suggestion...");

		driver.findElement(By.tagName("body")).click();

		System.out.println("✅ Patient suggestion clicked.");

		// 5. Final Confirmation
		WebElement confirmBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("btn_AssignBed_Form_Confirm_button")));
		js.executeScript("arguments[0].click();", confirmBtn);
		System.out.println("🎉 Bed Assigned Successfully!");

	}

	private void createNewBed(String bedNumber) {
		WebElement addBedBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("btn_Add_Bed")));
		js.executeScript("arguments[0].click();", addBedBtn);

		WebElement bedInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("bedNo")));
		bedInput.sendKeys(bedNumber);

		// Select Bed Type
		driver.findElement(By.id("AddBedForm_BedType_Field")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Normal']"))).click();

		// Select Room No
		driver.findElement(By.id("AddBedForm_RoomNo_Field")).click();
		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(text(),'101 - Inpatient Ward')]")))
				.click();

		// Confirm Add Bed
		WebElement confirmAdd = driver.findElement(By.id("AddBedForm_submit_button"));
		js.executeScript("arguments[0].click();", confirmAdd);

		// Wait for modal to close
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("AddBedForm_submit_button")));
		System.out.println("✅ New bed created successfully.");
	}
}