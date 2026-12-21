
package com.kpj.automation.driver;

import com.kpj.automation.utils.ConfigReader;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {

        if (driver == null) {
            createDriver();
        }

        return driver;
    }

    private static void createDriver() {

        String platform =
                ConfigReader.getProperty("platform");

        String serverUrl =
                ConfigReader.getProperty("appium.server.url");

        try {

            URL url = URI.create(serverUrl).toURL();

            if (platform.equalsIgnoreCase("Android")) {

                UiAutomator2Options options =
                        new UiAutomator2Options();

                options.setDeviceName(
                        ConfigReader.getProperty("android.device.name")
                );

                options.setAutomationName(
                        ConfigReader.getProperty("android.automation.name")
                );

                String platformVersion =
                        ConfigReader.getProperty("android.platform.version");

                if (platformVersion != null &&
                        !platformVersion.isBlank()) {
                    options.setPlatformVersion(platformVersion.trim());
                }

                String appPath =
                        ConfigReader.getProperty("android.app.path");

                if (appPath != null && !appPath.isBlank()) {
                    options.setApp(appPath.trim());
                }

                String appPackage =
                        ConfigReader.getProperty("app.package");

                String appActivity =
                        ConfigReader.getProperty("app.activity");

                if (appPackage != null && !appPackage.isBlank()) {
                    options.setAppPackage(appPackage.trim());
                }

                if (appActivity != null && !appActivity.isBlank()) {
                    options.setAppActivity(appActivity.trim());
                }

                // Allow any splash/redirect activity while launching com.wenoxo.elite_kp_jewellery
                options.setAppWaitActivity("*");

                String udid =
                        ConfigReader.getProperty("android.udid");

                if (udid != null && !udid.isBlank()) {
                    options.setUdid(udid.trim());
                }

                String noReset =
                        ConfigReader.getProperty("app.no.reset");

                if (noReset != null && !noReset.isBlank()) {
                    options.setNoReset(Boolean.parseBoolean(noReset.trim()));
                }

                // Automatically grant Android runtime permissions on fresh app launch
                options.setAutoGrantPermissions(true);

                driver = new AndroidDriver(url, options);
                applyImplicitWait();

                // Prevent UiAutomator2 from hanging on live camera / Flutter animations
                try {
                    ((AndroidDriver) driver).setSetting("waitForIdleTimeout", 50);
                } catch (Exception ignored) {
                }

                System.out.println(
                        "Android Driver initialized successfully"
                );

            } else if (platform.equalsIgnoreCase("iOS")) {

                XCUITestOptions options =
                        new XCUITestOptions();

                options.setDeviceName(
                        ConfigReader.getProperty("ios.device.name")
                );

                options.setAutomationName(
                        ConfigReader.getProperty("ios.automation.name")
                );

                String platformVersion =
                        ConfigReader.getProperty("ios.platform.version");

                if (platformVersion != null &&
                        !platformVersion.isBlank()) {
                    options.setPlatformVersion(platformVersion);
                }

                String bundleId =
                        ConfigReader.getProperty("ios.bundle.id");

                if (bundleId != null && !bundleId.isBlank()) {
                    options.setBundleId(bundleId);
                }

                driver = new IOSDriver(url, options);
                applyImplicitWait();

                System.out.println(
                        "iOS Driver initialized successfully"
                );

            } else {

                throw new IllegalArgumentException(
                        "Unsupported platform: " + platform
                );
            }

        } catch (MalformedURLException e) {

            throw new RuntimeException(
                    "Invalid Appium server URL", e
            );
        }
    }

    private static void applyImplicitWait() {
        String implicitWait = ConfigReader.getProperty("implicit.wait");
        if (implicitWait != null && !implicitWait.isBlank()) {
            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(Long.parseLong(implicitWait.trim()))
            );
        }
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;

            System.out.println("Driver closed successfully");
        }
    }
}
