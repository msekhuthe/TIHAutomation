package Pages;

import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.IOException;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    @FindBy(xpath = "//div[contains(text(),'Welcome')]")
    WebElement welcomeText_xpath;


    @FindBy(xpath = "//input[@id='inpIdentity']")
    WebElement IDInput_xpath;

    @FindBy(xpath = "//button[@id= 'btnSubmit']")
    WebElement loginButton_xpath;


    @FindBy(xpath = "//div[contains(text(),'Select an option')]")
    WebElement option_xpath;

    @FindBy(xpath = "//*[@class= 'contact-detail']")
    WebElement SelectPhone_xpath;

    @FindBy(xpath = "//*[contains(text(),'Log in to your account')]")
    WebElement otpWelcome_xpath;

    @FindBy(xpath = "//input[@id= 'inpOtp']")
    WebElement otp_xpath;

    @FindBy(xpath = "//button[@id= 'btnVerify']")
    WebElement otpLoginButton_xpath;

    @FindBy(xpath = "//button[@id='btnRecaptureOTP']")
    WebElement recaptureOtpButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Monthly payment date')]")
    WebElement Dashboard_xpath;


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void VerifyWelcomeTextDisplayed(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(welcomeText_xpath));
        Assert.assertEquals(actualText, "Welcome");
    }

    public void EnterIncorrectID(String incorrectID) {
        //IDInput_xpath.sendKeys("12344");

        try {
            for (String incorrect : new String[]{incorrectID}) {
                IDInput_xpath.click();
                IDInput_xpath.clear();
                IDInput_xpath.sendKeys(incorrect);
                loginButton_xpath.click();
            }

        } catch (Exception e) {
            //test.fail("Failed to enter ID: " + e.getMessage());
            throw e;
        }
    }

    public void EnterCorrectID(String actualText, String correctID) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(welcomeText_xpath));
        Assert.assertEquals(actualText, "Welcome");

        try {

            IDInput_xpath.click();
            IDInput_xpath.clear();
            IDInput_xpath.sendKeys(correctID);

        } catch (Exception e) {
            //test.fail("Failed to enter ID: " + e.getMessage());
            throw e;
        }
    }


    public void ClickLoginButton() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(loginButton_xpath));
        loginButton_xpath.click();

    }

    public void VerifyOptionPageIsDisplayed(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOf(option_xpath));
        Assert.assertEquals(actualText, "Select an option");
    }

    public void SelectPhoneNumber() {
        SelectPhone_xpath.click();
    }

    public void VerifyOtpPage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(otpWelcome_xpath));
        Assert.assertEquals(actualText, "Log in to your account");
    }

    public void EnterIncorrectOTP(String incorrectOTP) {
        try {
            otp_xpath.click();
            otp_xpath.clear();
            otp_xpath.sendKeys(incorrectOTP);
            otpLoginButton_xpath.click();

        } catch (Exception e) {
            //test.fail("Failed to enter OTP: " + e.getMessage());
            throw e;
        }
    }

    public void EnterCorrectOTP(String actualText, String otp) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(otpWelcome_xpath));
        Assert.assertEquals(actualText, "Log in to your account");
        try {
            recaptureOtpButton_xpath.click();
            otp_xpath.click();
            otp_xpath.clear();
            otp_xpath.sendKeys(otp);
            //otpLoginButton_xpath.click();
        } catch (Exception e) {
            //test.fail("Failed to enter OTP: " + e.getMessage());
            throw e;
        }
    }

    public void ClickOTPLoginButton() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", otpLoginButton_xpath);
        otpLoginButton_xpath.click();
    }

    public void VerifyDashboardPage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOf(Dashboard_xpath));
        Assert.assertEquals(actualText, "Monthly payment date");
    }
}
