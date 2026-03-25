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
		wait = new WebDriverWait(driver, Duration.ofSeconds(30));

	}
	By clickBtn = By.cssSelector("button[id='sidenav_menu'] svg");
	       
	// clickHRMS
	By clickHrBtn = By.xpath("//*[text()='HRMS']");
	// clickEmployee
	By clickempBtn = By.xpath("//span[text()='Employees']");
	// clickAddEmployee
	By clickAddEmployee = By.xpath("//*[text()='Add Employee']");
	@Step("Entering employee details")
	public void enterEmployeeDetails(String empFname, String empLname, String gender, String Dob, String bloodGroup,
			String maritalStatus, String email, String phoneNum, String EmePerName, String EmePNum, String EmeRel,
			String countryName, String stateName, String cityName, String postalCode, String idProofName,
			String idProofNum, String qualification, String EmpAddress, String EmpType, String EmpDept,
			String EmpCategory, String EmpDesignation, boolean isManager, boolean isDoctor, boolean approveLeave,
			boolean experience, String yearOfExp, String WorkEmail, String reportMang, String DateOfJoin,
			String EmpAccType, String EmpBankName, String EmpAccNum, String IFSCCode, String PayrollAmount,
			String PayrollTemp, String WorkHours, String EmpStatus, String EmpInsuranceType, String ApprovedLeaves,
			String LeaveApprover, String DocType, String DocSepci, String DocGroup, String HCNum, String HPRNum,
			String NumOfFreeVisit, String IPChargeCount, String OPVisitPeriod, String VisitValidity,
			String SlotIntervalTime, String AppBookingDays) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//WebElement menuBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("sidenav_menu")));
		//((JavascriptExecutor) driver).executeScript("arguments[0].click();", menuBtn); 
		wait.until(ExpectedConditions.elementToBeClickable(clickBtn)).click();		

		wait.until(ExpectedConditions.elementToBeClickable(clickHrBtn)).click();

		wait.until(ExpectedConditions.elementToBeClickable(clickempBtn)).click();
		
		// Wait for page load
		wait.until(ExpectedConditions.or(
		    ExpectedConditions.urlContains("employees"),
		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[contains(text(),'Employee List')]"))
		));


		wait.until(ExpectedConditions.elementToBeClickable(clickAddEmployee)).click();

		// enter First Name
		WebElement enterFName = driver.findElement(By.id("empFirstName"));
		enterFName.sendKeys(empFname);

		// enter Last Name
		WebElement enterLName = driver.findElement(By.id("empLastName"));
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
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + countryName + "']")))
				.click();

		// Select State
		WebElement selectStateName = driver.findElement(By.id("empState"));
		selectStateName.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + stateName + "']")))
				.click();
		// Select City
		WebElement selectCityName = driver.findElement(By.id("empCity"));
		selectCityName.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + cityName + "']")))
				.click();
		// Postal Code
		WebElement enterPostalCode = driver.findElement(By.id("empPostalCode"));
		enterPostalCode.click();
		enterPostalCode.sendKeys(postalCode);
		enterPostalCode.sendKeys(Keys.TAB);

		// ID Proof Name
		WebElement selectIdProof = driver.findElement(By.id("empIdProof"));
		selectIdProof.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + idProofName + "']")))
				.click();

		// ID Proof Number
		WebElement enterIdProofNum = driver.findElement(By.id("empIdProofNumber"));
		enterIdProofNum.click();
		enterIdProofNum.sendKeys(idProofNum);
		enterIdProofNum.sendKeys(Keys.TAB);

		// Qualification
		WebElement selectQualification = driver.findElement(By.id("empQualification"));
		selectQualification.click();

		wait.until(ExpectedConditions.elementToBeClickable(
			    By.xpath("//li[normalize-space()=\"" + qualification + "\"]")))
			    .click();

		// Address
		WebElement enterAddress = driver.findElement(By.id("empAddress"));
		enterAddress.click();
		enterAddress.sendKeys(EmpAddress);
		enterAddress.sendKeys(Keys.TAB);

		// Click Upload Passport Size Photo button
		WebElement uploadBtn = driver.findElement(By.xpath("//label[contains(.,'Upload Passport')]"));
		uploadBtn.click();

		Thread.sleep(2000);

		// Upload the file
		WebElement fileUpload = driver.findElement(By.xpath("//input[@type='file']"));
		fileUpload.sendKeys("C:\\oops\\HIMS_V2_01\\Resources\\Images\\women.jpg");

		Thread.sleep(2000);

		// Click Done button
		WebElement doneBtn = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[@id='doneUpload_successBtnComponent_button_label']")));
		doneBtn.click();
		System.out.println("Passport Photo is Uploaded");

		// Click Upload Signature button
		WebElement uploadBtn2 = driver.findElement(By.xpath("//label[contains(.,'Upload Signature')]"));
		uploadBtn2.click();

		Thread.sleep(2000);

		// Upload the file
		WebElement fileUploadsign = driver.findElement(By.xpath("//input[@type='file']"));
		fileUploadsign.sendKeys("C:\\oops\\HIMS_V2_01\\Resources\\Images\\sign.jpg");

		Thread.sleep(2000);

		// Click Done button
		WebElement doneBtn2 = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//span[@id='doneUpload_successBtnComponent_button_label']")));
		doneBtn2.click();
		System.out.println("Signature is Uploaded");

		// Click Next Button
		WebElement clickNextBtn = driver.findElement(By.id("nextEmployeePersonlaDetailsBtn_button"));
		clickNextBtn.click();

		// Next Page

		// Employee Type
		WebElement selectEmployeeType = driver.findElement(By.id("empTypeCode"));
		selectEmployeeType.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpType + "']")))
				.click();

		// Department
		WebElement selectDept = driver.findElement(By.id("departmentCode"));
		selectDept.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpDept + "']")))
				.click();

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
		enterDOJ.sendKeys(DateOfJoin);
		enterDOJ.sendKeys(Keys.TAB);

		// Emp Account Type
		WebElement selectAccType = driver.findElement(By.id("empBankAccountType"));
		selectAccType.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpAccType + "']")))
				.click();

		// Emp Bank Name
		WebElement selectBankName = driver.findElement(By.id("empBankNameCode"));
		selectBankName.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpBankName + "']")))
				.click();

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
		enterWorkingHours.sendKeys(WorkHours);
		enterWorkingHours.sendKeys(Keys.TAB);

		// Emp Status
		WebElement selectEmpStatus = driver.findElement(By.id("empStatus"));
		selectEmpStatus.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpStatus + "']")))
				.click();

		// Emp Insurance Type
		WebElement selectEmpInsurance = driver.findElement(By.id("empInsuranceType"));
		selectEmpInsurance.click();
		wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + EmpInsuranceType + "']")))
				.click();

		// Emp ApprovedLeaves
		WebElement enterApprovedLeaves = driver.findElement(By.id("empApprovedLeaves"));
		enterApprovedLeaves.click();
		enterApprovedLeaves.sendKeys(ApprovedLeaves);
		enterApprovedLeaves.sendKeys(Keys.TAB);

		// Emp Leave Approver
		WebElement selectLeaveApprover = driver.findElement(By.id("leaveApprovalLevel"));
		selectLeaveApprover.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'" + LeaveApprover + "')]")))
				.click();

		// close dropdown
		driver.findElement(By.tagName("body")).click();
		// Click Next
		WebElement clickNext2 = driver.findElement(By.id("employeeJobInformationSubmitButton_button"));
		clickNext2.click();
		
		//Doctor Configuration
		// Next page
		
		Thread.sleep(2000);

		// ✅ CONDITION STARTS HERE
		if (isDoctor) {

		    System.out.println("Doctor selected → Executing Doctor Configuration");
		// Doctor Type
		WebElement selectDoctorType = driver.findElement(By.id("drTypeCode"));
		selectDoctorType.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + DocType + "']")))
				.click();

		// Doctor Specialization
		WebElement selectDoctorSpeci = driver.findElement(By.id("drSpzCode"));
		selectDoctorSpeci.click();
		WebElement DoctorSpeci = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + DocSepci + "']")));
		js.executeScript("arguments[0].click();", DoctorSpeci);

		// Doctor Group
		WebElement selectDocGroup = driver.findElement(By.id("doctorGroupCode"));
		selectDocGroup.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[normalize-space()='" + DocGroup + "']")))
				.click();

		// Health Care Number
		WebElement enterHCNum = driver.findElement(By.id("regnNo"));
		enterHCNum.click();
		enterHCNum.sendKeys(HCNum);
		enterHCNum.sendKeys(Keys.TAB);

		// HPR Number
		WebElement enterHPRNum = driver.findElement(By.id("hprNumber"));
		enterHPRNum.click();
		enterHPRNum.sendKeys(HPRNum);
		enterHPRNum.sendKeys(Keys.TAB);

		// No Of Free Visit
		WebElement enterNoFreeVisit = driver.findElement(By.id("free_visit"));
		enterNoFreeVisit.click();
		enterNoFreeVisit.sendKeys(NumOfFreeVisit);
		enterNoFreeVisit.sendKeys(Keys.TAB);

		// Click CheckBox(Chargeable Doctor)
		WebElement clickCheckBox = driver.findElement(By.id("chargeableDoctor"));
		clickCheckBox.click();

		// No Of IP Chargeable Visit
		WebElement enterNumChargeIp = driver.findElement(By.id("ipChargeCount"));
		enterNumChargeIp.click();
		enterNumChargeIp.sendKeys(IPChargeCount);
		enterNumChargeIp.sendKeys(Keys.TAB);

		// OP Encounter Validity
		WebElement enterOPVisitValidity = driver.findElement(By.id("patIdValidityPeriod"));
		enterOPVisitValidity.click();
		enterOPVisitValidity.sendKeys(OPVisitPeriod);
		enterOPVisitValidity.sendKeys(Keys.TAB);

		// Patient Visit Validity
		WebElement enterPatientVisitValidity = driver.findElement(By.id("patIdVisitsValidity"));
		enterPatientVisitValidity.click();
		enterPatientVisitValidity.sendKeys(VisitValidity);
		enterPatientVisitValidity.sendKeys(Keys.TAB);

		// Slot Interval Time
		WebElement enterslotInterval = driver.findElement(By.id("slotInterval"));
		enterslotInterval.click();
		enterslotInterval.sendKeys(SlotIntervalTime);
		enterslotInterval.sendKeys(Keys.TAB);

		// Appointment Booking Days
		WebElement enterappBookingDays = driver.findElement(By.id("appBookDays"));
		enterappBookingDays.click();
		enterappBookingDays.sendKeys(AppBookingDays);
		enterappBookingDays.sendKeys(Keys.TAB);

		// 1. Click the Start Time clock icon
		WebElement startTimeClock = wait.until(ExpectedConditions.elementToBeClickable(
				By.xpath("//input[@id='slotStartTime-0']/following-sibling::div//button[@aria-label='Choose time']")));
		startTimeClock.click();

		// 2. Identify the Hour List specifically
		// Note: We use the aria-label "Select hours" to avoid the minutes list
		WebElement hourList = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("(//ul[@aria-label='Select hours'])[last()]")));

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

		// Click Next
		WebElement clickNext3 = driver.findElement(By.id("doctorConfigFormSubmitButton_button"));
		clickNext3.click();
		
		} else {

		    System.out.println("Non-Doctor (e.g., Nurse) → Skipping Doctor Configuration");

		    // Directly go to Confirm Page
		    wait.until(ExpectedConditions.visibilityOfElementLocated(
		        By.xpath("//button[normalize-space()='Confirm & Submit']")));

		}

		// Confirm And Submit
		WebElement clickConfirm = driver.findElement(By.xpath("//button[normalize-space()='Confirm & Submit']"));
		clickConfirm.click();

		System.out.println("✅ Employee Added Successfully");

	}
}