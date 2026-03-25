package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage {

    WebDriver driver;
    WebDriverWait wait;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Click Login
    By loginBtn = By.xpath("//button[normalize-space()='Login Now']");

    // Username
    By userName = By.id("username");

    // Password
    By password = By.id("password");

    // Next Button
    By nextBtn = By.id("nextButton");

    // Organization Dropdown
    By orgDropdown = By.id("organization");

    // Organization Option
    By orgName = By.xpath("//option[normalize-space()='ABCHospital']");
  //option[text()='ABCHospital']
    // Click Login Button
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    // Enter Username
    public void enterUsername(String uname) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userName)).sendKeys(uname);
    }

    // Enter Password
    public void enterPassword(String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
    }

    // Click Next
    public void clickNext() {
        wait.until(ExpectedConditions.elementToBeClickable(nextBtn)).click();
    }

    // Select Organization
    public void selectOrganization() {
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(orgDropdown));
        dropdown.click();

        wait.until(ExpectedConditions.elementToBeClickable(orgName)).click();
        System.out.println("After Org Selection URL: " + driver.getCurrentUrl());
    }
    
    public void clickSignin() {
    	WebElement clicksigIn = driver.findElement(By.id("signInButton"));
    	clicksigIn.click();
    }
    
    public void loginToApplication(String username, String pass) {

        clickLogin();
        enterUsername(username);
        enterPassword(pass);
        clickNext();
        selectOrganization();
        clickSignin();
    }
}