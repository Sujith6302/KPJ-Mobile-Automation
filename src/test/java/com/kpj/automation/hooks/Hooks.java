package com.kpj.automation.hooks;

import com.kpj.automation.driver.DriverFactory;
import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.nio.file.Files;
import java.nio.file.Path;

public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("Starting Scenario: " + scenario.getName());
        DriverFactory.getDriver();
        System.out.println("Appium Driver Started Successfully");
    }

    @After
    public void tearDown(Scenario scenario) {
        // Capture and attach a screenshot to the Cucumber report if the scenario failed
        if (scenario.isFailed()) {
            attachScreenshot(scenario);
        }

        System.out.println("Ending Scenario: " + scenario.getName());
        DriverFactory.quitDriver();
        System.out.println("Appium Driver Closed Successfully");
    }

    private void attachScreenshot(Scenario scenario) {
        try {
            AppiumDriver driver = DriverFactory.getDriver();
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());
                Path screenshotDir = Path.of("target", "screenshots");
                Files.createDirectories(screenshotDir);
                Files.write(screenshotDir.resolve("last-failure.png"), screenshot);
            }
        } catch (Exception e) {
            System.out.println("Unable to capture failure screenshot: " + e.getMessage());
        }
    }
}
