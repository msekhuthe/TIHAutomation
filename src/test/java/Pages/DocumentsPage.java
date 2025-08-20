package Pages;


import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class DocumentsPage {

    WebDriver driver;


    @FindBy(xpath = "//*[@id=\"documents\"]/span[2]")
    WebElement documentTab_xpath;

    @FindBy(xpath = "//div[contains(text(),'Official Insurance Documents')]")
    WebElement documentLayout_xpath;

    //--------------POLICY SCHEDULE-------------------

    @FindBy(id = "btnDownloadDocument_AMENDMENT")
    WebElement requestPolicyScheduleButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Please complete the below:')]")
    WebElement policySchedulePage_xpath;

    @FindBy(id = "NextBtn-question-steps")
    WebElement policyScheduleDoneButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Policy schedule')]")
    WebElement policyScheduleConfirmationPage_xpath;

    @FindBy(id = "btnQuickAmendDialogNext")
    WebElement policyScheduleConfirmationDoneButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Monthly payment date')]")
    WebElement homePage_xpath;

    //------------CROSSBORDER LETTER-------------------

    @FindBy(id = "btnDownloadDocument_CRBORDER")
    WebElement requestCRBorderButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Cross border letter')]")
    WebElement crossBorderLetterPage_xpath;

    @FindBy(id = "custom-dropdown")
    WebElement cRBorderDropDown_xpath;

    @FindBy(id = "2")
    WebElement cRBorderDropDownOption_xpath;

    @FindBy(id = "AdditionalDriver_1")
    WebElement cRBorderAdditionalDriver_xpath;

    @FindBy(id = "RegistrationNumber")
    WebElement cRBorderRegNumber_xpath;

    @FindBy(id = "EngineNumber")
    WebElement cRBorderEngineNumber_xpath;

    @FindBy(id = "VinNumber")
    WebElement cRBorderVinNumber_xpath;

    @FindBy(id = "FromDate")
    WebElement cRBorderStartDate_xpath;

    @FindBy(xpath = "//span[contains(text(),'28')]")
    WebElement getcRBorderStartDateOption_xpath;

    @FindBy(id = "ToDate")
    WebElement cRBorderEndDate_xpath;


    @FindBy(xpath = "//span[contains(text(),'30')]")
    WebElement getcRBorderEndDateOption_xpath;

    @FindBy(id = "NextBtn-question-steps")
    WebElement crBorderDoneButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Cross border letter')]")
    WebElement crBorderConfirmationPage_xpath;

    @FindBy(id = "btnQuickAmendDialogNext")
    WebElement crBorderConfirmationDoneButton_xpath;

    //-------------------TAX LETTER-------------------
    @FindBy(id = "btnDownloadDocument_TAXL")
    WebElement requestTaxLetterButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Tax letter')]")
    WebElement taxLetterPage_xpath;

    @FindBy(id = "custom-dropdown")
    WebElement taxLetterDropDown_xpath;

    @FindBy(id = "MT_1")
    WebElement taxLetterDropDownOption_xpath;

    @FindBy(id = "FromDate")
    WebElement taxLetterStartDate_xpath;

    @FindBy(xpath = "//span[contains(text(),'3')]")
    WebElement getTaxLetterStartDateOption_xpath;

    @FindBy(id = "ToDate")
    WebElement taxLetterEndDate_xpath;


    @FindBy(xpath = "//span[contains(text(),'19')]")
    WebElement getTaxLetterEndDateOption_xpath;

    @FindBy(id = "NextBtn-question-steps")
    WebElement taxLetterDoneButton_xpath;

    @FindBy(xpath = "//div[contains(text(),'Tax letter')]")
    WebElement taxLetterConfirmationPage_xpath;

    @FindBy(id = "btnQuickAmendDialogNext")
    WebElement taxLetterConfirmationDoneButton_xpath;





    public void clickDocumentsTab() {
        documentTab_xpath.click();
    }

    public void verifyDocumentLayout(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(visibilityOf(documentLayout_xpath));
        actualText = documentLayout_xpath.getText();
        Assert.assertEquals(actualText, "Official Insurance Documents");
    }
    //--------------POLICY SCHEDULE-------------------
    public void clickRequestPolicyScheduleButton() {
        requestPolicyScheduleButton_xpath.click();
    }

    public void verifyPolicySchedulePage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(visibilityOf(policySchedulePage_xpath));
        actualText = policySchedulePage_xpath.getText();
        Assert.assertEquals(actualText, "Please complete the below:");

    }

    public void clickPolicyScheduleDoneButton() {

        policyScheduleDoneButton_xpath.click();
    }

    public void verifyPolicyScheduleConfirmationPage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(visibilityOf(policyScheduleConfirmationPage_xpath));
        actualText = policyScheduleConfirmationPage_xpath.getText();
        Assert.assertEquals(actualText, "Policy schedule");

    }

    public void clickPolicyScheduleConfirmationDoneButton() {

        policyScheduleConfirmationDoneButton_xpath.click();
    }

    public void verifyHomePage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(visibilityOf(homePage_xpath));
        actualText = homePage_xpath.getText();
        Assert.assertEquals(actualText, "Monthly payment date");
    }

    //------------CROSSBORDER LETTER-------------------

    public void clickRequestCRBorderButton() {
        requestCRBorderButton_xpath.click();
    }

    public void verifyCRBorderPage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(visibilityOf(crossBorderLetterPage_xpath));
        actualText = crossBorderLetterPage_xpath.getText();
        Assert.assertEquals(actualText, "Cross border letter");

    }

    public void clickCRBorderDropdown() {
        cRBorderDropDown_xpath.click();
    }

    public void clickCRBorderOption() {
        cRBorderDropDownOption_xpath.click();
    }

    public void enterCRBorderAdditionalDriver(String additionalDriver) {
        cRBorderAdditionalDriver_xpath.sendKeys(additionalDriver);
    }

    public void enterCRBorderRegNumber(String regNumber) {
        cRBorderRegNumber_xpath.clear();
        cRBorderRegNumber_xpath.sendKeys(regNumber);
    }

    public void enterCRBorderEngineNumber(String engineNumber) {
        cRBorderEngineNumber_xpath.clear();
        cRBorderEngineNumber_xpath.sendKeys(engineNumber);
    }

    public void enterCRBorderVinNumber(String vinNumber) {
        cRBorderVinNumber_xpath.clear();
        cRBorderVinNumber_xpath.sendKeys(vinNumber);
    }

    public void clickCrBorderStartDateDropdown() {

        cRBorderStartDate_xpath.click();
    }

    public void selectCrBorderStartDate(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(getcRBorderStartDateOption_xpath));
        getcRBorderStartDateOption_xpath.click();

        // Try clicking "OK" if present
        try {
            By okButton = By.xpath("//button/span[text()='OK']");
            wait.until(ExpectedConditions.elementToBeClickable(okButton));
            driver.findElement(okButton).click();
        } catch (Exception e) {
            // If no OK button, try ESCAPE key
            Actions actions = new Actions(driver);
            actions.sendKeys(Keys.ESCAPE).perform();
        }

        // Wait for overlay to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("cdk-overlay-backdrop")));

    }

    public void clickCrBorderEndDateDropdown() {
        cRBorderEndDate_xpath.click();
    }

    public void selectCrBorderEndDate(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(getcRBorderEndDateOption_xpath));
        getcRBorderEndDateOption_xpath.click();

        // Try clicking "OK" if present
        try {
            By okButton = By.xpath("//button/span[text()='OK']");
            wait.until(ExpectedConditions.elementToBeClickable(okButton));
            driver.findElement(okButton).click();
        } catch (Exception e) {
            // If no OK button, try ESCAPE key
            Actions actions = new Actions(driver);
            actions.sendKeys(Keys.ESCAPE).perform();
        }

        // Wait for overlay to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("cdk-overlay-backdrop")));

    }

    public void clickCRBorderDoneButton(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Common overlay selectors (adjust to your app)
        By overlays = By.cssSelector(".cdk-overlay-backdrop, .mat-overlay-transparent-backdrop, .loading, .spinner, .overlay");

        // 1) Wait for any overlay/spinner to disappear
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(overlays));
        } catch (Exception ignored) {
            // continue — if overlay never appears that's fine
        }

        // 2) Wait for element visible and clickable
        wait.until(ExpectedConditions.visibilityOf(crBorderDoneButton_xpath));
        wait.until(ExpectedConditions.elementToBeClickable(crBorderDoneButton_xpath));

        // 3) Scroll to center of viewport (better than default)
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'center'});", crBorderDoneButton_xpath);

        // 4) Try normal click, then fallbacks if intercepted
        try {
            crBorderDoneButton_xpath.click();
            return;
        } catch (ElementClickInterceptedException e) {
            // try move + click
            try {
                new Actions(driver)
                        .moveToElement(crBorderDoneButton_xpath)
                        .pause(Duration.ofMillis(200))
                        .click()
                        .perform();
                return;
            } catch (Exception ignored) {

            }
        }
        // 5) If still blocked, try to click the overlay to dismiss it (if present)
        try {
            WebElement overlayElem = driver.findElement(By.cssSelector(".cdk-overlay-backdrop, .mat-overlay-transparent-backdrop"));
            if (overlayElem.isDisplayed()) {
                overlayElem.click();
                wait.until(ExpectedConditions.invisibilityOf(overlayElem));
            }
        } catch (Exception ignored) {

        }

        // 6) Final fallback: JavaScript click (bypasses Selenium's visibility checks)
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", crBorderDoneButton_xpath);
        } catch (Exception jsEx) {
            throw new RuntimeException("Failed to click crBorderDoneButton_xpath (normal, Actions and JS clicks failed).", jsEx);
        }
    }

    public void verifyCRBorderConfirmationPage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(visibilityOf(crBorderConfirmationPage_xpath));
        actualText = crBorderConfirmationPage_xpath.getText();
        Assert.assertEquals(actualText, "Cross border letter");

    }

    public void clickCRBorderConfirmationButton() {

        crBorderConfirmationDoneButton_xpath.click();
    }

    //-------------------TAX LETTER-------------------
    public void clickRequestTaxLetterButton(){
        requestTaxLetterButton_xpath.click();
    }
    public void verifyTaxLetterPage(String actualText){
        new WebDriverWait(driver, Duration.ofSeconds(80))
                .until(visibilityOf((taxLetterPage_xpath)));
        actualText = taxLetterPage_xpath.getText();
        Assert.assertEquals(actualText, "Tax letter");
    }
    public void clickTaxLetterDropdown() {
        taxLetterDropDown_xpath.click();
    }

    public void clickTaxLetterOption() {
        taxLetterDropDownOption_xpath.click();
    }

    public void clickTaxLetterStartDateDropdown() {

        taxLetterStartDate_xpath.click();
    }

    public void selectTaxLetterStartDate(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(getTaxLetterStartDateOption_xpath));
        getTaxLetterStartDateOption_xpath.click();

        // Try clicking "OK" if present
        try {
            By okButton = By.xpath("//button/span[text()='OK']");
            wait.until(ExpectedConditions.elementToBeClickable(okButton));
            driver.findElement(okButton).click();
        } catch (Exception e) {
            // If no OK button, try ESCAPE key
            Actions actions = new Actions(driver);
            actions.sendKeys(Keys.ESCAPE).perform();
        }

        // Wait for overlay to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("cdk-overlay-backdrop")));

    }

    public void clickTaxLetterEndDateDropdown() {
        taxLetterEndDate_xpath.click();
    }

    public void selectTaxLetterEndDate(WebDriver driver) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(getTaxLetterEndDateOption_xpath));
        getTaxLetterEndDateOption_xpath.click();

        // Try clicking "OK" if present
        try {
            By okButton = By.xpath("//button/span[text()='OK']");
            wait.until(ExpectedConditions.elementToBeClickable(okButton));
            driver.findElement(okButton).click();
        } catch (Exception e) {
            // If no OK button, try ESCAPE key
            Actions actions = new Actions(driver);
            actions.sendKeys(Keys.ESCAPE).perform();
        }

        // Wait for overlay to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("cdk-overlay-backdrop")));

    }
    public void clickTaxLetterDoneButton() {

        taxLetterDoneButton_xpath.click();
    }
    public void verifyTaxLetterConfirmationPage(String actualText) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(visibilityOf(taxLetterConfirmationPage_xpath));
        actualText = taxLetterConfirmationPage_xpath.getText();
        Assert.assertEquals(actualText, "Tax letter");

    }

    public void clickTaxLetterConfirmationButton() {

        taxLetterConfirmationDoneButton_xpath.click();
    }


}
