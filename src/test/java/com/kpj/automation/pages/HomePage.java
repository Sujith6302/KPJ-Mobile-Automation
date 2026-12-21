package com.kpj.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    // Flutter UI Locators for the KPJ Home screen
    private final By mySchemesHeading =
            AppiumBy.accessibilityId("My Schemes");

    private final By homeTab =
            AppiumBy.accessibilityId("Home");

    public HomePage(AppiumDriver driver) {
        super(driver);
    }

    /**
     * Waits for the Home screen to load and confirms key elements are visible.
     */
    public boolean isHomePageDisplayed() {
        return isDisplayed(mySchemesHeading) && isDisplayed(homeTab);
    }
}
