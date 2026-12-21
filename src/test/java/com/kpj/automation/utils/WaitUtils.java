package com.kpj.automation.utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WaitUtils {

    private final AppiumDriver driver;
    private final long defaultTimeoutSeconds;

    public WaitUtils(AppiumDriver driver) {
        this.driver = driver;
        String configuredWait = ConfigReader.getProperty("explicit.wait");
        this.defaultTimeoutSeconds = (configuredWait != null && !configuredWait.isBlank())
                ? Long.parseLong(configuredWait.trim()) : 20L;
    }

    private WebDriverWait getWait(long timeoutSeconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    public WebElement waitForVisibility(By locator) {
        return waitForVisibility(locator, defaultTimeoutSeconds);
    }

    public WebElement waitForVisibility(By locator, long timeoutSeconds) {
        return getWait(timeoutSeconds).until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public List<WebElement> waitForAllVisible(By locator) {
        return getWait(defaultTimeoutSeconds).until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
        );
    }

    public WebElement waitForClickable(By locator) {
        return waitForClickable(locator, defaultTimeoutSeconds);
    }

    public WebElement waitForClickable(By locator, long timeoutSeconds) {
        return getWait(timeoutSeconds).until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    public List<WebElement> waitForMoreThanOne(By locator) {
        return getWait(defaultTimeoutSeconds).until(
                ExpectedConditions.numberOfElementsToBeMoreThan(locator, 1)
        );
    }
}
