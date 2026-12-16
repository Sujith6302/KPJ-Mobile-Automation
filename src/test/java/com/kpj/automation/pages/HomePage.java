package com.kpj.automation.pages;

import com.kpj.automation.utils.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private final WebDriverWait wait;

    // Flutter UI Locators for the KPJ Home screen
    private final By mySchemesHeading =
            AppiumBy.accessibilityId("My Schemes");

    private final By homeTab =
            AppiumBy.accessibilityId("Home");

    public HomePage(AppiumDriver driver) {
        long timeoutSeconds = Long.parseLong(
                ConfigReader.getProperty("explicit.wait").trim()
        );
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    /**
     * Waits for the Home screen to load and confirms key elements are visible.
     */
    public boolean isHomePageDisplayed() {
        boolean hasMySchemes = wait.until(
                ExpectedConditions.visibilityOfElementLocated(mySchemesHeading)
        ).isDisplayed();

        boolean hasHomeTab = wait.until(
                ExpectedConditions.visibilityOfElementLocated(homeTab)
        ).isDisplayed();

        return hasMySchemes && hasHomeTab;
    }
}
