package tests.Patients;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.Appointments.BookAppointments;
import pages.BedManagement.BookBed;
import pages.Patients.Registration;
import utilities.DataGenerator;

public class RegistrationTest extends BaseClass {

	@Test
	public void registerBulkPatients() throws InterruptedException {
		Registration reg = new Registration(driver);
		int totalPatients = 25;

		for (int i = 1; i <= totalPatients; i++) {
			System.out.println("🚀 Starting Registration for Patient #" + i);

			// 1. Generate unique data for THIS specific iteration
			String fName = DataGenerator.generateFirstName();
			String lName = DataGenerator.generateLastName();
			String email = DataGenerator.generateEmail(fName);
			String dob = DataGenerator.generateDOB();
			String gender = DataGenerator.generateGender();
			String mobile = DataGenerator.generateMobileNumber();
			String pan = DataGenerator.generatePAN();
			String city = DataGenerator.generateCity();
			String street = DataGenerator.generateStreetName();
			String father = DataGenerator.generateFatherName();

			// 2. Decide if patient is OP or IP (Alternate: Odd = OP, Even = IP)
			if (i % 2 != 0) {
				 //OP Registration
				reg.regPatient("OP", "General Consultation", fName, lName, dob, gender, email, "Aayushmaan A", mobile,
						pan, father, street, city, "Cash", "600");

				String uhid = reg.getUHID();
				new BookAppointments(driver).bookAppointment(uhid, "Aayushmaan A");
				System.out.println("✅ OP Patient #" + i + " registered and appointment booked.");
				
				

			} else {
				// IP Registration
				String bedNo = DataGenerator.generateBedNumber();
				reg.regPatient("IP", "Admission", fName, lName, dob, gender, email, "Aayushmaan A", mobile, pan,
						father, street, city, "", "");

				String encounter = reg.getEncounterNo();
	            // Pass the unique bed number here
	            new BookBed(driver).bookBed(encounter, bedNo);
				System.out.println("✅ IP Patient #" + i + " registered and bed assigned.");
				
			}

			// 3. Navigate back to start the next registration
			// This is critical for the loop to continue!
			reg.goToRegistrationPage();
			((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
		}
	}
}