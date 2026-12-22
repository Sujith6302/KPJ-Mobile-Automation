package com.kpj.automation.pages;

import com.kpj.automation.utils.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

import java.time.Duration;

public class ProfilePage extends BasePage {

    // Bottom navigation locators
    private final By homeNav = AppiumBy.accessibilityId("Home");
    private final By schemesNav = AppiumBy.accessibilityId("Schemes");
    private final By rewardsNav = AppiumBy.accessibilityId("Rewards");
    private final By profileNav = AppiumBy.accessibilityId("Profile");

    // Profile header & info locators
    private final By profileHeading = AppiumBy.accessibilityId("Settings");
    private final By profileUserInfo = AppiumBy.xpath(
            "//android.view.View[contains(@content-desc,'Joined')]"
    );
    private final By profileEditIcon = AppiumBy.xpath(
            "//android.widget.ImageView[not(@content-desc)]"
    );

    // Settings menu locators (exact content-desc from App Source)
    private final By changeMpinOption = AppiumBy.accessibilityId("Change M-Pin");
    private final By notificationOption = AppiumBy.accessibilityId("Notification");
    private final By supportOption = AppiumBy.accessibilityId("Support");
    private final By storeLocationOption = AppiumBy.accessibilityId("Store Location");
    private final By referAndEarnOption = AppiumBy.accessibilityId("Refer & Earn");
    private final By privacyPolicyOption = AppiumBy.accessibilityId("Privacy Policy");
    private final By termsAndConditionsOption = AppiumBy.accessibilityId("Terms And Conditions");
    private final By deleteAccountOption = AppiumBy.accessibilityId("Delete Account");
    private final By logoutOption = AppiumBy.accessibilityId("Logout");

    public ProfilePage(AppiumDriver driver) {
        super(driver);
    }

    public void openProfileTab() {
        click(profileNav);
    }

    public boolean isProfileScreenDisplayed() {
        return isDisplayed(profileHeading);
    }

    public boolean isUserProfileInfoDisplayed() {
        return isDisplayed(profileUserInfo);
    }

    public boolean isProfileEditOptionDisplayed() {
        return isDisplayed(profileEditIcon);
    }

    /**
     * Checks if a menu option is visible, scrolling down once if it is below the fold.
     */
    private boolean isOptionDisplayedWithScroll(By locator) {
        if (!isPresentImmediately(locator)) {
            scrollDown();
        }
        return isDisplayed(locator);
    }

    private void clickOptionWithScroll(By locator) {
        if (!isPresentImmediately(locator)) {
            scrollDown();
        }
        click(locator);
    }

    private boolean isPresentImmediately(By locator) {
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

    // Settings visibility checks
    public boolean isChangeMpinOptionDisplayed() { return isOptionDisplayedWithScroll(changeMpinOption); }
    public boolean isNotificationOptionDisplayed() { return isOptionDisplayedWithScroll(notificationOption); }
    public boolean isSupportOptionDisplayed() { return isOptionDisplayedWithScroll(supportOption); }
    public boolean isStoreLocationOptionDisplayed() { return isOptionDisplayedWithScroll(storeLocationOption); }
    public boolean isReferAndEarnOptionDisplayed() { return isOptionDisplayedWithScroll(referAndEarnOption); }
    public boolean isPrivacyPolicyOptionDisplayed() { return isOptionDisplayedWithScroll(privacyPolicyOption); }
    public boolean isTermsAndConditionsOptionDisplayed() { return isOptionDisplayedWithScroll(termsAndConditionsOption); }
    public boolean isDeleteAccountOptionDisplayed() { return isOptionDisplayedWithScroll(deleteAccountOption); }
    public boolean isLogoutOptionDisplayed() { return isOptionDisplayedWithScroll(logoutOption); }

    // Settings clicks
    public void clickChangeMpinOption() { clickOptionWithScroll(changeMpinOption); }
    public void clickNotificationOption() { clickOptionWithScroll(notificationOption); }
    public void clickSupportOption() { clickOptionWithScroll(supportOption); }
    public void clickStoreLocationOption() { clickOptionWithScroll(storeLocationOption); }
    public void clickReferAndEarnOption() { clickOptionWithScroll(referAndEarnOption); }
    public void clickPrivacyPolicyOption() { clickOptionWithScroll(privacyPolicyOption); }
    public void clickTermsAndConditionsOption() { clickOptionWithScroll(termsAndConditionsOption); }
    public void clickDeleteAccountOption() { clickOptionWithScroll(deleteAccountOption); }
    public void clickLogoutOption() { clickOptionWithScroll(logoutOption); }

    // Destination screen checks
    public boolean isChangeMpinScreenDisplayed() {
        return isDisplayed(AppiumBy.accessibilityId("Current M-PIN"));
    }

    public boolean isNotificationScreenDisplayed() {
        return isDisplayed(AppiumBy.xpath("//android.view.View[@content-desc='Notification']"));
    }

    public boolean isSupportScreenDisplayed() {
        return isDisplayed(AppiumBy.xpath("//android.view.View[@content-desc='Support']"));
    }

    public boolean isStoreLocationScreenDisplayed() {
        return isDisplayed(AppiumBy.xpath("//android.view.View[@content-desc='Store Location']"));
    }

    public boolean isReferAndEarnScreenDisplayed() {
        return isDisplayed(AppiumBy.xpath("//android.view.View[@content-desc='Refer & Earn']"));
    }

    public boolean isPrivacyPolicyScreenDisplayed() {
        return isDisplayed(AppiumBy.xpath("//android.view.View[@content-desc='Privacy Policy']"));
    }

    public boolean isTermsAndConditionsScreenDisplayed() {
        return isDisplayed(AppiumBy.xpath("//android.view.View[@content-desc='Terms And Conditions']"));
    }

    public boolean isDeleteAccountConfirmationDisplayed() {
        return isDisplayed(AppiumBy.accessibilityId("Are you sure you want to delete your account?"));
    }

    public boolean isLogoutConfirmationDisplayed() {
        return isDisplayed(AppiumBy.accessibilityId("Are you sure want to logout?"));
    }

    // Bottom navigation visibility checks
    public boolean isHomeNavDisplayed() { return isDisplayed(homeNav); }
    public boolean isSchemesNavDisplayed() { return isDisplayed(schemesNav); }
    public boolean isRewardsNavDisplayed() { return isDisplayed(rewardsNav); }
    public boolean isProfileNavDisplayed() { return isDisplayed(profileNav); }
}
