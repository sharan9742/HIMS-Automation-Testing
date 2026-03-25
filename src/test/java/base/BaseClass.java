package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;
import pages.LoginPage;
import utilities.AllureUtils;

public class BaseClass {

    // ❌ Remove static
    public WebDriver driver;

    @BeforeClass
    public void setup() {

        System.out.println("🚀 Launching Browser...");

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("http://13.233.178.34/dhr/login");

        System.out.println("🔐 Logging in...");

        // ✅ Login only once
        LoginPage lp = new LoginPage(driver);
        lp.loginToApplication("abc@gmail.com", "Super@123");

        System.out.println("✅ Login Successful");
    }

    @AfterMethod
    public void captureFailure(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {

            System.out.println("❌ Test Failed: " + result.getName());

            // Screenshot for Allure
            AllureUtils.saveScreenshot(driver);
        }
    }

    @AfterClass
    public void tearDown() {

        System.out.println("🛑 Closing Browser...");

        if (driver != null) {
            driver.quit();
        }
    }
}