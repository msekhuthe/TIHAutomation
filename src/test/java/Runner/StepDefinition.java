package Runner;

import org.testng.annotations.Test;

@Test
public class StepDefinition extends Base {

    public void verifyLandingPageTest() {
        //takeScreenshots.takeSnapShot(driver, "LandingPageScreenshot");
        loginpage.VerifyWelcomeTextDisplayed("Welcome");
    }

    @Test(dependsOnMethods = "verifyLandingPageTest")
    public void enterIdPassportNumber() {

        loginpage.EnterIncorrectID("passw");
        //loginpage.EnterCorrectID("1234");
    }

    @Test(dependsOnMethods = "enterIdPassportNumber")
    public void correctID() {
        // loginpage.verifyWelcomeTextDisplayed("Welcome");
        loginpage.EnterCorrectID("Welcome", "9010039201082");
    }

    @Test(dependsOnMethods = "correctID")
    public void clickOnLoginButton() {
        loginpage.ClickLoginButton();
    }

    @Test(dependsOnMethods = "clickOnLoginButton")
    public void verifyOptionPage() {
        loginpage.VerifyOptionPageIsDisplayed("Select an option");
    }

    @Test(dependsOnMethods = "verifyOptionPage")
    public void clickOnPhoneNumberOption() {
        loginpage.SelectPhoneNumber();
    }

    @Test(dependsOnMethods = "clickOnPhoneNumberOption")
    public void verifyOtpPage() {
        loginpage.VerifyOtpPage("Log in to your account");
    }

    @Test(dependsOnMethods = "verifyOtpPage")
    public void incorrectOTP() {
        loginpage.EnterIncorrectOTP("111111");
    }

    @Test(dependsOnMethods = "incorrectOTP")
    public void enterCorrectOTP() {
        loginpage.EnterCorrectOTP("Log in to your account", "000000");
    }

    @Test(dependsOnMethods = "enterCorrectOTP")
    public void clickOnOTPLoginButton() {
        loginpage.ClickOTPLoginButton();
    }

    @Test(dependsOnMethods = "clickOnOTPLoginButton")
    public void verifyDashboardPage() {
        loginpage.VerifyDashboardPage("Monthly payment date");
        // takeScreenShots.takesSnapShot(driver, "Dashboard");
    }

    @Test(dependsOnMethods = "verifyDashboardPage")
    public void clickDocumentsTab() {
        documentsPage.clickDocumentsTab();
    }

    @Test(dependsOnMethods = "clickDocumentsTab")
    public void documentsLayoutPage() {
        documentsPage.verifyDocumentLayout("Official Insurance Documents");
    }

    @Test(dependsOnMethods = "documentsLayoutPage")
    public void requestPolicySchedule() {
        documentsPage.clickRequestPolicyScheduleButton();
    }
    @Test(dependsOnMethods = "requestPolicySchedule")
    public void verifyRequestPolicySchedulePage() {
        documentsPage.verifyPolicySchedulePage("Please complete the below:");
    }
    @Test(dependsOnMethods = "verifyRequestPolicySchedulePage")
    public void clickPolicyScheduleDoneButton() {
        documentsPage.clickPolicyScheduleDoneButton();

    }
    @Test(dependsOnMethods = "clickPolicyScheduleDoneButton")
    public void verifyPolicyScheduleConfirmationPage() {
        documentsPage.verifyPolicyScheduleConfirmationPage("Policy schedule");

    }
    @Test(dependsOnMethods = "verifyPolicyScheduleConfirmationPage")
    public void clickPolicyScheduleConfirmationDoneButton() {
        documentsPage.clickPolicyScheduleConfirmationDoneButton();

    }
    @Test(dependsOnMethods = "clickPolicyScheduleConfirmationDoneButton")
    public void verifyHomePage() {
        documentsPage.verifyHomePage("Monthly payment date");

    }

    //CrossBorder Letter Steps
    @Test(dependsOnMethods = "verifyHomePage")
    public void clickRequestCRBorderButton() {
        documentsPage.clickDocumentsTab();
        documentsPage.verifyDocumentLayout("Official Insurance Documents");
        documentsPage.clickRequestCRBorderButton();
        documentsPage.verifyCRBorderPage("Cross border letter");
        documentsPage.clickCRBorderDropdown();
        documentsPage.clickCRBorderOption();
        documentsPage.enterCRBorderAdditionalDriver("Additional");
        documentsPage.enterCRBorderRegNumber("Reg");
        documentsPage.enterCRBorderEngineNumber("Engine");
        documentsPage.enterCRBorderVinNumber("VIN");
        documentsPage.clickCrBorderStartDateDropdown();
        documentsPage.selectCrBorderStartDate(driver);
        documentsPage.clickCrBorderEndDateDropdown();
        documentsPage.selectCrBorderEndDate(driver);
        documentsPage.clickCRBorderDoneButton(driver);
        documentsPage.verifyCRBorderConfirmationPage("Cross border letter");
        documentsPage.clickCRBorderConfirmationButton();
    }
    @Test(dependsOnMethods = "clickRequestCRBorderButton")
    public void clickRequestTaxLetter(){
        documentsPage.verifyDocumentLayout("Official Insurance Documents");
        documentsPage.clickRequestTaxLetterButton();
        documentsPage.verifyTaxLetterPage("Tax letter");
        documentsPage.clickTaxLetterDropdown();
        documentsPage.clickTaxLetterOption();
        documentsPage.clickTaxLetterStartDateDropdown();
        documentsPage.selectTaxLetterStartDate(driver);
        documentsPage.clickTaxLetterEndDateDropdown();
        documentsPage.selectTaxLetterEndDate(driver);
        documentsPage.clickTaxLetterDoneButton();
        documentsPage.verifyTaxLetterConfirmationPage("Tax letter");
        documentsPage.clickTaxLetterConfirmationButton();


    }

}
