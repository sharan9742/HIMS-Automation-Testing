package tests.HRMS;

import org.testng.annotations.Test;

import base.BaseClass;
import io.qameta.allure.Description;
import pages.HRMS.AddEmployee;

public class AddEmployeeTest extends BaseClass {
	
	@Test
	@Description("Verify Add Employee functionality")
    public void addEmployee() throws InterruptedException{
		
		AddEmployee addEmployeeD = new AddEmployee(driver);
		addEmployeeD.enterEmployeeDetails (
				"Monica",
				"A",
				"Male",
				"12/04/1998",
				"B+",
				"Married",
				"monica@gmail.com",
				"9876123896",
				"Rakesh",
				"8912457689",
				"Brother",
				"India",
				"Karnataka",
				"Shimoga",
				"577201",
				"PAN",
				"BGX1235378",
				"Diploma in Nursing",
				"#290, Tilak Nagara, 2nd Cross",
				"Full Time",
				"General Nursing",
				"Nursing Staff",
				"Registered Nurse",
				false,     // Is Manager
	            false,    // Is Doctor
	            false,     // Can Approve Leave
	            true,
	            "8",
	            "monica@gmail.com",
	            "Neel",
	            "16/03/2026",
	            "Salary Account",
	            "HDFC Bank",
	            "5012345674",
	            "HDFC0000140",
	            "300000",
	            "NURSE",
	            "8",
	            "Active",
	            "Health Insurance",
	            "21",
	            "Neel",
	            "General/Base Doctor",
	            "Surgery (General Surgery)",
	            "General Practitioners",
	            "94394397633483",
	            "23276883327262",
	            "3",
	            "15",
	            "3",
	            "7",
	            "15",
	            "7");
	}
	
}
