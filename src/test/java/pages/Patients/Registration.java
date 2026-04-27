package pages.Patients;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Registration {

	WebDriver driver;
	WebDriverWait wait;
	JavascriptExecutor js;
	private String capturedUHID = "";
	private String capturedEncounterNo = "";

	public Registration(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.js = (JavascriptExecutor) driver;
	}

//	public void goToRegistrationPage() {
//
//	    wait.until(ExpectedConditions.elementToBeClickable(By.id("sidenav_menu"))).click();
//
//	    wait.until(ExpectedConditions.elementToBeClickable(
//	            By.xpath("//div[normalize-space()='Patients']"))).click();
//
//	    wait.until(ExpectedConditions.elementToBeClickable(
//	            By.xpath("//span[normalize-space()='Registration']"))).click();
//
////	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("patientType_autocomplete")));
//
//	    System.out.println("🔁 Back to Registration page");
//	}

//	public void goToRegistrationPage() {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		// JavascriptExecutor js = (JavascriptExecutor) driver;
//
//		System.out.println("🔍 Checking side menu state...");
//
//		// STEP 1: Detect if the Drawer is expanded
//		// We check for the 'MuiDrawer-paper' that is NOT hidden/off-screen
//		boolean isDrawerOpen;
//		try {
//			WebElement drawer = driver.findElement(By.xpath("//div[contains(@class, 'MuiDrawer-paperAnchorLeft')]"));
//			// In MUI, sometimes the drawer exists but has 0 width or is transformed
//			// off-screen
//			isDrawerOpen = drawer.isDisplayed() && drawer.getSize().getWidth() > 100;
//		} catch (Exception e) {
//			isDrawerOpen = false;
//		}
//
//		// STEP 2: Only click Hamburger if the drawer is closed
//		if (!isDrawerOpen) {
//			wait.until(ExpectedConditions.elementToBeClickable(By.id("sidenav_menu"))).click();
//			System.out.println("☰ Hamburger clicked to OPEN drawer");
//			// Short wait for animation
//			try {
//				Thread.sleep(500);
//			} catch (InterruptedException e) {
//			}
//		} else {
//			System.out.println("✅ Drawer already open — skipping hamburger click");
//		}
//
//		// STEP 3: Handle the 'Patients' submenu dropdown
//		// Check if 'Registration' is already visible. If not, click 'Patients' to
//		// expand it.
//		By regLink = By.xpath("//span[normalize-space()='Registration']");
//
//		List<WebElement> regElements = driver.findElements(regLink);
//
//		if (regElements.isEmpty() || !regElements.get(0).isDisplayed()) {
//			System.out.println("📁 Expanding 'Patients' menu...");
//			WebElement patientsMenu = wait
//					.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Patients']")));
//			patientsMenu.click();
//		}
//
//		// STEP 4: Click Registration
//		WebElement registration = wait.until(ExpectedConditions.elementToBeClickable(regLink));
//		registration.click();
//
//		// STEP 5: Verify landing on Registration page
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("patientType_autocomplete")));
//		System.out.println("🔁 Successfully returned to Registration page");
//
//		// Add this at the end of the method to ensure we start at the top of the page
//		((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
//		System.out.println("⬆️ Scrolled to top of Registration page");
//	}

	public void goToRegistrationPage() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);

		System.out.println("🔍 Navigating to Patient Registration...");

		// STEP 1: Handle Sidebar Expansion
		try {
			WebElement sidebarRail = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("sidenav_drawer")));
			actions.moveToElement(sidebarRail).perform();
			Thread.sleep(1000);
			System.out.println("🖱️ Hovered over sidebar rail");
		} catch (Exception e) {
			System.out.println("⚠️ Hover failed, attempting click...");
			driver.findElement(By.id("sidenav_menu")).click();
		}

		// STEP 2: Handle 'Patients' Menu Expansion
		By regLinkXpath = By.xpath("//span[normalize-space()='Registration']");
		By patientsMenuXpath = By.xpath("//span[normalize-space()='Patients']");

		try {
			// 1. Scroll the sidebar list internally to find 'Patients'
			WebElement patientsMenu = wait.until(ExpectedConditions.presenceOfElementLocated(patientsMenuXpath));
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", patientsMenu);

			// 2. THE NEW CHECK: Only click Patients if Registration isn't visible yet
			if (driver.findElements(regLinkXpath).isEmpty() || !driver.findElement(regLinkXpath).isDisplayed()) {
				System.out.println("📁 Expanding 'Patients' submenu...");
				wait.until(ExpectedConditions.elementToBeClickable(patientsMenu)).click();
				Thread.sleep(800);
			} else {
				System.out.println("✅ 'Patients' already expanded.");
			}
		} catch (Exception e) {
			System.out.println("⚠️ Sidebar expansion error: " + e.getMessage());
		}

		// STEP 3: Scroll to and Click Registration
		try {
			WebElement registration = wait.until(ExpectedConditions.presenceOfElementLocated(regLinkXpath));
			js.executeScript("arguments[0].scrollIntoView({block: 'center'});", registration);
			System.out.println("📜 Scrolled sidebar to Registration link");

			wait.until(ExpectedConditions.elementToBeClickable(registration)).click();
		} catch (Exception e) {
			System.out.println("❌ Falling back to JS click for Registration");
			js.executeScript("arguments[0].click();", driver.findElement(regLinkXpath));
		}

		// STEP 4: Reset View & Verify
		js.executeScript("window.scrollTo(0, 0);");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("patientType_autocomplete")));
		System.out.println("✅ Successfully landed on Registration page");
	}

	public void regPatient(String patientType, String VisitFor, String FirstName, String LastName, String DOB,
			String Gender, String Email, String DoctorName, String PhoneNum, String IdCardNum, String FatherName,
			String StreetName, String City, String PayType, String Amount) throws InterruptedException {
		goToRegistrationPage();

		// 1. Locate the autocomplete
		WebElement selectPatientType = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("patientType_autocomplete")));

		// 2. Clear the existing text (like 'OP') before selecting 'IP'
		selectPatientType.sendKeys(Keys.CONTROL + "a");
		selectPatientType.sendKeys(Keys.BACK_SPACE);

		// 3. Open dropdown and select
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", selectPatientType);
		Thread.sleep(500);

		WebElement typeOption = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//li[contains(text(),'" + patientType + "')]")));
		typeOption.click();

		// 4. CRITICAL: Wait for the Visit For field to update
		// When switching to IP, 'Admission' should become available.
		// If you don't wait, it might still have the 'OP' consultation value.
		Thread.sleep(1000);

		System.out.println("✅ Selected Patient Type: " + patientType);

		// Visit For
		WebElement selectVisitFor = driver.findElement(By.id("patientVisitFor_autocomplete"));
		selectVisitFor.click();

		String visitValue = patientType.equalsIgnoreCase("IP") ? "Admission" : VisitFor;

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + visitValue + "']")))
				.click();

		// First Name
		WebElement enterFirstName = driver.findElement(By.id("patientFirstName"));
		enterFirstName.click();
		enterFirstName.sendKeys(FirstName);
		enterFirstName.sendKeys(Keys.TAB);

		// Last Name
		WebElement enterLastName = driver.findElement(By.id("patientLastName"));
		enterLastName.click();
		enterLastName.sendKeys(LastName);
		// enterLastName.sendKeys(Keys.TAB);

		// DOB
		WebElement enterDob = driver.findElement(By.name("patientDob"));
		enterDob.click();
		enterDob.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		enterDob.sendKeys(DOB);
		enterDob.sendKeys(Keys.TAB);

		// Gender
		WebElement selectGender = driver.findElement(By.id("patientGender_autocomplete"));
		selectGender.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + Gender + "']")))
				.click();

		// Email
		WebElement enterEmail = driver.findElement(By.id("patientEmail"));
		enterEmail.click();
		enterEmail.sendKeys(Email);
		enterEmail.sendKeys(Keys.TAB);

		// Doctor
		WebElement selectDoctor = driver.findElement(By.id("doctorName_autocomplete"));
		selectDoctor.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + DoctorName + "']")))
				.click();

		// patientCategory
		WebElement selectCategory = driver.findElement(By.id("patientCategory_autocomplete"));
		selectCategory.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='General']"))).click();

		// Sponsor
		WebElement selectSponsor = driver.findElement(By.id("sponsor_autocomplete"));
		selectSponsor.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Self']"))).click();

		// Phone Number
		WebElement enterPhoneNum = driver.findElement(By.xpath("//input[@placeholder = 'Phone Number']"));
		enterPhoneNum.click();
		enterPhoneNum.sendKeys(PhoneNum);
		enterPhoneNum.sendKeys(Keys.TAB);

		// CheckBox
		WebElement clickCheckBox = driver
				.findElement(By.xpath("//div[normalize-space()='Same as Phone Number']//input[@type='checkbox']"));
		clickCheckBox.click();

		// ID Card Type
		WebElement selectIDCardType = driver.findElement(By.id("patientIdType_autocomplete"));
		selectIDCardType.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='PAN']"))).click();

		// ID Card Number
		WebElement enterIdCardNum = driver.findElement(By.id("patientIdNo"));
		enterIdCardNum.click();
		enterIdCardNum.sendKeys(IdCardNum);

		expand("Additional Patient Info");

		// Occupation
//		WebElement selectOccup = driver.findElement(By.id("patientOccupation_autocomplete"));
//		selectOccup.click();
		WebElement occupation = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.id("patientOccupation_autocomplete")));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", occupation);
		Thread.sleep(500); // small render wait

		occupation.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Employed']"))).click();

		// Working Org
		WebElement selectWorkingOrg = driver.findElement(By.id("patientWorkingOrganization_autocomplete"));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", selectWorkingOrg);
		Thread.sleep(500); //
		selectWorkingOrg.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Global Enterprises']")))
				.click();

		// Blood Group
		WebElement selectBloodGroup = driver.findElement(By.id("patientBloodGrp_autocomplete"));
		selectBloodGroup.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='B+']"))).click();

		// Known Us
		WebElement selectKnowUs = driver.findElement(By.id("knownUs_autocomplete"));
		selectKnowUs.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Referral']"))).click();

		// Consultation
		WebElement selectConsultation = driver.findElement(By.id("consultation_autocomplete"));
		selectConsultation.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='General Consultation']")))
				.click();

		// PatientPhysicalCondition
		WebElement selectPhysicalCondition = driver.findElement(By.id("patientPhysicalCondition_autocomplete"));
		selectPhysicalCondition.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Temporarily ill']")))
				.click();

		// PatientRace
		WebElement selectPatientRace = driver.findElement(By.id("patientRace_autocomplete"));
		selectPatientRace.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Asian']"))).click();

		// Father Name
		WebElement enterFatherName = driver.findElement(By.id("patientFatherSpouseName"));
		enterFatherName.click();
		enterFatherName.sendKeys(FatherName);

		// 1. Scroll slightly up to ensure the header isn't behind the sticky top bar
		js.executeScript("window.scrollBy(0, -500)");

		// 2. Expand the section if it's closed
		expand("Contact Patient Info");
		System.out.println("🩺 Expanded Contact Patient Info section");

		// 3. Handle House No with "Scroll into Center" logic
		By houseNoLocator = By.name("patientCurrentHouseNo");
		WebElement houseNo = wait.until(ExpectedConditions.presenceOfElementLocated(houseNoLocator));

		// This JS scrolls the element to the middle of the screen so headers don't
		// block it
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", houseNo);
		Thread.sleep(500); // Wait for scroll animation

		try {
			// Attempt standard click
			wait.until(ExpectedConditions.elementToBeClickable(houseNo)).click();
		} catch (Exception e) {
			// Force click via JS if intercepted by that MuiChip or Header
			System.out.println("⚠️ Standard click intercepted, using JS click for House No");
			js.executeScript("arguments[0].click();", houseNo);
		}
		houseNo.clear();
		houseNo.sendKeys("290");

		// 4. Street Name
		WebElement enterStreetName = wait
				.until(ExpectedConditions.elementToBeClickable(By.name("patientCurrentStreetName")));
		enterStreetName.sendKeys(StreetName);

		// 5. Country Selection (Resilient Pattern)
		WebElement selectCountry = driver.findElement(By.xpath("//input[@placeholder='Country']"));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", selectCountry);
		selectCountry.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='India']"))).click();

		// 6. State Selection
		WebElement selectState = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='State/Region']")));
		selectState.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Karnataka']"))).click();

		// 7. City Selection
		WebElement selectCity = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@placeholder='City']")));
		selectCity.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + City + "']"))).click();

		// 8. Final Save
		WebElement clickSave = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("saveButtonForPatientRegistrationForm_button")));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", clickSave);
		clickSave.click();
		System.out.println("✅ Patient Saved successfully");

//		
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='select_all_rows']/parent::span")))
//				.click();
//
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.scrollBy(0,500);");
//
//		if (patientType.equalsIgnoreCase("IP")) {
//
//			// IP → Only Bill
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Bill']"))).click();
//
//		} else {
//
//			// OP → Pay & Bill
//			WebElement selectPayType = driver.findElement(By.id("payType"));
//			selectPayType.click();
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + PayType + "']")))
//					.click();
//			js.executeScript("window.scrollBy(0,500);");
//			WebElement collectAmount = driver.findElement(By.id("collectedAmount"));
//			collectAmount.sendKeys(Amount);
//
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='+']"))).click();
//			js.executeScript("window.scrollBy(0,500);");
//			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Pay & Bill']")))
//					.click();
//		}
		// Select All Rows (ensure the table is actually loaded first)
		WebElement selectAll = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='select_all_rows']/parent::span")));
		js.executeScript("arguments[0].click();", selectAll);

		if (patientType.equalsIgnoreCase("IP")) {
			// 🎯 CRITICAL: Wait specifically for the 'Bill' button to be visible for IP
			WebElement billBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Bill']")));
			js.executeScript("arguments[0].click();", billBtn);
			System.out.println("💳 IP Billing selected");
		} else {
			// OP → Pay & Bill
			WebElement selectPayType = wait.until(ExpectedConditions.elementToBeClickable(By.id("payType")));
			selectPayType.click();
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + PayType + "']")))
					.click();

			WebElement collectAmount = driver.findElement(By.id("collectedAmount"));
			collectAmount.clear(); // Always clear before sending amount
			collectAmount.sendKeys(Amount);

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='+']"))).click();

			WebElement payBillBtn = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Pay & Bill']")));
			js.executeScript("arguments[0].click();", payBillBtn);
			System.out.println("💳 OP Pay & Bill selected");
		}
		Thread.sleep(500);

		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//h6[normalize-space()='Registration Success']")));
		Thread.sleep(500);
		captureUhidAndEncounter();

		System.out.println("✅ Registration Completed");
	}

	public String getUHID() {
		return capturedUHID;
	}

	public String getEncounterNo() {
		return capturedEncounterNo;
	}

	private void expand(String section) {
		WebElement ele = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[contains(text(),'" + section + "')]")));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", ele);
	}

	private void captureUhidAndEncounter() {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));

		// Wait for success dialog
		wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//h6[normalize-space()='Registration Success']")));

		// UHID
		WebElement uhidEl = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//p[normalize-space()='UHID']/following-sibling::p")));

		capturedUHID = uhidEl.getText().trim();

		// Patient Number / Encounter No
		WebElement patientEl = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath("//p[normalize-space()='Patient Number']/following-sibling::p")));

		capturedEncounterNo = patientEl.getText().trim();

		System.out.println("🆔 UHID: " + capturedUHID);
		System.out.println("🔢 Patient No: " + capturedEncounterNo);

	}

}