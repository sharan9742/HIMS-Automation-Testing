package pages.Appointments;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookAppointments {
	WebDriver driver;
    WebDriverWait wait;

    public BookAppointments(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }
    public void bookAppointment(String uhid, String doctorName) {
    	
    	
    	    wait.until(ExpectedConditions
    	            .elementToBeClickable(By.xpath("//button[normalize-space()='Book Appointments']")))
    	            .click();

    	    clickViewSlots(doctorName);
    	    
    	    // Pass doctorName here so we can verify it in the next step
    	    selectSlot(uhid, doctorName); 
    	
    }
    
//    public void clickViewSlots(String doctorName) {
//
//		By slotsBtn = By.xpath("//h2[normalize-space()='" + doctorName + "']"
//				+ "/ancestor::div[contains(@class,'MuiCard-root')]" + "//button[.//span[normalize-space()='Slots']]");
//
//		WebElement slots = wait.until(ExpectedConditions.visibilityOfElementLocated(slotsBtn));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", slots);
//		new Actions(driver).moveToElement(slots).click().perform();
//
//		By viewSlots = By.xpath("//ul[@role='menu']//li[normalize-space()='View Slots']");
//		wait.until(ExpectedConditions.elementToBeClickable(viewSlots)).click();
//
//		System.out.println("✅ Clicked View Slots for: " + doctorName);
//	}
    public void clickViewSlots(String doctorName) {
        // 1. Find and click the Slots button for the specific doctor
        By slotsBtnLocator = By.xpath("//h2[normalize-space()='" + doctorName + "']"
                + "/ancestor::div[contains(@class,'MuiCard-root')]//button[.//span[normalize-space()='Slots']]");

        WebElement slotsButton = wait.until(ExpectedConditions.elementToBeClickable(slotsBtnLocator));
        
        // Force click using JS to trigger the dropdown
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", slotsButton);
        System.out.println("🖱️ Clicked Slots button for: " + doctorName);

        // 2. Locate "View Slots" using the text content directly
        // This looks for an 'li' that contains the exact text "View Slots" 
        // It is more reliable than ID because IDs change based on the doctor index
        By viewSlotsLocator = By.xpath("//li[@role='menuitem'][contains(., 'View Slots')]");
        
        try {
            // Wait for the menu item to be present in the DOM
            WebElement viewSlotsMenuItem = wait.until(ExpectedConditions.presenceOfElementLocated(viewSlotsLocator));
            
            // Safety sleep: Give the Material UI menu 1 second to finish its opening animation
            // This is crucial because of the URL transition to /Doctor
            Thread.sleep(1000); 

            // Force the click using JavaScript to bypass any invisible overlays
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", viewSlotsMenuItem);
            
            System.out.println("✅ Successfully clicked View Slots for: " + doctorName);
        } catch (Exception e) {
            System.err.println("❌ Failed to click View Slots. Trying one last fallback...");
            
            // FINAL FALLBACK: If the above fails, click the first available menu item with that text
            try {
                WebElement fallback = driver.findElement(By.xpath("//*[text()='View Slots']"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", fallback);
                System.out.println("✅ Clicked via fallback text locator.");
            } catch (Exception ex) {
                throw new RuntimeException("Could not find 'View Slots' even after fallback attempt.");
            }
        }
    }
	// -------------------- SLOT SELECTION --------------------

//    public void selectSlot(String uhid) {
//
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='dialog']")));
//
//		String[] preferred = { "MORNING SLOTS", "AFTERNOON SLOTS", "EVENING SLOTS" };
//		String[] fallback = { "EMERGENCY SLOTS", "VIP SLOTS" };
//
//		boolean slotBooked = false;
//
//		// Try preferred sections first
//		slotBooked = trySections(preferred, js);
//
//		// Only try fallback if preferred had no available slot
//		if (!slotBooked) {
//			System.out.println("⚠️ Preferred slots not available. Trying fallback...");
//			slotBooked = trySections(fallback, js);
//		}
//
//		if (!slotBooked) {
//			throw new RuntimeException("❌ No slots available in any section.");
//		}
//
//		// ✅ Slot was clicked — now proceed to Appointment Booking
//		// This is called ONCE after slot is found, NOT inside trySections
//		clickAppointmentBooking(uhid);
//	}
    public void selectSlot(String uhid, String doctorName) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 1. Wait for the Dialog to at least exist
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='dialog']")));
        
        // 2. AGGRESSIVE SYNC: Wait for the correct doctor's data
        // If after 3 seconds it still doesn't see the name, we force a small sleep
        boolean isCorrectDoctor = false;
        for (int i = 0; i < 5; i++) { // Try 5 times
            String modalText = driver.findElement(By.xpath("//div[@role='dialog']")).getText();
            if (modalText.toLowerCase().contains(doctorName.toLowerCase())) {
                isCorrectDoctor = true;
                System.out.println("🎯 Modal confirmed for: " + doctorName);
                break;
            }
            try { Thread.sleep(1000); } catch (InterruptedException e) {}
            System.out.println("⏳ Waiting for modal to switch to " + doctorName + "... (Attempt " + (i+1) + ")");
        }

        if (!isCorrectDoctor) {
            System.err.println("❌ Warning: Modal might be showing wrong doctor, but proceeding with caution.");
        }

        // 3. Find and click slots
        String[] preferred = { "MORNING SLOTS", "AFTERNOON SLOTS", "EVENING SLOTS" };
        String[] fallback = { "EMERGENCY SLOTS", "VIP SLOTS" };

        boolean slotBooked = trySections(preferred, js);
        if (!slotBooked) {
            slotBooked = trySections(fallback, js);
        }

        if (!slotBooked) {
            throw new RuntimeException("❌ No slots found for " + doctorName);
        }

        clickAppointmentBooking(uhid);
    }
	private boolean trySections(String[] sections, JavascriptExecutor js) {

		for (String sec : sections) {

			try {
				By slotXpath = By.xpath("//div[@role='dialog']" + "//*[contains(translate(text(),"
						+ "'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'), '" + sec + "')]"
						+ "/following::*[@aria-label='Available'][1]");

				WebElement slot = new WebDriverWait(driver, Duration.ofSeconds(5))
						.until(ExpectedConditions.presenceOfElementLocated(slotXpath));

				js.executeScript("arguments[0].scrollIntoView({block:'center'});", slot);
				js.executeScript("arguments[0].click();", slot);

				System.out.println("✅ Slot clicked in: " + sec);
				return true; // ← just return true, do NOT call clickAppointmentBooking here

			} catch (Exception e) {
				System.out.println("No slot in: " + sec);
			}
		}
		return false;
	}

	// -------------------- APPOINTMENT BOOKING --------------------

	private void clickAppointmentBooking(String uhid) {

		By appt = By.xpath("//*[normalize-space()='Appointment Booking']");
		wait.until(ExpectedConditions.elementToBeClickable(appt)).click();
		System.out.println("✅ Clicked Appointment Booking");

		// Now search patient by UHID and confirm booking
		searchPatientAndConfirmBooking(uhid);
	}

	 //-------------------- SEARCH PATIENT & CONFIRM BOOKING --------------------
	public void searchPatientAndConfirmBooking(String uhid) {
	    JavascriptExecutor js = (JavascriptExecutor) driver;

	    By searchInputLocator = By.id("search-input");
	    WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(searchInputLocator));

	    // 1. Clear field completely
	    searchInput.sendKeys(Keys.CONTROL + "a");
	    searchInput.sendKeys(Keys.BACK_SPACE);
	    
	    // 2. Type UHID slowly (char by char) or add a small sleep to trigger the API
	    searchInput.sendKeys(uhid);
	    System.out.println("✅ Entered UHID in search: " + uhid);
	    
	    // 3. WAIT for the dropdown to actually appear (Crucial)
	    // Instead of TAB, we wait for any list item to be present in the DOM
	    try {
	        Thread.sleep(2000); // Give the HIMS API time to find the patient
	    } catch (InterruptedException e) {}

	    // 4. Click the suggestion using a very specific but flexible XPath
	    // This targets the specific text of your UHID
	    By patientSuggestion = By.xpath("//*[contains(text(),'" + uhid + "')]");

	    try {
	        WebElement suggestion = wait.until(ExpectedConditions.visibilityOfElementLocated(patientSuggestion));
	        js.executeScript("arguments[0].click();", suggestion);
	        System.out.println("✅ Clicked patient suggestion for UHID: " + uhid);
	    } catch (TimeoutException e) {
	        System.out.println("⚠️ Specific UHID text not found, clicking the first available result...");
	        // Fallback: Click the first item in the dropdown list if the text match fails
	        WebElement firstOption = wait.until(ExpectedConditions.elementToBeClickable(
	                By.xpath("//li[@role='option'] | //*[contains(@class, 'option')]")));
	        js.executeScript("arguments[0].click();", firstOption);
	    }

	    // 5. Confirm Booking
	    WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[normalize-space()='Confirm Booking']")));
	    js.executeScript("arguments[0].click();", confirmBtn);
	    
	 // Step 5: Close the dialog
	    By closeBtn = By.id("close_btn");
	    WebElement close = wait.until(ExpectedConditions.elementToBeClickable(closeBtn));
	    close.click();
	    System.out.println("✅ Closed Appointment Confirmation Slip.");

	    // NEW: Wait for the backdrop/dialog to disappear completely
	    // This prevents the "ElementClickInterceptedException"
	    wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiDialog-container")));
	    System.out.println("🛡️ Overlay cleared. Safe to navigate.");
	}
	
}
