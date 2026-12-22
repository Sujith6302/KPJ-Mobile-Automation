package com.kpj.automation.stepdefinitions;

import com.kpj.automation.driver.DriverFactory;
import com.kpj.automation.pages.ProfilePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProfileStepDefinitions {

    private ProfilePage getProfilePage() {
        return new ProfilePage(DriverFactory.getDriver());
    }

    @When("the user opens the Profile tab")
    public void openProfileTab() {
        getProfilePage().openProfileTab();
    }

    @Then("the Profile screen should be displayed")
    public void verifyProfileScreenDisplayed() {
        assertTrue(getProfilePage().isProfileScreenDisplayed(), "Profile screen was not displayed");
    }

    @Then("the user profile information should be displayed")
    public void verifyUserProfileInfoDisplayed() {
        assertTrue(getProfilePage().isUserProfileInfoDisplayed(), "User profile information was not displayed");
    }

    @Then("the profile edit option should be displayed")
    public void verifyProfileEditOptionDisplayed() {
        assertTrue(getProfilePage().isProfileEditOptionDisplayed(), "Profile edit option was not displayed");
    }

    // Settings visibility steps
    @Then("the Change M-Pin option should be displayed")
    public void verifyChangeMpinOption() {
        assertTrue(getProfilePage().isChangeMpinOptionDisplayed(), "Change M-Pin option was not displayed");
    }

    @Then("the Notification option should be displayed")
    public void verifyNotificationOption() {
        assertTrue(getProfilePage().isNotificationOptionDisplayed(), "Notification option was not displayed");
    }

    @Then("the Support option should be displayed")
    public void verifySupportOption() {
        assertTrue(getProfilePage().isSupportOptionDisplayed(), "Support option was not displayed");
    }

    @Then("the Store Location option should be displayed")
    public void verifyStoreLocationOption() {
        assertTrue(getProfilePage().isStoreLocationOptionDisplayed(), "Store Location option was not displayed");
    }

    @Then("the Refer and Earn option should be displayed")
    public void verifyReferAndEarnOption() {
        assertTrue(getProfilePage().isReferAndEarnOptionDisplayed(), "Refer and Earn option was not displayed");
    }

    @Then("the Privacy Policy option should be displayed")
    public void verifyPrivacyPolicyOption() {
        assertTrue(getProfilePage().isPrivacyPolicyOptionDisplayed(), "Privacy Policy option was not displayed");
    }

    @Then("the Terms and Conditions option should be displayed")
    public void verifyTermsAndConditionsOption() {
        assertTrue(getProfilePage().isTermsAndConditionsOptionDisplayed(), "Terms and Conditions option was not displayed");
    }

    @Then("the Delete Account option should be displayed")
    public void verifyDeleteAccountOption() {
        assertTrue(getProfilePage().isDeleteAccountOptionDisplayed(), "Delete Account option was not displayed");
    }

    @Then("the Logout option should be displayed")
    public void verifyLogoutOption() {
        assertTrue(getProfilePage().isLogoutOptionDisplayed(), "Logout option was not displayed");
    }

    // Settings navigation steps
    @When("the user clicks the Change M-Pin option")
    public void clickChangeMpinOption() {
        getProfilePage().clickChangeMpinOption();
    }

    @Then("the Change M-Pin screen should be displayed")
    public void verifyChangeMpinScreen() {
        assertTrue(getProfilePage().isChangeMpinScreenDisplayed(), "Change M-Pin screen was not displayed");
    }

    @When("the user clicks the Notification option")
    public void clickNotificationOption() {
        getProfilePage().clickNotificationOption();
    }

    @Then("the Notification screen should be displayed")
    public void verifyNotificationScreen() {
        assertTrue(getProfilePage().isNotificationScreenDisplayed(), "Notification screen was not displayed");
    }

    @When("the user clicks the Support option")
    public void clickSupportOption() {
        getProfilePage().clickSupportOption();
    }

    @Then("the Support screen should be displayed")
    public void verifySupportScreen() {
        assertTrue(getProfilePage().isSupportScreenDisplayed(), "Support screen was not displayed");
    }

    @When("the user clicks the Store Location option")
    public void clickStoreLocationOption() {
        getProfilePage().clickStoreLocationOption();
    }

    @Then("the Store Location screen should be displayed")
    public void verifyStoreLocationScreen() {
        assertTrue(getProfilePage().isStoreLocationScreenDisplayed(), "Store Location screen was not displayed");
    }

    @When("the user clicks the Refer and Earn option")
    public void clickReferAndEarnOption() {
        getProfilePage().clickReferAndEarnOption();
    }

    @Then("the Refer and Earn screen should be displayed")
    public void verifyReferAndEarnScreen() {
        assertTrue(getProfilePage().isReferAndEarnScreenDisplayed(), "Refer and Earn screen was not displayed");
    }

    @When("the user clicks the Privacy Policy option")
    public void clickPrivacyPolicyOption() {
        getProfilePage().clickPrivacyPolicyOption();
    }

    @Then("the Privacy Policy screen should be displayed")
    public void verifyPrivacyPolicyScreen() {
        assertTrue(getProfilePage().isPrivacyPolicyScreenDisplayed(), "Privacy Policy screen was not displayed");
    }

    @When("the user clicks the Terms and Conditions option")
    public void clickTermsAndConditionsOption() {
        getProfilePage().clickTermsAndConditionsOption();
    }

    @Then("the Terms and Conditions screen should be displayed")
    public void verifyTermsAndConditionsScreen() {
        assertTrue(getProfilePage().isTermsAndConditionsScreenDisplayed(), "Terms and Conditions screen was not displayed");
    }

    @When("the user clicks the Delete Account option")
    public void clickDeleteAccountOption() {
        getProfilePage().clickDeleteAccountOption();
    }

    @Then("the Delete Account confirmation screen should be displayed")
    public void verifyDeleteAccountConfirmationScreen() {
        assertTrue(getProfilePage().isDeleteAccountConfirmationDisplayed(), "Delete Account confirmation was not displayed");
    }

    @When("the user clicks the Logout option")
    public void clickLogoutOption() {
        getProfilePage().clickLogoutOption();
    }

    @Then("the Logout confirmation popup should be displayed")
    public void verifyLogoutConfirmationPopup() {
        assertTrue(getProfilePage().isLogoutConfirmationDisplayed(), "Logout confirmation popup was not displayed");
    }

    // Bottom navigation steps
    @Then("the Home navigation option should be displayed")
    public void verifyHomeNav() {
        assertTrue(getProfilePage().isHomeNavDisplayed(), "Home navigation option was not displayed");
    }

    @Then("the Schemes navigation option should be displayed")
    public void verifySchemesNav() {
        assertTrue(getProfilePage().isSchemesNavDisplayed(), "Schemes navigation option was not displayed");
    }

    @Then("the Rewards navigation option should be displayed")
    public void verifyRewardsNav() {
        assertTrue(getProfilePage().isRewardsNavDisplayed(), "Rewards navigation option was not displayed");
    }

    @Then("the Profile navigation option should be displayed")
    public void verifyProfileNav() {
        assertTrue(getProfilePage().isProfileNavDisplayed(), "Profile navigation option was not displayed");
    }
}
