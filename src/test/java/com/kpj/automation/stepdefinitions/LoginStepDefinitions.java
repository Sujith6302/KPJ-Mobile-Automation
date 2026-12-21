
package com.kpj.automation.stepdefinitions;

import com.kpj.automation.driver.DriverFactory;
import com.kpj.automation.pages.HomePage;
import com.kpj.automation.pages.LoginPage;
import com.kpj.automation.pages.MpinPage;
import com.kpj.automation.utils.ConfigReader;
import io.cucumber.java.en.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginStepDefinitions {

    private LoginPage loginPage;
    private MpinPage mpinPage;
    private HomePage homePage;

    @Given("the KPJ mobile application is launched")
    public void launchApplication() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        mpinPage = new MpinPage(DriverFactory.getDriver());
        homePage = new HomePage(DriverFactory.getDriver());

        assertTrue(
                loginPage.isLoginPageDisplayed(),
                "KPJ Login screen was not displayed"
        );
    }

    @Given("the user is logged into the KPJ application")
    public void loginToApplication() {
        enterMobileNumber();
        clickGetOtp();
        verifyOtpScreen();
        enterOtp();
        clickOtpSubmit();
        verifyMpinScreen();
        enterMpin();
        confirmMpin();
        verifyHomeScreen();
    }

    @When("the user enters the registered mobile number")
    public void enterMobileNumber() {
        loginPage.enterMobileNumber(ConfigReader.getTestData("valid.mobile"));
    }

    @When("the user clicks the Get OTP button")
    public void clickGetOtp() {
        loginPage.clickGetOtpButton();
    }

    @Then("the OTP verification screen should be displayed")
    public void verifyOtpScreen() {
        assertTrue(
                loginPage.isOtpScreenDisplayed(),
                "OTP screen was not displayed"
        );
    }

    @When("the user enters the valid OTP")
    public void enterOtp() {
        loginPage.enterOtp(ConfigReader.getTestData("valid.otp"));
    }

    @When("the user clicks the OTP Submit button")
    public void clickOtpSubmit() {
        loginPage.clickSubmitButton();
    }

    @When("the user clicks the Resend OTP button")
    public void clickResendOtp() {
        loginPage.clickResendOtpButton();
    }

    @Then("the MPIN screen should be displayed")
    public void verifyMpinScreen() {
        assertTrue(
                mpinPage.isMpinScreenDisplayed(),
                "M-PIN screen was not displayed"
        );
    }

    @When("the user enters the MPIN")
    public void enterMpin() {
        mpinPage.enterMpin(ConfigReader.getTestData("valid.mpin"));
    }

    @When("the user confirms the MPIN")
    public void confirmMpin() {
        mpinPage.confirmMpin();
    }

    @Then("the KPJ home screen should be displayed")
    public void verifyHomeScreen() {
        assertTrue(
                homePage.isHomePageDisplayed(),
                "KPJ Home screen was not displayed"
        );
    }
    @When("the user enters an invalid mobile number")
    public void enterInvalidMobileNumber() {
        loginPage.enterInvalidMobileNumber(ConfigReader.getTestData("invalid.mobile"));
    }

    @Then("the invalid mobile number error message should be displayed")
    public void verifyInvalidMobileNumberError() {
        assertTrue(
                loginPage.isInvalidMobileNumberErrorDisplayed(),
                "Invalid mobile number validation message was not displayed"
        );
    }

    @When("the user enters an invalid OTP")
    public void enterInvalidOtp() {
        loginPage.enterInvalidOtp(ConfigReader.getTestData("invalid.otp"));
    }

    @Then("the invalid OTP error message should be displayed")
    public void verifyInvalidOtpError() {
        assertTrue(
                loginPage.isInvalidOtpErrorDisplayed(),
                "Invalid OTP error message was not displayed"
        );
    }

    @When("the user enters an invalid MPIN")
    public void enterInvalidMpin() {
        mpinPage.enterInvalidMpin(ConfigReader.getTestData("invalid.mpin"));
    }

    @Then("the invalid MPIN error message should be displayed")
    public void verifyInvalidMpinError() {
        assertTrue(
                mpinPage.isInvalidMpinErrorDisplayed(),
                "Invalid MPIN error message was not displayed"
        );
    }

    @When("the user clicks the Forgot M-PIN link")
    public void clickForgotMpin() {
        mpinPage.clickForgotMpin();
    }

    @Then("the Forgot M-PIN screen should be displayed")
    public void verifyForgotMpinScreen() {
        assertTrue(
                mpinPage.isForgotMpinScreenDisplayed(),
                "Forgot M-PIN screen was not displayed"
        );
    }

    @When("the user enters the new M-PIN")
    public void enterNewMpin() {
        mpinPage.enterNewPin(ConfigReader.getTestData("new.mpin"));
    }

    @When("the user confirms the new M-PIN")
    public void confirmNewMpin() {
        mpinPage.enterConfirmPin(ConfigReader.getTestData("new.mpin"));
    }

    @When("the user clicks the Next button")
    public void clickNextOnForgotMpin() {
        mpinPage.clickNextButton();
    }
}
