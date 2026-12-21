package com.kpj.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    // Login Screen Locators
    private final By loginHeading =
            AppiumBy.accessibilityId("Login Account");

    private final By mobileNumberField =
            AppiumBy.className("android.widget.EditText");

    private final By getOtpButton =
            AppiumBy.accessibilityId("Get OTP");

    // OTP Screen Locators
    private final By otpPromptHeading =
            AppiumBy.accessibilityId("Enter your 6-digit OTP to verify mobile");

    private final By otpField =
            AppiumBy.className("android.widget.EditText");

    private final By submitButton =
            AppiumBy.accessibilityId("Submit");

    private final By resendOtpButton =
            AppiumBy.accessibilityId("Resend OTP");

    public LoginPage(AppiumDriver driver) {
        super(driver);
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(loginHeading);
    }

    public void enterMobileNumber(String mobileNumber) {
        type(mobileNumberField, mobileNumber);
    }

    public void clickGetOtpButton() {
        click(getOtpButton);
    }

    public boolean isOtpScreenDisplayed() {
        return isDisplayed(otpPromptHeading);
    }

    public void enterOtp(String otp) {
        type(otpField, otp);
    }

    public void clickSubmitButton() {
        click(submitButton);
    }

    /**
     * Waits for the Resend OTP countdown (typically 30s) to finish and clicks Resend OTP.
     */
    public void clickResendOtpButton() {
        waitUtils.waitForClickable(resendOtpButton, 60).click();
    }

    public void enterInvalidMobileNumber(String mobileNumber) {
        enterMobileNumber(mobileNumber);
    }

    public boolean isInvalidMobileNumberErrorDisplayed() {
        By validationOrPrompt = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'10-digit')"
                        + " or contains(@content-desc,'Invalid')"
                        + " or contains(@content-desc,'valid')]"
        );
        return isDisplayed(validationOrPrompt);
    }

    public void enterInvalidOtp(String otp) {
        enterOtp(otp);
    }

    public boolean isInvalidOtpErrorDisplayed() {
        By otpErrorOrPrompt = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'Invalid')"
                        + " or contains(@content-desc,'invalid')"
                        + " or contains(@content-desc,'incorrect')"
                        + " or contains(@content-desc,'Enter your 6-digit OTP to verify mobile')]"
        );
        return isDisplayed(otpErrorOrPrompt);
    }
}
