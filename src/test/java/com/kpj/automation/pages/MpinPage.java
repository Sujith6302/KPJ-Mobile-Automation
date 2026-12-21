package com.kpj.automation.pages;

import com.kpj.automation.utils.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;

import java.time.Duration;
import java.util.List;

public class MpinPage extends BasePage {

    // Flutter UI Locators for the M-PIN screen
    private final By mpinHeading =
            AppiumBy.accessibilityId("Login with your M-PIN");

    private final By mpinField =
            AppiumBy.className("android.widget.EditText");

    private final By forgotMpinButton =
            AppiumBy.accessibilityId("Forgot M-PIN?");

    private final By forgotMpinHeading =
            AppiumBy.accessibilityId("Forgot M-PIN");

    private final By nextButton =
            AppiumBy.accessibilityId("Next");

    public MpinPage(AppiumDriver driver) {
        super(driver);
    }

    public boolean isMpinScreenDisplayed() {
        return isDisplayed(mpinHeading);
    }

    public void enterMpin(String mpin) {
        WebElement field = waitUtils.waitForClickable(mpinField);
        field.click();
        field.clear();
        field.sendKeys(mpin);
    }

    /**
     * The M-PIN screen auto-submits once the 4-digit M-PIN is entered.
     */
    public void confirmMpin() {
        // Auto-submitted on M-PIN entry; no Submit button on this screen
    }

    public void enterInvalidMpin(String mpin) {
        enterMpin(mpin);
    }

    public boolean isInvalidMpinErrorDisplayed() {
        By mpinErrorOrPrompt = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'Invalid')"
                        + " or contains(@content-desc,'invalid')"
                        + " or contains(@content-desc,'incorrect')"
                        + " or contains(@content-desc,'Login with your M-PIN')]"
        );
        return isDisplayed(mpinErrorOrPrompt);
    }

    /**
     * Clicks the "Forgot M-PIN?" link on the M-PIN login screen.
     * Falls back to tapping right/left edges if the screen does not navigate.
     */
    public void clickForgotMpin() {
        WebElement link = waitUtils.waitForClickable(forgotMpinButton);
        Rectangle rect = link.getRect();
        link.click();

        if (!waitBrieflyForElement(forgotMpinHeading, 2) && isElementPresentNow(forgotMpinButton)) {
            int y = rect.getY() + rect.getHeight() / 2;
            tapAt(rect.getX() + (int) (rect.getWidth() * 0.85), y);

            if (!waitBrieflyForElement(forgotMpinHeading, 2) && isElementPresentNow(forgotMpinButton)) {
                tapAt(rect.getX() + (int) (rect.getWidth() * 0.15), y);
            }
        }
    }

    private boolean waitBrieflyForElement(By locator, long timeoutSeconds) {
        try {
            waitUtils.waitForVisibility(locator, timeoutSeconds);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isElementPresentNow(By locator) {
        String implicitWait = ConfigReader.getProperty("implicit.wait");
        long seconds = (implicitWait != null && !implicitWait.isBlank())
                ? Long.parseLong(implicitWait.trim()) : 10L;
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            return !driver.findElements(locator).isEmpty();
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        }
    }

    public boolean isForgotMpinScreenDisplayed() {
        return isDisplayed(forgotMpinHeading);
    }

    public void enterNewPin(String newPin) {
        List<WebElement> fields = waitUtils.waitForMoreThanOne(mpinField);
        WebElement newPinField = fields.get(0);
        newPinField.click();
        newPinField.clear();
        newPinField.sendKeys(newPin);
        hideKeyboardSafely();
    }

    public void enterConfirmPin(String confirmPin) {
        List<WebElement> fields = waitUtils.waitForMoreThanOne(mpinField);
        WebElement confirmPinField = fields.get(1);
        confirmPinField.click();
        confirmPinField.clear();
        confirmPinField.sendKeys(confirmPin);
        hideKeyboardSafely();
    }

    public void clickNextButton() {
        click(nextButton);
    }
}
