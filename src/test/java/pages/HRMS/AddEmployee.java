package pages.HRMS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.qameta.allure.Step;

public class AddEmployee {

	WebDriver driver;
	WebDriverWait wait;

	public AddEmployee(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}
	// By clickBtn = By.xpath("//button[@id='sidenav_menu']//*[name()='svg']");

	// clickHRMS
	By clickHrBtn = By.xpath("//*[text()='HRMS']");
	// clickEmployee
	By clickempBtn = By.xpath("//*[text()='Employees']");
	// clickAddEmployee
	By clickAddEmployee = By.xpath("//*[text()='Add Employee']");

	@Step("Entering employee details")
	public void enterEmployeeDetails(String empFname, String empLname, String gender, String Dob, String bloodGroup,
			String maritalStatus, String email, String phoneNum, String EmePerName, String EmePNum, String EmeRel,
			String cityName, String idProofNum, String qualification, String EmpAddress, String photoPath,
			String EmpDept, String EmpCategory, String EmpDesignation, boolean isManager, boolean isDoctor,
			boolean approveLeave, boolean experience, String yearOfExp, String WorkEmail, String reportMang,
			String DateOfJoin, String EmpAccType, String EmpBankName, String EmpAccNum, String IFSCCode,
			String PayrollAmount, String PayrollTemp, String LeaveApprover, String DocType, String DocSepci,
			String DocGroup, String HCNum, String HPRNum

	) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// --- STEP 1: CHECK IF MODAL IS OPEN ---
//		boolean isModalOpen;
//		try {
//			// Use text() or contains() based on what works best for your UI
//			isModalOpen = driver.findElement(By.xpath("//h6[contains(text(),'Employee Registration')]")).isDisplayed();
//		} catch (Exception e) {
//			isModalOpen = false;
//		}
//
//		// --- STEP 2: CONDITIONAL NAVIGATION ---
//		if (!isModalOpen) {
//			System.out.println("🔍 Modal closed. Navigating via sidebar...");
//
//			// Handle Sidebar Drawer
//			boolean isDrawerOpen;
//			try {
//				WebElement drawer = driver
//						.findElement(By.xpath("//div[contains(@class, 'MuiDrawer-paperAnchorLeft')]"));
//				isDrawerOpen = drawer.isDisplayed() && drawer.getSize().getWidth() > 100;
//			} catch (Exception e) {
//				isDrawerOpen = false;
//			}
//
//			if (!isDrawerOpen) {
//				wait.until(ExpectedConditions.elementToBeClickable(By.id("sidenav_menu"))).click();
//			}
//
//			// Handle HRMS and Employees Links
//			By employeeLink = By.xpath("//span[normalize-space()='Employees']");
//			if (driver.findElements(employeeLink).isEmpty() || !driver.findElement(employeeLink).isDisplayed()) {
//				wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='HRMS']")))
//						.click();
//			}
//
//			WebElement employees = wait.until(ExpectedConditions.presenceOfElementLocated(employeeLink));
//			js.executeScript("arguments[0].click();", employees);
//
//			// Click Add Employee
//			wait.until(
//					ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Employee List')]")));
//			WebElement addEmployeeBtn = wait
//					.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Add Employee']")));
//			js.executeScript("arguments[0].click();", addEmployeeBtn);
		
//		} else {
//		System.out.println("✅ Modal already open. Starting next employee details...");
//
//		// Ensure we are on the first tab (Personal Information)
//		WebElement personalTab = driver.findElement(By.xpath("//span[text()='Personal Information']"));
//		js.executeScript("arguments[0].click();", personalTab);
//	}
		
		// --- STEP 3: RESET VIEW (MODAL SCROLL) ---
//		// Instead of window.scrollTo, we scroll the modal content back to the top
//		try {
//			WebElement modalContainer = driver
//					.findElement(By.xpath("//div[contains(@class, 'MuiDialogContent-root')]"));
//			js.executeScript("arguments[0].scrollTop = 0;", modalContainer);
//		} catch (Exception e) {
//			// If container isn't found, fallback to standard window scroll
//			js.executeScript("window.scrollTo(0, 0);");
//		}
		
		boolean isModalOpen;
		try {
		    // Screenshot shows <h5> for "Employee Registration"
		    By modalHeader = By.xpath("//h5[contains(text(),'Employee Registration')]");
		    wait.until(ExpectedConditions.presenceOfElementLocated(modalHeader));
		    isModalOpen = driver.findElement(modalHeader).isDisplayed();
		} catch (Exception e) {
		    isModalOpen = false;
		}

		// --- STEP 2: CONDITIONAL NAVIGATION ---
		if (!isModalOpen) {
			System.out.println("🔍 Modal closed. Navigating via sidebar...");

			// 1. Locate the sidebar container using the ID from your screenshot
			// image_d33442.jpg shows id='sidenav_drawer'
			WebElement sidebarRail = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("sidenav_drawer")));

			// 2. Perform Hover to expand
			org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);

			// Move to the rail to trigger the expansion
			actions.moveToElement(sidebarRail).perform();
			System.out.println("🖱️ Hovered over #sidenav_drawer");
			Thread.sleep(1000); // Give it a full second to slide out

			// 3. Handle HRMS and Employees Links
			// Using the <span> strategy which is safer for MUI text
			By hrmsSpan = By.xpath("//span[normalize-space()='HRMS']");
			By employeeSpan = By.xpath("//span[normalize-space()='Employees']");

			// Click HRMS only if Employees link isn't visible yet
			if (driver.findElements(employeeSpan).isEmpty() || !driver.findElement(employeeSpan).isDisplayed()) {
				WebElement hrms = wait.until(ExpectedConditions.elementToBeClickable(hrmsSpan));
				actions.moveToElement(hrms).click().perform();
				Thread.sleep(500);
			}

			WebElement employees = wait.until(ExpectedConditions.elementToBeClickable(employeeSpan));
			js.executeScript("arguments[0].click();", employees);

			// 4. Click Add Employee
			wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Employee List')]")));
			WebElement addEmployeeBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[text()='Add Employee']")));
			js.executeScript("arguments[0].click();", addEmployeeBtn);

			
		} else {
		    System.out.println("✅ Modal staying open. Forcing reset...");

		    // 1. Force Scroll the specific MUI Dialog container
		    // We use a broader selector for the content area to ensure we hit the right box
		    try {
		        js.executeScript(
		            "var dialog = document.querySelector('.MuiDialogContent-root');" +
		            "if(dialog) { dialog.scrollTop = 0; }"
		        );
		        Thread.sleep(800); // Mechanical wait for UI to catch up
		    } catch (Exception e) {
		        System.out.println("⚠️ Could not scroll dialog via JS.");
		    }

		    // 2. Target the specific header by ID to confirm we are back at the start
		    try {
		        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
		            By.id("addEmployeePersonalInfoFormTypographyId_typography")));
		        
		        System.out.println("📍 Found Header: " + header.getText());

		        // 3. Clear the First Name field immediately
		        // If it's still failing, we use JS to ensure the field is cleared and clicked
		        WebElement firstName = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("empFname")));
		        
		        js.executeScript("arguments[0].scrollIntoView(true);", firstName);
		        js.executeScript("arguments[0].value = '';", firstName); // Force clear via JS
		        firstName.click();
		        
		        System.out.println("⌨️ Ready for next employee entry.");

		    } catch (Exception e) {
		        System.out.println("❌ Critical: Form did not return to Step 1.");
		        
		        // ULTIMATE FALLBACK: If we are stuck on the last step, click the Step 1 circle
		        // In MUI, this is often a button or span inside the MuiStep-root
		        WebElement stepOne = driver.findElement(By.xpath("//div[contains(text(),'Personal Information')]"));
		        js.executeScript("arguments[0].click();", stepOne);
		        Thread.sleep(1000);
		    }
		}
		    

//		

//		// =========================================================
//	    // STEP 1: SAFETY START (Unlock & Reset)
//	    // =========================================================
//	    System.out.println("🔄 Resetting browser state for next employee...");
//	    js.executeScript(
//	        "document.body.style.overflow = 'auto';" +
//	        "document.body.style.paddingRight = '0px';" +
//	        "var backdrops = document.querySelectorAll('.MuiBackdrop-root');" +
//	        "backdrops.forEach(b => b.remove());" +
//	        "window.scrollTo(0, 0);"
//	    );
//	    Thread.sleep(1000); 
//
//	    // --- STEP 2: SMART SIDEBAR CHECK ---
//	    boolean isDrawerOpen;
//	    try {
//	        WebElement drawer = driver.findElement(By.xpath("//div[contains(@class, 'MuiDrawer-paperAnchorLeft')]"));
//	        isDrawerOpen = drawer.isDisplayed() && drawer.getSize().getWidth() > 100;
//	    } catch (Exception e) {
//	        isDrawerOpen = false;
//	    }
//
//	    if (!isDrawerOpen) {
//	        System.out.println("🍔 Opening Sidebar...");
//	        wait.until(ExpectedConditions.elementToBeClickable(By.id("sidenav_menu"))).click();
//	        Thread.sleep(800); 
//	    }
//
//	    // --- STEP 3: NAVIGATE TO EMPLOYEES ---
//	    By empLink = By.xpath("//span[normalize-space()='Employees']");
//	    if (driver.findElements(empLink).isEmpty() || !driver.findElement(empLink).isDisplayed()) {
//	        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='HRMS']"))).click();
//	    }
//	    
//	    WebElement employees = wait.until(ExpectedConditions.elementToBeClickable(empLink));
//	    js.executeScript("arguments[0].click();", employees);
//
//	    // --- STEP 4: CLICK ADD EMPLOYEE ---
//	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Employee List')]")));
//	    WebElement addBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Add Employee')]")));
//	    
//	    js.executeScript("arguments[0].scrollIntoView({block: 'center'});", addBtn);
//	    Thread.sleep(500);
//	    js.executeScript("arguments[0].click();", addBtn);
//
//	    // --- STEP 5: WAIT FOR MODAL ---
//	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("empFirstName")));
//	    System.out.println("✅ Modal opened. Starting details for: " + empFname);
		// enter First Name
		WebElement enterFName = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("empFirstName")));
		enterFName.clear();
		enterFName.sendKeys(empFname);

		// enter Last Name
		WebElement enterLName = driver.findElement(By.id("empLastName"));
		enterLName.clear();
		enterLName.sendKeys(empLname);

		// get Display Name
		WebElement displayName = driver.findElement(By.id("empDisplayName"));
		String actualDisplayName = displayName.getAttribute("value");

		// expected value
		String expectedDisplayName = empFname + " " + empLname;

		// check condition
		if (actualDisplayName.equals(expectedDisplayName)) {
			System.out.println("Display Name Matching: " + actualDisplayName);
		} else {
			System.out.println(
					"Display Name NOT Matching. Expected: " + expectedDisplayName + " but Found: " + actualDisplayName);
		}
		// verification
		Assert.assertEquals(actualDisplayName, expectedDisplayName,
				"Display Name is not matching with First Name and Last Name");

		// Select Gender
		wait.until(ExpectedConditions.elementToBeClickable(By.id("empGender"))).click();
		By genderOption = By.xpath("//li[normalize-space()='" + gender + "']");
		wait.until(ExpectedConditions.elementToBeClickable(genderOption)).click();

		// Enter DOB
		WebElement enterDob = driver.findElement(By.name("empDob"));
		enterDob.click();
		enterDob.sendKeys(Keys.CONTROL + "a");
		enterDob.sendKeys(Dob);
		enterDob.sendKeys(Keys.TAB);

		// Select BloodGroup
		WebElement selectBloodGroup = driver.findElement(By.id("empBloodGroup"));
		selectBloodGroup.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + bloodGroup + "']")))
				.click();

		// MaritalStatus
		WebElement selectMaritalStatus = driver.findElement(By.id("empMaritalStatus"));
		selectMaritalStatus.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + maritalStatus + "']")))
				.click();

		// Enter Email
		WebElement enterEmail = driver.findElement(By.id("empEmail"));
		enterEmail.click();
		enterEmail.sendKeys(email);
		enterEmail.sendKeys(Keys.TAB);

		// Phone Number
		WebElement enterPhoneNum = driver.findElement(By.xpath("//input[@placeholder='Phone Number']"));
		enterPhoneNum.click();
		enterPhoneNum.sendKeys(phoneNum);
		enterPhoneNum.sendKeys(Keys.TAB);

		// Click Check Box
		WebElement clickCheckbox = driver.findElement(By.id("empSameAsContact"));
		clickCheckbox.click();

		// get Phone Number value
		String actualPhone = enterPhoneNum.getAttribute("value");

		// get WhatsApp Number value
		WebElement whatsappNumber = driver.findElement(By.xpath("//input[@placeholder='WhatsApp Number']"));
		String actualWhatsapp = whatsappNumber.getAttribute("value");

		// verification
		if (actualPhone.equals(actualWhatsapp)) {
			System.out.println("Phone Number and WhatsApp Number are MATCHING: " + actualWhatsapp);
		} else {
			System.out.println("Phone Number and WhatsApp Number are NOT MATCHING");
			System.out.println("Phone: " + actualPhone + " | WhatsApp: " + actualWhatsapp);
		}

		// TestNG Assertion
		Assert.assertEquals(actualWhatsapp, actualPhone);

		// Emergency Person Name
		WebElement enterEmePersonName = driver.findElement(By.id("empEmergencyPersonName"));
		enterEmePersonName.click();
		enterEmePersonName.sendKeys(EmePerName);
		enterEmePersonName.sendKeys(Keys.TAB);

		// Emergency Person Number
		WebElement enterEmePersonNum = driver.findElement(By.xpath("//input[@placeholder='1 (702) 123-4567']"));
		enterEmePersonNum.click();
		enterEmePersonNum.sendKeys(EmePNum);
		enterEmePersonNum.sendKeys(Keys.TAB);

		// Emergency Person Relation
		WebElement enterEmeRelation = driver.findElement(By.id("empEmergencyPersonRelation"));
		enterEmeRelation.click();
		enterEmeRelation.sendKeys(EmeRel);
		enterEmeRelation.sendKeys(Keys.TAB);

		// Select Country
		WebElement selectCountryName = driver.findElement(By.name("empCountry"));
		selectCountryName.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='India']"))).click();

		// Select State
		WebElement selectStateName = driver.findElement(By.id("empState"));
		selectStateName.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Karnataka']"))).click();
		// Select City
		WebElement selectCityName = driver.findElement(By.id("empCity"));
		selectCityName.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + cityName + "']")))
				.click();
		// Postal Code
		WebElement enterPostalCode = driver.findElement(By.id("empPostalCode"));
		enterPostalCode.click();
		enterPostalCode.sendKeys("577201");
		enterPostalCode.sendKeys(Keys.TAB);

		// ID Proof Name
		WebElement selectIdProof = driver.findElement(By.id("empIdProof"));
		selectIdProof.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='PAN']"))).click();

		// ID Proof Number
		WebElement enterIdProofNum = driver.findElement(By.id("empIdProofNumber"));
		enterIdProofNum.click();
		enterIdProofNum.sendKeys(idProofNum);
		enterIdProofNum.sendKeys(Keys.TAB);

		// Qualification
		WebElement selectQualification = driver.findElement(By.id("empQualification"));
		selectQualification.click();

		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()=\"" + qualification + "\"]")))
				.click();

		// Address
		WebElement enterAddress = driver.findElement(By.id("empAddress"));
		enterAddress.click();
		enterAddress.sendKeys(EmpAddress);
		enterAddress.sendKeys(Keys.TAB);

		// --- 1. Passport Photo ---
		WebElement uploadBtn = driver.findElement(By.xpath("//label[contains(.,'Upload Passport')]"));
		uploadBtn.click();

		WebElement fileUpload = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
		fileUpload.sendKeys(photoPath);

		// Wait for specific 'Done' button
		By doneBtnPath = By.id("doneUpload_successBtnComponent_button_label");
		WebElement doneBtn = wait.until(ExpectedConditions.elementToBeClickable(doneBtnPath));
		js.executeScript("arguments[0].click();", doneBtn);
		System.out.println("✅ Passport Photo Uploaded");

		// CRITICAL: Wait for the PHOTO modal to be GONE before clicking Signature
		wait.until(
				ExpectedConditions.invisibilityOfElementLocated(By.xpath("//h6[contains(text(),'Upload Passport')]")));
		Thread.sleep(1000); // Small settle time

		// --- 2. Signature ---
		WebElement uploadBtn2 = driver.findElement(By.xpath("//label[contains(.,'Upload Signature')]"));
		uploadBtn2.click();

		// Re-locate the file input (it refreshes in the DOM)
		WebElement fileUploadsign = wait
				.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@type='file']")));
		fileUploadsign.sendKeys("C:\\oops\\HIMS_V2_01\\Resources\\Images\\sign.jpg");

		WebElement doneBtn2 = wait.until(ExpectedConditions.elementToBeClickable(doneBtnPath));
		js.executeScript("arguments[0].click();", doneBtn2);
		System.out.println("✅ Signature Uploaded");

		// Wait for the SIGNATURE modal to be GONE
		wait.until(
				ExpectedConditions.invisibilityOfElementLocated(By.xpath("//h6[contains(text(),'Upload Signature')]")));
		// Click Next Button
//		WebElement clickNextBtn = driver.findElement(By.id("nextEmployeePersonlaDetailsBtn_button"));
//		clickNextBtn.click();

		WebElement clickNextBtn = wait
				.until(ExpectedConditions.elementToBeClickable(By.id("nextEmployeePersonlaDetailsBtn_button")));
		js.executeScript("arguments[0].click();", clickNextBtn);
		// Next Page

		// Employee Type
		WebElement selectEmployeeType = driver.findElement(By.id("empTypeCode"));
		selectEmployeeType.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Full Time']"))).click();

//		// Department
//		WebElement selectDept = driver.findElement(By.id("departmentCode"));
//		selectDept.click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpDept + "']")))
//				.click();

		// Click the dropdown
		WebElement selectDept = wait.until(ExpectedConditions.elementToBeClickable(By.id("departmentCode")));
		selectDept.click();

		// Wait for the specific listbox to appear
		WebElement activeList = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));

		// Use the '.' in XPath to look ONLY inside 'activeList'
		WebElement targetOption = activeList.findElement(By.xpath(".//li[normalize-space()='" + EmpDept + "']"));

		// Scroll and Click via JS for 100% reliability
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", targetOption);
		Thread.sleep(500);
		js.executeScript("arguments[0].click();", targetOption);
		// Employee Category Code
		WebElement selectCategory = driver.findElement(By.id("empCategoryCode"));
		selectCategory.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpCategory + "']")))
				.click();

		// Designation
		WebElement selectDesignation = driver.findElement(By.id("designationCode"));
		selectDesignation.click();
		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpDesignation + "']")))
				.click();

		// Is Manager
		driver.findElement(By
				.xpath("//label[text()='Is Manager']/following::span[text()='" + (isManager ? "Yes" : "No") + "'][1]"))
				.click();

		// Is Doctor
		driver.findElement(
				By.xpath("//label[text()='Is Doctor']/following::span[text()='" + (isDoctor ? "Yes" : "No") + "'][1]"))
				.click();

		// Can Approve Leave
		driver.findElement(By.xpath("//label[text()='Can Approve Leave']/following::span[text()='"
				+ (approveLeave ? "Yes" : "No") + "'][1]")).click();

		// Experience
		driver.findElement(By
				.xpath("//label[text()='Experience']/following::span[text()='" + (experience ? "Yes" : "No") + "'][1]"))
				.click();

		// Year Of Exp
		WebElement enterYearOfExp = driver.findElement(By.id("yearsOfExp"));
		enterYearOfExp.click();
		enterYearOfExp.sendKeys(yearOfExp);
		enterYearOfExp.sendKeys(Keys.TAB);

		// Work Email
		WebElement enterWorkEmail = driver.findElement(By.id("empWorkMailId"));
		enterWorkEmail.click();
		enterWorkEmail.sendKeys(WorkEmail);
		enterWorkEmail.sendKeys(Keys.TAB);

		// Reporting Manager
		WebElement selectReportMang = driver.findElement(By.id("manager"));
		selectReportMang.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'" + reportMang + "')]"))).click();

		// Date Of Joining
		WebElement enterDOJ = driver.findElement(By.name("dateOfJoining"));
		enterDOJ.click();
		enterDOJ.sendKeys(Keys.CONTROL + "a");
		enterDOJ.sendKeys(DateOfJoin);
		enterDOJ.sendKeys(Keys.TAB);

		// Emp Account Type
		WebElement selectAccType = driver.findElement(By.id("empBankAccountType"));
		selectAccType.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpAccType + "']")))
				.click();

//		// Emp Bank Name
//		WebElement selectBankName = driver.findElement(By.id("empBankNameCode"));
//		selectBankName.click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpBankName + "']")))
//				.click();

		// --- Emp Bank Name ---
		WebElement selectBankName = driver.findElement(By.id("empBankNameCode"));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", selectBankName);
		selectBankName.click();

		// Wait for the list and find the specific bank
		By bankOptionLocator = By.xpath("//li[normalize-space()='" + EmpBankName + "']");
		WebElement bankOption = wait.until(ExpectedConditions.visibilityOfElementLocated(bankOptionLocator));

		// Scroll the option into view and click using JS to bypass any overlaps
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", bankOption);
		Thread.sleep(500); // Small wait for animation
		js.executeScript("arguments[0].click();", bankOption);

		// Emp Account Number
		WebElement enterAccountNum = driver.findElement(By.id("empBankAccountNumber"));
		enterAccountNum.click();
		enterAccountNum.sendKeys(EmpAccNum);
		enterAccountNum.sendKeys(Keys.TAB);

		// Emp IFSC Code
		WebElement enterIfscCode = driver.findElement(By.id("empBankIfscCode"));
		enterIfscCode.click();
		enterIfscCode.sendKeys(IFSCCode);
		enterIfscCode.sendKeys(Keys.TAB);

		// Assigned Payroll
		WebElement enterPayroll = driver.findElement(By.id("assignedCTC"));
		enterPayroll.click();
		enterPayroll.sendKeys(PayrollAmount);
		enterPayroll.sendKeys(Keys.TAB);

		// Payroll Template
		WebElement payrollTemplate = driver.findElement(By.id("payrollTemplate"));
		payrollTemplate.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'" + PayrollTemp + "')]")))
				.click();

		// Working Hours
		WebElement enterWorkingHours = driver.findElement(By.id("workHours"));
		enterWorkingHours.click();
		enterWorkingHours.sendKeys("9");
		enterWorkingHours.sendKeys(Keys.TAB);

		// Emp Status
		WebElement selectEmpStatus = driver.findElement(By.id("empStatus"));
		selectEmpStatus.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Active']"))).click();

		// Emp Insurance Type
		WebElement selectEmpInsurance = driver.findElement(By.id("empInsuranceType"));
		selectEmpInsurance.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='Health Insurance']")))
				.click();

		// Emp ApprovedLeaves
		WebElement enterApprovedLeaves = driver.findElement(By.id("empApprovedLeaves"));
		enterApprovedLeaves.click();
		enterApprovedLeaves.sendKeys("25");
		enterApprovedLeaves.sendKeys(Keys.TAB);

		// Emp Leave Approver
		WebElement selectLeaveApprover = driver.findElement(By.id("leaveApprovalLevel"));
		selectLeaveApprover.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'" + LeaveApprover + "')]")))
				.click();

		// close dropdown
		driver.findElement(By.tagName("body")).click();
		// Click Next
//		WebElement clickNext2 = driver.findElement(By.id("employeeJobInformationSubmitButton_button"));
//		clickNext2.click();

		// Doctor Configuration
		// Next page

		Thread.sleep(2000);

		// ✅ CONDITION STARTS HERE
		if (isDoctor) {
			// 1. Doctor clicks the first 'Next' to get to the Config Page
			WebElement toConfigBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("employeeJobInformationSubmitButton_button")));
			js.executeScript("arguments[0].click();", toConfigBtn);

			System.out.println("🩺 Doctor Flow → Moving to Timing Configuration Page");
			// Doctor Type
			WebElement selectDoctorType = driver.findElement(By.id("drTypeCode"));
			selectDoctorType.click();
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + DocType + "']")))
					.click();

			// Doctor Specialization
			WebElement selectDoctorSpeci = driver.findElement(By.id("drSpzCode"));
			selectDoctorSpeci.click();
			WebElement DoctorSpeci = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + DocSepci + "']")));
			js.executeScript("arguments[0].click();", DoctorSpeci);

//		// Doctor Group
//		WebElement selectDocGroup = driver.findElement(By.id("doctorGroupCode"));
//		selectDocGroup.click();
//		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + DocGroup + "']")))
//				.click();

			WebElement selectDocGroup = driver.findElement(By.id("doctorGroupCode"));
			selectDocGroup.click();

			// Wait for MUI listbox to appear
			WebElement listBox = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//ul[@role='listbox']")));

			// Find option only inside that listbox
			WebElement option = listBox.findElement(By.xpath(".//li[normalize-space()='" + DocGroup + "']"));

			// Scroll to option (important for MUI)
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", option);

			// Small wait for animation
			Thread.sleep(500);

			// Click using JS (important)
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);

			// Health Care Number
			WebElement enterHCNum = driver.findElement(By.id("regnNo"));
			enterHCNum.click();
			enterHCNum.sendKeys(HCNum);
			enterHCNum.sendKeys(Keys.TAB);

			// HCN Validity
			WebElement enterHCNDate = driver.findElement(By.name("daysValidity"));
			enterHCNDate.click();
			enterHCNDate.sendKeys(Keys.CONTROL + "a");
			enterHCNDate.sendKeys("21/04/2027");
			enterHCNDate.sendKeys(Keys.TAB);

			// HPR Number
			WebElement enterHPRNum = driver.findElement(By.id("hprNumber"));
			enterHPRNum.click();
			enterHPRNum.sendKeys(HPRNum);
			enterHPRNum.sendKeys(Keys.TAB);

			// HPR Validity
			WebElement enterHPRDate = driver.findElement(By.name("hprNoValidity"));
			enterHPRDate.click();
			enterHPRDate.sendKeys(Keys.CONTROL + "a");
			enterHPRDate.sendKeys("21/04/2027");
			enterHPRDate.sendKeys(Keys.TAB);

			// No Of Free Visit
			WebElement enterNoFreeVisit = driver.findElement(By.id("free_visit"));
			enterNoFreeVisit.click();
			enterNoFreeVisit.sendKeys("3");
			enterNoFreeVisit.sendKeys(Keys.TAB);

			// Click CheckBox(Chargeable Doctor)
			WebElement clickCheckBox = driver.findElement(By.id("chargeableDoctor"));
			clickCheckBox.click();

			// No Of IP Chargeable Visit
			WebElement enterNumChargeIp = driver.findElement(By.id("ipChargeCount"));
			enterNumChargeIp.click();
			enterNumChargeIp.sendKeys("5");
			enterNumChargeIp.sendKeys(Keys.TAB);

			// OP Encounter Validity
			WebElement enterOPVisitValidity = driver.findElement(By.id("patIdValidityPeriod"));
			enterOPVisitValidity.click();
			enterOPVisitValidity.sendKeys("1");
			enterOPVisitValidity.sendKeys(Keys.TAB);

			// Patient Visit Validity
			WebElement enterPatientVisitValidity = driver.findElement(By.id("patIdVisitsValidity"));
			enterPatientVisitValidity.click();
			enterPatientVisitValidity.sendKeys("3");
			enterPatientVisitValidity.sendKeys(Keys.TAB);

			// Slot Interval Time
			WebElement enterslotInterval = driver.findElement(By.id("slotInterval"));
			enterslotInterval.click();
			enterslotInterval.sendKeys("15");
			enterslotInterval.sendKeys(Keys.TAB);

			// Appointment Booking Days
			WebElement enterappBookingDays = driver.findElement(By.id("appBookDays"));
			enterappBookingDays.click();
			enterappBookingDays.sendKeys("7");
			enterappBookingDays.sendKeys(Keys.TAB);

			// 1. Click the Start Time clock icon
			WebElement startTimeClock = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
					"//input[@id='slotStartTime-0']/following-sibling::div//button[@aria-label='Choose time']")));
			startTimeClock.click();

			// 2. Identify the Hour List specifically
			// Note: We use the aria-label "Select hours" to avoid the minutes list
			WebElement hourList = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("(//ul[@aria-label='Select hours'])[last()]")));

			// 3. Scroll the list to bring '10' into view (10 is roughly middle-bottom)
			js.executeScript("arguments[0].scrollTop=300", hourList);

			// 4. Find the hour '10' using a more flexible contains check
			// We wait specifically for the 'li' to be present inside this specific 'ul'
			WebElement hourToSelect = wait.until(ExpectedConditions.presenceOfElementLocated(
					By.xpath("(//ul[@aria-label='Select hours'])[last()]//li[contains(@aria-label, '10 hour')]")));

			// 5. Use JS Click (more reliable for MUI popups)
			js.executeScript("arguments[0].click();", hourToSelect);

			// 6. Click OK
			WebElement okBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='OK'])[last()]")));
			okBtn.click();

			System.out.println("✅ Start Time 10:00 Selected");

			// --- END TIME SELECTION ---

			// 1. Click End Time Clock Icon
			WebElement endTimeBtn = wait.until(ExpectedConditions.elementToBeClickable(
					By.xpath("//label[contains(text(),'End Time')]/following::button[@aria-label='Choose time'][1]")));
			endTimeBtn.click();

			// 2. Target the HOURS list specifically (using aria-label 'Select hours')
			// We use [last()] in case the Start Time picker is still lingering in the DOM
			By hourListSelector = By.xpath("(//ul[@aria-label='Select hours'])[last()]");
			WebElement activeHourList = wait.until(ExpectedConditions.visibilityOfElementLocated(hourListSelector));

			// 3. Scroll ONLY the Hours list
			// Note: 19 is near the bottom, so we scroll.

			js.executeScript("arguments[0].scrollTop=450", activeHourList);

			// 4. Find the '19' within THAT specific list
			// This prevents Selenium from looking in the Minutes list or hidden popups
			WebElement hour19 = activeHourList.findElement(By.xpath(".//li[@aria-label='19 hours']"));

			// 5. Click using JS to avoid "Element Click Intercepted"
			js.executeScript("arguments[0].click();", hour19);

			// 6. Optional: If you need to select minutes (e.g., 00), do it here:
			// WebElement min00 = wait.until(ExpectedConditions.elementToBeClickable(
//         By.xpath("(//ul[@aria-label='Select minutes'])[last()]//li[@aria-label='0 minutes']")
			// ));
			// js.executeScript("arguments[0].click();", min00);

			// 7. Click the OK button
			WebElement okBtn2 = wait
					.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[text()='OK'])[last()]")));
			okBtn2.click();

			System.out.println("✅ End Time 19:00 Selected");

			WebElement finalDocNext = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("doctorConfigFormSubmitButton_button")));
			js.executeScript("arguments[0].click();", finalDocNext);
		}

		else {
			// 1. Non-Doctor clicks the ONLY 'Next' they have
			System.out.println("🧪 Non-Doctor Flow → Clicking Next to trigger Popup");
			WebElement nextBtn = wait
					.until(ExpectedConditions.elementToBeClickable(By.id("employeeJobInformationSubmitButton_button")));
			js.executeScript("arguments[0].click();", nextBtn);
		}

		// =========================================================
		// FINAL CONFIRMATION (Everyone ends here)
		// =========================================================
		System.out.println("🚀 Waiting for 'Confirm & Submit' on the popup...");

		try {
			By confirmBtnLocator = By.xpath("//button[normalize-space()='Confirm & Submit']");
			WebElement submitBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmBtnLocator));

			js.executeScript("arguments[0].click();", submitBtn);
			System.out.println("✅ Confirm & Submit clicked!");

			// 1. WAIT FOR SUCCESS NOTIFICATION TO DISAPPEAR
			// Most MUI apps use a 'Toast' or 'Snackbar'. We wait for it to be gone or a
			// specific time.
			Thread.sleep(3000);

			// 2. FORCE CLOSE THE MODAL (If it doesn't close automatically)
			// Check if the 'Add Employee' modal header is still there. If yes, hit Escape
			// or click Close.
			try {
				WebElement modalHeader = driver.findElement(By.xpath("//h6[contains(text(),'Employee Registration')]"));
				if (modalHeader.isDisplayed()) {
					System.out.println("⚠️ Modal still open after submission, closing manually...");
					driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);
					Thread.sleep(2000);
				}
			} catch (Exception e) {
				System.out.println("✅ Modal closed automatically.");
			}

			// 3. WAIT FOR THE LIST TO BE INTERACTABLE AGAIN
			wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Employee List')]")));

		} catch (Exception e) {
			System.out.println("❌ Error during post-submission: " + e.getMessage());
			driver.navigate().refresh(); // The safest way to clear everything for the next employee
			Thread.sleep(5000);
		}

		// =========================================================
		// FINAL POPUP CLICK & ROBUST MANUAL EXIT
		// =========================================================
//		try {
//		    By confirmBtnLocator = By.xpath("//button[normalize-space()='Confirm & Submit']");
//		    WebElement submitBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(confirmBtnLocator));
//
//		    js.executeScript("arguments[0].click();", submitBtn);
//		    System.out.println("✅ Confirm & Submit clicked!");
//		    
//		    // Give the system a moment to process the save before we try to close
//		    Thread.sleep(3000); 
//
//		    System.out.println("🏁 Starting robust close sequence...");
//
//		 // 1. Click the 'X' button on the main modal
//		    WebElement xButton = wait.until(ExpectedConditions.elementToBeClickable(
//		        By.xpath("//button[contains(@class, 'MuiIconButton') or .//*[local-name()='svg' and contains(@data-testid, 'Close')]]")));
//		    js.executeScript("arguments[0].click();", xButton);
//		    System.out.println("🔘 'X' button clicked.");
//
//		    // 2. STABILIZED SWEETALERT CLICK
//		    System.out.println("⏳ Waiting for SweetAlert animation...");
//		    Thread.sleep(1500); // CRITICAL: Gives SweetAlert time to finish its 'bounce' animation
//
//		    // Target the button using the exact hierarchy seen in SweetAlert2
//		    By swalYes = By.cssSelector(".swal2-actions button.swal2-confirm");
//		    
//		    WebElement yesCloseBtn = wait.until(ExpectedConditions.presenceOfElementLocated(swalYes));
//		    
//		    // Check if it's displayed, if not, try a more aggressive XPath
//		    if(!yesCloseBtn.isDisplayed()){
//		        yesCloseBtn = driver.findElement(By.xpath("//button[text()='Yes, close' or contains(@class, 'swal2-confirm')]"));
//		    }
//
//		    js.executeScript("arguments[0].scrollIntoView(true);", yesCloseBtn);
//		    js.executeScript("arguments[0].click();", yesCloseBtn);
//		    System.out.println("✅ 'Yes, close' confirmed via JS.");
//		    
//		} catch (Exception e) {
//		    System.out.println("⚠️ Close flow failed: " + e.getMessage());
//		    
//		    // If the 'Yes, close' button fails, we MUST get rid of the overlay manually
//		    js.executeScript(
//		        "var swal = document.querySelector('.swal2-container'); if(swal) swal.remove();" +
//		        "var mui = document.querySelector('.MuiDialog-root'); if(mui) mui.remove();" +
//		        "document.body.classList.remove('swal2-shown', 'swal2-height-auto');"
//		    );
//		    
//		    // Refresh is the ultimate backup
//		    driver.navigate().refresh();
//		    Thread.sleep(3000);
//		}
	} // This closes the enterEmployeeDetails method
} // This closes the AddEmployee class