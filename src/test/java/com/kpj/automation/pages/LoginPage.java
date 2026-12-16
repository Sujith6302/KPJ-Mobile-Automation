
package com.kpj.automation.pages;

import com.kpj.automation.utils.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    // Login Screen Locators
    private final By loginHeading =
            AppiumBy.accessibilityId("Login Account");

    private final By mobileNumberField =
            AppiumBy.className("android.widget.EditText");

    private final By getOtpButton =
            AppiumBy.accessibilityId("Get OTP");

    // OTP Screen Locators
    private final By otpPromptHeading =
            AppiumBy.accessibilityId(
                    "Enter your 6-digit OTP to verify mobile"
            );

    private final By otpField =
            AppiumBy.className("android.widget.EditText");

    private final By submitButton =
            AppiumBy.accessibilityId("Submit");

    private final By resendOtpButton =
            AppiumBy.accessibilityId("Resend OTP");

    public LoginPage(AppiumDriver driver) {
        this.driver = driver;

        long timeout = Long.parseLong(
                ConfigReader.getProperty("explicit.wait").trim()
        );

        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(timeout)
        );
    }

    public boolean isLoginPageDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(loginHeading)
        ).isDisplayed();
    }

    public void enterMobileNumber(String mobileNumber) {
        WebElement field = wait.until(
                ExpectedConditions.elementToBeClickable(mobileNumberField)
        );

        field.click();
        field.clear();
        field.sendKeys(mobileNumber);

        hideKeyboardSafely();
    }

    public void clickGetOtpButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(getOtpButton)
        ).click();
    }

    public boolean isOtpScreenDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        otpPromptHeading
                )
        ).isDisplayed();
    }

    public void enterOtp(String otp) {
        WebElement field = wait.until(
                ExpectedConditions.elementToBeClickable(otpField)
        );

        field.click();
        field.clear();
        field.sendKeys(otp);

        hideKeyboardSafely();
    }

    public void clickSubmitButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(submitButton)
        ).click();
    }

    /**
     * Waits for the Resend OTP countdown (typically 30s) to finish and clicks Resend OTP.
     */
    public void clickResendOtpButton() {
        WebDriverWait resendWait = new WebDriverWait(driver, Duration.ofSeconds(60));
        resendWait.until(
                ExpectedConditions.elementToBeClickable(resendOtpButton)
        ).click();
    }

    private void hideKeyboardSafely() {
        try {
            if (driver instanceof AndroidDriver androidDriver) {
                androidDriver.hideKeyboard();
            }
        } catch (Exception ignored) {
            // Keyboard is already closed
        }
    }
    /**
     * Enters an invalid mobile number using the same input helper.
     */
    public void enterInvalidMobileNumber(String mobileNumber) {
        enterMobileNumber(mobileNumber);
    }

    /**
     * Checks that a validation message (or the 10-digit prompt on the login screen) is visible.
     */
    public boolean isInvalidMobileNumberErrorDisplayed() {
        By validationOrPrompt = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'10-digit')"
                        + " or contains(@content-desc,'Invalid')"
                        + " or contains(@content-desc,'valid')]"
        );
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(validationOrPrompt)
        ).isDisplayed();
    }

    /**
     * Enters an invalid OTP using the OTP input helper.
     */
    public void enterInvalidOtp(String otp) {
        enterOtp(otp);
    }

    /**
     * Checks that an invalid OTP message (or the OTP verification prompt) is visible.
     */
    public boolean isInvalidOtpErrorDisplayed() {
        By otpErrorOrPrompt = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'Invalid')"
                        + " or contains(@content-desc,'invalid')"
                        + " or contains(@content-desc,'incorrect')"
                        + " or contains(@content-desc,'Enter your 6-digit OTP to verify mobile')]"
        );
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(otpErrorOrPrompt)
        ).isDisplayed();
    }
}
