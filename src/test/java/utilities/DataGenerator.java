package utilities;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.github.javafaker.Faker;

public class DataGenerator {

	// Faker initialized with Indian Locale for realistic names
	private static final Faker faker = new Faker(new Locale("en-IND"));
	private static final Random random = new Random();

//    private WebDriver driver;
	JavascriptExecutor js;
	WebDriverWait wait;

	public DataGenerator(WebDriver driver) {
//        this.driver = driver;
		this.js = (JavascriptExecutor) driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	}

	public String getNextBedSerial() {
		// Takes the current system time and picks the last 3 digits
		// This changes every millisecond
		long time = System.currentTimeMillis();
		String lastThree = String.valueOf(time).substring(String.valueOf(time).length() - 3);

		// Ensure it doesn't start with 0 (optional)
		if (lastThree.startsWith("0")) {
			return "1" + lastThree.substring(1);
		}
		return lastThree;
	}

	// 1. Generate First Name via Faker
	public static String generateFirstName() {
		return faker.name().firstName();
	}

	// 2. Generate Last Name via Faker
	public static String generateLastName() {
		return faker.name().lastName();
	}

	// 3. Generate Email based on the generated names
	public static String generateEmail(String first) {
		// Removes any spaces if Faker generates a double name (like "Mary Anne")
		return first.toLowerCase().replace(" ", "") + "@gmail.com";
	}

	// 4. Generate Mobile Number (10 digits starting with 7, 8, or 9)
	public static String generateMobileNumber() {
		int firstDigit = random.nextInt(3) + 7; // Picks 7, 8, or 9
		String rest = faker.number().digits(9);
		return firstDigit + rest;
	}

	// 5. Generate PAN Number (3 Uppercase Letters + 7 Digits)
	public static String generatePAN() {
		StringBuilder sb = new StringBuilder();
		// 3 Random Uppercase Letters
		for (int i = 0; i < 3; i++) {
			sb.append((char) ('A' + random.nextInt(26)));
		}
		// 7 Random Digits
		sb.append(faker.number().digits(7));
		return sb.toString();
	}

	public static String generateDOB() {
	    // Change 18 to 19 to ensure they have definitely passed their 18th birthday
	    int randomAge = 21 + random.nextInt(41); 
	    int year = LocalDate.now().getYear() - randomAge;
	    
	    int month = 1 + random.nextInt(12);
	    int day = 1 + random.nextInt(28); 

	    LocalDate dob = LocalDate.of(year, month, day);
	    return dob.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}

	// 7. Generate Random Gender
	public static String generateGender() {
		return random.nextBoolean() ? "Male" : "Female";
	}

	// Generates a random male name for the Father/Guardian field
	// Generates only a single first name (Male) for the Father field
	public static String generateFatherName() {
		return faker.name().firstName();
	}

	// 1. Generate 3-Digit House Number (e.g., 100 to 999)
	public static String generateHouseNo() {
		return String.valueOf(random.nextInt(900) + 100);
	}

	// 2. Generate Street Name (1 or 2 words)
	public static String generateStreetName() {
		// Faker.address().streetName() usually returns "Main St" or "Park Road"
		return faker.address().streetName();
	}

	// Your specific city list
	private static final String[] karnatakaCities = { "Arsikere", "Mysuru", "Murudeshwara", "Shikarpur", "Arkalgud",
			"Belagavi", "Bantval", "Bengaluru", "Channapatna", "Dharwad", "Gokak", "Hampi", "Jamkhandi", "Kalaburgi",
			"Nelamangala", "Ranibennur", "Shimoga", "Tumakuru", "Udupi", "Yadgir" };

	// New method to get a random city from your list
	public static String generateCity() {
		return karnatakaCities[random.nextInt(karnatakaCities.length)];
	}

	public static String generateBedNumber() {
		// Generates a random number between 100 and 999
		return String.valueOf(100 + random.nextInt(899));
	}

	// Add Employee

	// 1. Random Blood Group
	public static String generateBloodGroup() {
		String[] bloodGroups = { "A+", "B+", "O+", "AB+" };
		return bloodGroups[random.nextInt(bloodGroups.length)];
	}

	// 2. Random Marital Status
	public static String generateMaritalStatus() {
		String[] status = { "Separated", "Unmarried", "Married", "Single" };
		return status[random.nextInt(status.length)]; // Note: use status.length if it's an array
	}

	// 3. Random Relation
	public static String generateRelation() {
		String[] relations = { "Father", "Brother", "Friend" };
		return relations[random.nextInt(relations.length)];
	}

	// 4. Random Qualification
	public static String generateQualification() {
		String[] qualifications = { "Bachelor's Degree in Medicine", "Doctor of Medicine", "Master's Degree in Nursing",
				"Master's in Public Health" };
		return qualifications[random.nextInt(qualifications.length)];
	}

	
	// 5. Generate Random Address (5-7 words)
	public static String generateFullAddress() {
	    // This creates a format like: "402, 5th Main, Koramangala Area"
	    String houseNo = String.valueOf(random.nextInt(900) + 100);
	    String street = faker.address().streetName();
	    String building = faker.address().buildingNumber();
	    
	    String fullAddress = houseNo + ", " + building + " " + street + " Layout";
	    
	    // Fallback: If for some reason Faker generates a very short string, 
	    // we use a sentence with 6 words.
	    if (fullAddress.split("\\s+").length < 5) {
	        return faker.lorem().sentence(6).replace(".", "");
	    }
	    
	    return fullAddress;
	}
	
	public static String getProfilePhotoPath(String gender) {
	    String baseName = gender.equalsIgnoreCase("Male") ? "men.jpg" : "women.jpg";
	    // Using your established directory structure
	    return "C:\\oops\\HIMS_V2_01\\Resources\\Images\\" + baseName;
	}
	
	// 8. Linked Department Data Structure
	// Format: {Dept, Category, Designation, Specialization, Group, DocType}
	// 1. Your Mapping (Keep this as your base reference)
	// Add all your departments here once.
	private static final String[][] hrmsMapping = {
			{"Emergency Medicine", "Medical Staff", "ER Doctor", "Emergency Medicine", "Emergency Physicians", "Specialist"},
		    {"Radiology", "Medical Staff", "Doctor", "Radiology", "Radiologists", "Specialist"}, // ADD THIS
		    {"Pathology", "Medical Staff", "Doctor", "Pathology", "Pathologists", "Specialist"}, // ADD THIS
	    {"Laboratory Medicine", "Medical Staff", "Doctor", "General Medicine", "General Practitioners", "Specialist"},
	    {"Neurology", "Medical Staff", "Doctor", "Neurology", "Neurologists", "Specialist"},
	    {"General Nursing", "Nursing Staff", "Registered Nurse", "General Medicine", "General Practitioners", "Specialist"},
	    {"Dermatology", "Medical Staff", "Doctor", "Dermatology", "Dermatologists", "Specialist"},
	    {"General Surgery", "Medical Staff", "Surgeon", "Surgery (General Surgery)", "Surgeons", "General/Base Doctor"},
	    {"Cardiology", "Medical Staff", "Doctor", "Cardiology", "Cardiologists", "Specialist"},
	    {"Anesthesia", "Medical Staff", "Anesthetist", "Anesthesiology", "Anesthesiologists", "Specialist"},
	    {"Pathology", "Technical Staff", "Lab Technician", "Pathology", "Pathologists", "Specialist", "LAB_TECHNICIAN"}
	};

	// Update this method to allow testing both
	public static String[] getDataByDeptAndCategory(String deptName, String categoryName) {
	    for (String[] row : hrmsMapping) {
	        if (row[0].equalsIgnoreCase(deptName) && row[1].equalsIgnoreCase(categoryName)) {
	            return row.clone();
	        }
	    }
	    return hrmsMapping[0].clone(); 
	}

	// 2. Updated Method to handle random Designations
	public static String[] getRandomHrmsRow() {
	    // Pick a random row from your mapping
	    int rowIndex = random.nextInt(hrmsMapping.length);
	    String[] selectedRow = hrmsMapping[rowIndex].clone(); // Clone to avoid modifying the original array

	    String dept = selectedRow[0];

	    // Handle Random Designations for General Surgery
	    if (dept.equals("General Surgery")) {
	        String[] gsDesignations = {"Doctor", "Surgeon", "Assistant Surgeon"};
	        selectedRow[2] = gsDesignations[random.nextInt(gsDesignations.length)];
	    } 
	    // Handle Random Designations for Anesthesia
	    else if (dept.equals("Anesthesia")) {
	        String[] anesDesignations = {"Anesthetist", "Assistant Anesthetist"};
	        selectedRow[2] = anesDesignations[random.nextInt(anesDesignations.length)];
	    }
	    // Handle Random Designations for General Nursing
	    else if (dept.equals("General Nursing")) {
	        String[] nurseDesignations = {"Nurse", "Registered Nurse", "Scrub Nurse"};
	        selectedRow[2] = nurseDesignations[random.nextInt(nurseDesignations.length)];
	    }

	    return selectedRow;
	}
	
	
	// 9. Experience (Random number within 15 years)
	public static String generateExperienceYears() {
	    return String.valueOf(random.nextInt(15) + 1);
	}

	// 10. Date of Joining (Always Today's Date)
	public static String generateTodayDate() {
	    return LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}

	// 11. Bank Account Type
	public static String generateAccountType() {
	    String[] types = {"Salary Account", "Current Account", "Savings Account"};
	    return types[random.nextInt(types.length)];
	}

	// 12. Bank Name
	public static String generateBankName() {
	    String[] banks = {"HDFC Bank", "ICICI Bank", "Axis Bank", "State Bank of India"};
	    return banks[random.nextInt(banks.length)];
	}

	// 13. Bank Account Number (Random 10 digits)
	public static String generateBankAccNum() {
	    return faker.number().digits(10);
	}

	// 14. IFSC Code (First 4 of Bank + 6 digits)
	public static String generateIFSC(String bankName) {
	    String prefix = bankName.substring(0, 4).toUpperCase();
	    return prefix + faker.number().digits(6);
	}

	// 15. Assigned Payroll (Within 500,000)
	public static String generateSalary() {
	    return String.valueOf(random.nextInt(400001) + 100000); // Between 1L and 5L
	}

	// 16. Insurance Type
	public static String generateInsuranceType() {
	    return random.nextBoolean() ? "Health Insurance" : "Life Insurance";
	}
	
	// 17. 10 Digit Number Generator (For HC and HPR)
	public static String generate10DigitNumber() {
	    return faker.number().digits(10);
	}
}
