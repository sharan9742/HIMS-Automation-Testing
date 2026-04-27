package tests.HRMS;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import base.BaseClass;
import pages.HRMS.AddEmployee;
import utilities.DataGenerator;

public class AddMultipleEmployeeTest extends BaseClass {

	@Test(dataProvider = "employeeData")
	public void addEmployee(String empFname, String empLname, String gender, String Dob, String bloodGroup,
			String maritalStatus, String email, String phoneNum, String EmePerName, String EmePNum, String EmeRel,
			String cityName, String idProofNum, String qualification, String EmpAddress, String photoPath,
			String EmpDept, String EmpCategory, String EmpDesignation, boolean isManager, boolean isDoctor,
			boolean approveLeave, boolean experience, String yearOfExp, String WorkEmail, String reportMang,
			String DateOfJoin, String EmpAccType, String EmpBankName, String EmpAccNum, String IFSCCode,
			String PayrollAmount, String PayrollTemp, String LeaveApprover, String DocType, String DocSepci,
			String DocGroup, String HCNum, String HPRNum

	) throws InterruptedException {

		AddEmployee addEmployee = new AddEmployee(driver);

		addEmployee.enterEmployeeDetails(empFname, empLname, gender, Dob, bloodGroup, maritalStatus, email, phoneNum,
				EmePerName, EmePNum, EmeRel, cityName, idProofNum, qualification, EmpAddress, photoPath, EmpDept,
				EmpCategory, EmpDesignation, isManager, isDoctor, approveLeave, experience, yearOfExp, WorkEmail,
				reportMang, DateOfJoin, EmpAccType, EmpBankName, EmpAccNum, IFSCCode, PayrollAmount, PayrollTemp,
				LeaveApprover, DocType, DocSepci, DocGroup, HCNum, HPRNum);
	}

	@DataProvider(name = "employeeData")
	public Object[][] getEmployeeData() {
		// Define pairs of {Dept, Category}
		String[][] testCases = { 
//				{ "General Medicine", "Medical Staff" }, 
//				{ "Anesthesia", "Medical Staff" }, // This will create a Doctor
				{ "Pathology", "Technical Staff" } // This will create a Lab Tech
//				{ "General Nursing", "Nursing Staff" },
//				{ "General Nursing", "Nursing Staff" },
//				{ "General Medicine", "Medical Staff" } 
		};
		Object[][] data = new Object[testCases.length][39];

		for (int i = 0; i < testCases.length; i++) {
			// Look up the rules for the specific department name
			String[] hrmsRow = DataGenerator.getDataByDeptAndCategory(testCases[i][0], testCases[i][1]);
			String fName = DataGenerator.generateFirstName();
			String gender = DataGenerator.generateGender();
			String bankName = DataGenerator.generateBankName();
			boolean isDoctor = hrmsRow[1].equalsIgnoreCase("Medical Staff");

			data[i] = new Object[] { fName, DataGenerator.generateLastName(), gender, DataGenerator.generateDOB(),
					DataGenerator.generateBloodGroup(), DataGenerator.generateMaritalStatus(),
					DataGenerator.generateEmail(fName), DataGenerator.generateMobileNumber(),
					DataGenerator.generateFirstName(), DataGenerator.generateMobileNumber(),
					DataGenerator.generateRelation(), DataGenerator.generateCity(), DataGenerator.generatePAN(),
					DataGenerator.generateQualification(), DataGenerator.generateFullAddress(),
					DataGenerator.getProfilePhotoPath(gender),

					hrmsRow[0], hrmsRow[1], hrmsRow[2], // Correct Dept, Category, Desig
					false, isDoctor, false, true, DataGenerator.generateExperienceYears(),
					DataGenerator.generateEmail(fName), "Aayushmaan A", DataGenerator.generateTodayDate(),
					DataGenerator.generateAccountType(), bankName, DataGenerator.generateBankAccNum(),
					DataGenerator.generateIFSC(bankName), DataGenerator.generateSalary(),
					hrmsRow[1].equalsIgnoreCase("Medical Staff") ? "DOCTOR_SPECIALIST" : "NURSE", "Aayushmaan A",

					hrmsRow[5], hrmsRow[3], hrmsRow[4], DataGenerator.generate10DigitNumber(),
					DataGenerator.generate10DigitNumber() };
		}
		return data;
	}
}