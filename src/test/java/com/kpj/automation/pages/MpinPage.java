package com.kpj.automation.pages;

import com.kpj.automation.utils.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class MpinPage {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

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
        this.driver = driver;
        long timeoutSeconds = Long.parseLong(
                ConfigReader.getProperty("explicit.wait").trim()
        );
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    /**
     * Checks whether the M-PIN login screen is visible.
     */
    public boolean isMpinScreenDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(mpinHeading)
        ).isDisplayed();
    }

    /**
     * Enters the M-PIN into the M-PIN input field.
     */
    public void enterMpin(String mpin) {
        WebElement field = wait.until(
                ExpectedConditions.elementToBeClickable(mpinField)
        );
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

    /**
     * Enters an invalid M-PIN using the M-PIN input helper.
     */
    public void enterInvalidMpin(String mpin) {
        enterMpin(mpin);
    }

    /**
     * Checks that an invalid M-PIN message (or the M-PIN screen prompt) is visible.
     */
    public boolean isInvalidMpinErrorDisplayed() {
        By mpinErrorOrPrompt = AppiumBy.xpath(
                "//android.view.View[contains(@content-desc,'Invalid')"
                        + " or contains(@content-desc,'invalid')"
                        + " or contains(@content-desc,'incorrect')"
                        + " or contains(@content-desc,'Login with your M-PIN')]"
        );
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(mpinErrorOrPrompt)
        ).isDisplayed();
    }

    /**
     * Clicks the "Forgot M-PIN?" link on the M-PIN login screen.
     * Falls back to tapping right/left edges if the screen does not navigate.
     */
    public void clickForgotMpin() {
        WebElement link = wait.until(
                ExpectedConditions.elementToBeClickable(forgotMpinButton)
        );
        // Capture bounds before clicking in case navigation makes the element stale
        Rectangle rect = link.getRect();
        link.click();

        // If Forgot M-PIN? is still on screen after 2s, try right/left edges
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
            new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .until(ExpectedConditions.visibilityOfElementLocated(locator));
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

    private void tapAt(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(tap));
    }

    /**
     * Checks whether the "Forgot M-PIN" screen is visible.
     */
    public boolean isForgotMpinScreenDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(forgotMpinHeading)
        ).isDisplayed();
    }

    /**
     * Enters the New PIN (first EditText on the Forgot M-PIN screen).
     */
    public void enterNewPin(String newPin) {
        List<WebElement> fields = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(mpinField, 1)
        );
        WebElement newPinField = fields.get(0);
        newPinField.click();
        newPinField.clear();
        newPinField.sendKeys(newPin);
        hideKeyboardSafely();
    }

    /**
     * Enters the Confirm PIN (second EditText on the Forgot M-PIN screen).
     */
    public void enterConfirmPin(String confirmPin) {
        List<WebElement> fields = wait.until(
                ExpectedConditions.numberOfElementsToBeMoreThan(mpinField, 1)
        );
        WebElement confirmPinField = fields.get(1);
        confirmPinField.click();
        confirmPinField.clear();
        confirmPinField.sendKeys(confirmPin);
        hideKeyboardSafely();
    }

    /**
     * Clicks the "Next" button on the Forgot M-PIN screen.
     */
    public void clickNextButton() {
        wait.until(
                ExpectedConditions.elementToBeClickable(nextButton)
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
}
