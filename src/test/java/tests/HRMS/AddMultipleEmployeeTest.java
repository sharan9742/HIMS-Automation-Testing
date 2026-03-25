package tests.HRMS;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HRMS.AddEmployee;

public class AddMultipleEmployeeTest extends BaseClass {

	 @Test(dataProvider = "employeeData")
	    public void addEmployee(
	            String empFname, String empLname, String gender, String Dob, String bloodGroup,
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
		 		
		    driver.navigate().refresh();
		 
	        AddEmployee addEmployee = new AddEmployee(driver);

	        addEmployee.enterEmployeeDetails(
	                empFname, empLname, gender, Dob, bloodGroup, maritalStatus, email, phoneNum,
	                EmePerName, EmePNum, EmeRel, countryName, stateName, cityName, postalCode,
	                idProofName, idProofNum, qualification, EmpAddress, EmpType, EmpDept,
	                EmpCategory, EmpDesignation, isManager, isDoctor, approveLeave, experience,
	                yearOfExp, WorkEmail, reportMang, DateOfJoin, EmpAccType, EmpBankName,
	                EmpAccNum, IFSCCode, PayrollAmount, PayrollTemp, WorkHours, EmpStatus,
	                EmpInsuranceType, ApprovedLeaves, LeaveApprover, DocType, DocSepci,
	                DocGroup, HCNum, HPRNum, NumOfFreeVisit, IPChargeCount, OPVisitPeriod,
	                VisitValidity, SlotIntervalTime, AppBookingDays
	        );
	    }

	    // ✅ DataProvider with YOUR XML DATA
	    @DataProvider(name = "employeeData")
	    public Object[][] getEmployeeData() {

	        return new Object[][]{

	                // ===== Employee 1 (Doctor - Jamil) =====
	                {
	                	"Naveen", "K", "Male", "15/08/1999", "O+",
	                    "Single", "navi@gmail.com", "9123456788",
	                    "Mahesh", "9012345678", "Father",
	                    "India", "Karnataka", "Banavar", "560001",
	                    "PAN", "1234567890", "Doctor of Medicine",
	                    "BTM Layout", "Full Time", "Ambulance",
	                    "Medical Staff", "Doctor",
	                    false, true, false, true,
	                    "6", "navi@gmail.com", "Neel", "20/03/2026",
	                    "Salary Account", "ICICI Bank", "9876543211",
	                    "ICIC0001234", "850000", "DOCTOR_SPECIALIST",
	                    "8", "Active", "Health Insurance", "24",
	                    "Neel",
	                    "Specialist", "Emergency Medicine", "Emergency Physicians",
	                    "99887766554433", "77665544332211",
	                    "5", "20", "5", "10", "15", "10"
	                },

	                // ===== Employee 2 (Nurse - Zoya) =====
	                {
	                	"Zoya", "K", "Female", "12/04/1990", "B+",
	                    "Married", "zoya@gmail.com", "9876123434",
	                    "sahil", "9843690695", "Brother",
	                    "India", "Karnataka", "Arsikere", "577201",
	                    "PAN", "BGX1236678", "Master's Degree in Nursing",
	                    "Tilak Nagar", "Full Time", "General Nursing",
	                    "Nursing Staff", "Nurse",
	                    false, false, false, true,
	                    "8", "zoya@gmail.com", "Neel", "23/03/2026",
	                    "Salary Account", "HDFC Bank", "5012345674",
	                    "HDFC0000140", "300000", "NURSE",
	                    "8", "Active", "Health Insurance", "21",
	                    "Neel","Specialist", "Anesthesiology", "Anesthesiologists",
	                    "99887766554433", "77665544332211",
	                    "5", "20", "5", "10", "15", "10"
	                }
	        };
	    }
	
}



    

