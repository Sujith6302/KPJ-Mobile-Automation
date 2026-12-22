package com.kpj.automation.stepdefinitions;

import com.kpj.automation.driver.DriverFactory;
import com.kpj.automation.pages.SchemePage;
import com.kpj.automation.utils.ConfigReader;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SchemeStepDefinitions {

    // Lazily create SchemePage so DriverFactory.getDriver() is always the active scenario driver
    private SchemePage getSchemePage() {
        return new SchemePage(DriverFactory.getDriver());
    }

    @When("the user opens the Schemes tab")
    public void openSchemesTab() {
        getSchemePage().openSchemesTab();
    }

    @Then("the Schemes screen should be displayed")
    public void verifySchemesScreen() {
        assertTrue(
                getSchemePage().isSchemesScreenDisplayed(),
                "Schemes screen was not displayed"
        );
    }

    @Then("the available scheme cards should be displayed")
    public void verifySchemeCardsDisplayed() {
        assertTrue(
                getSchemePage().areSchemeCardsDisplayed(),
                "Scheme cards were not displayed on the Schemes screen"
        );
    }

    @Then("the available scheme options should be displayed")
    public void verifyAvailableSchemeOptionsDisplayed() {
        assertTrue(
                getSchemePage().areSchemeCardsDisplayed(),
                "Expected scheme options to be displayed"
        );
    }

    @When("the user selects Gold Fixed Monthly scheme")
    public void selectGoldFixedMonthly() {
        getSchemePage().selectSchemeByIndex(2);
    }

    @When("the user selects Silver Fixed Monthly scheme")
    public void selectSilverFixedMonthly() {
        getSchemePage().selectSchemeByIndex(5);
    }

    @When("the user selects Gold Flexible Monthly scheme")
    public void selectGoldFlexibleMonthly() {
        getSchemePage().selectSchemeByIndex(1);
    }

    @When("the user selects Silver Flexible Monthly scheme")
    public void selectSilverFlexibleMonthly() {
        getSchemePage().selectSchemeByIndex(4);
    }

    @When("the user selects Gold One-Time Payment scheme")
    public void selectGoldOneTimePayment() {
        getSchemePage().selectSchemeByIndex(3);
    }

    @When("the user selects Silver One-Time Payment scheme")
    public void selectSilverOneTimePayment() {
        getSchemePage().selectSchemeByIndex(6);
    }

    @Then("the fixed monthly scheme details should be displayed")
    public void verifyFixedMonthlySchemeDetails() {
        assertTrue(
                getSchemePage().isSchemeDetailsDisplayed(),
                "Fixed monthly scheme details were not displayed"
        );
    }

    @Then("the flexible scheme details should be displayed")
    public void verifyFlexibleSchemeDetails() {
        assertTrue(
                getSchemePage().isSchemeDetailsDisplayed(),
                "Flexible scheme details were not displayed"
        );
    }

    @Then("the one-time scheme details should be displayed")
    public void verifyOneTimeSchemeDetails() {
        assertTrue(
                getSchemePage().isOneTimeSchemeDetailsDisplayed(),
                "One-time scheme details were not displayed"
        );
    }

    @Then("the scheme duration should be {int} months")
    public void verifySchemeDuration(int months) {
        assertTrue(
                getSchemePage().isSchemeDetailTextDisplayed(String.valueOf(months)),
                "Expected scheme duration " + months + " months was not displayed"
        );
    }

    @Then("the minimum payment amount should be {int}")
    public void verifyMinimumPaymentAmount(int minAmount) {
        assertTrue(
                getSchemePage().isSchemeDetailTextDisplayed(String.valueOf(minAmount)),
                "Expected minimum payment amount " + minAmount + " was not displayed"
        );
    }

    @Then("the maximum payment amount should be {int}")
    public void verifyMaximumPaymentAmount(int maxAmount) {
        String formatted = String.format("%,d", maxAmount);
        boolean found = getSchemePage().isSchemeDetailTextDisplayed(formatted)
                || getSchemePage().isSchemeDetailTextDisplayed(String.valueOf(maxAmount));
        assertTrue(
                found,
                "Expected maximum payment amount " + maxAmount + " was not displayed"
        );
    }

    @Then("only one payment should be required")
    public void verifyOneTimePaymentRequired() {
        assertTrue(
                getSchemePage().isPayAmountOnceDisplayed(),
                "Pay Amount Once requirement was not displayed"
        );
    }

    @When("the user selects scheme card {int}")
    public void selectSchemeCard(int cardIndex) {
        getSchemePage().selectSchemeByIndex(cardIndex);
    }

    @Then("the selected scheme details should be displayed")
    public void verifySchemeDetails() {
        assertTrue(
                getSchemePage().isSchemeDetailsDisplayed(),
                "Steps to join & redeem screen was not displayed"
        );
    }

    @When("the user clicks the Join Scheme button")
    public void clickJoinScheme() {
        getSchemePage().clickJoinScheme();
    }

    @Then("the Select Applicant screen should be displayed")
    public void verifySelectApplicantScreen() {
        assertTrue(
                getSchemePage().isSelectApplicantScreenDisplayed(),
                "Select Applicant screen was not displayed"
        );
    }

    @When("the user selects the first applicant")
    public void selectFirstApplicant() {
        getSchemePage().selectFirstApplicant();
    }

    @When("the user opens the My Schemes tab")
    public void openMySchemesTab() {
        getSchemePage().openMySchemesTab();
    }

    @Then("the My Schemes screen should be displayed")
    public void verifyMySchemesScreen() {
        assertTrue(
                getSchemePage().isMySchemesScreenDisplayed(),
                "My Schemes screen was not displayed"
        );
    }

    @Then("the Application Form screen should be displayed")
    public void verifyApplicationFormScreen() {
        assertTrue(
                getSchemePage().isApplicationFormDisplayed(),
                "Application Form screen was not displayed"
        );
    }

    @When("the user clicks Next on the scheme form")
    public void clickNextOnSchemeForm() {
        getSchemePage().clickNext();
    }

    @Then("the Applicant Photo screen should be displayed")
    public void verifyApplicantPhotoScreen() {
        assertTrue(
                getSchemePage().isApplicantPhotoScreenDisplayed(),
                "Applicant Photo screen was not displayed"
        );
    }

    @Then("the Enter Amount screen should be displayed")
    public void verifyEnterAmountScreen() {
        assertTrue(
                getSchemePage().isEnterAmountScreenDisplayed(),
                "Enter Amount screen was not displayed"
        );
    }

    @When("the user enters the scheme amount {string}")
    public void enterSchemeAmount(String amount) {
        getSchemePage().enterAmount(amount);
    }

    @When("the user accepts the terms and conditions")
    public void acceptTermsAndConditions() {
        getSchemePage().acceptTermsAndConditions();
    }

    @When("the user swipes to pay")
    public void swipeToPay() {
        getSchemePage().swipeToPay();
    }

    // --- Scheme Joining & Applicant Flow ---

    @When("the user selects a scheme")
    public void selectDefaultScheme() {
        // Select the first scheme card (Gold Flexible Monthly)
        getSchemePage().selectSchemeByIndex(1);
    }

    @Then("the Steps to Join and Redeem screen should be displayed")
    public void verifyStepsToJoinAndRedeemScreen() {
        assertTrue(
                getSchemePage().isSchemeDetailsDisplayed(),
                "Steps to Join and Redeem screen was not displayed"
        );
    }

    @Then("Customer Informations should be displayed")
    public void verifyCustomerInformations() {
        assertTrue(
                getSchemePage().isCustomerInfoDisplayed(),
                "Customer Informations was not displayed"
        );
    }

    @Then("Document Verification should be displayed")
    public void verifyDocumentVerification() {
        assertTrue(
                getSchemePage().isDocumentVerificationDisplayed(),
                "Document Verification was not displayed"
        );
    }

    @Then("Fix Amount and Join Scheme should be displayed")
    public void verifyFixAmountAndJoinScheme() {
        assertTrue(
                getSchemePage().isFixAmountAndJoinDisplayed(),
                "Fix amount & Join Scheme was not displayed"
        );
    }

    @Then("the available applicants should be displayed")
    public void verifyAvailableApplicantsDisplayed() {
        assertTrue(
                getSchemePage().areApplicantsDisplayed(),
                "Available applicants were not displayed"
        );
    }

    @When("the user selects an applicant")
    public void selectAnApplicant() {
        getSchemePage().selectFirstApplicant();
    }

    @Then("the applicant information should be displayed")
    public void verifyApplicantInfoDisplayed() {
        assertTrue(
                getSchemePage().isApplicantInfoDisplayed(),
                "Applicant information was not displayed"
        );
    }

    @Then("the nominee details should be displayed")
    public void verifyNomineeDetailsDisplayed() {
        assertTrue(
                getSchemePage().isNomineeDetailsDisplayed(),
                "Nominee details were not displayed"
        );
    }

    @When("the user completes the application form")
    public void completeApplicationForm() {
        if (!getSchemePage().isApplicationFormCurrentlyOpen()) {
            selectDefaultScheme();
            clickJoinScheme();
            selectAnApplicant();
        }
        verifyApplicationFormScreen();
    }

    @When("the user clicks Next")
    public void clickNext() {
        getSchemePage().clickNext();
    }

    @Then("the live photo verification instructions should be displayed")
    public void verifyLivePhotoInstructionsDisplayed() {
        assertTrue(
                getSchemePage().isLivePhotoInstructionsDisplayed(),
                "Live photo verification instructions were not displayed"
        );
    }

    // --- My Schemes ---

    @Then("the joined schemes should be displayed")
    public void verifyJoinedSchemesDisplayed() {
        assertTrue(
                getSchemePage().areJoinedSchemesDisplayed(),
                "Joined schemes were not displayed under My Schemes"
        );
    }

    @When("the user selects an already joined scheme")
    public void selectAlreadyJoinedScheme() {
        getSchemePage().selectFirstJoinedScheme();
    }

    @Then("the joined scheme details should be displayed")
    public void verifyJoinedSchemeDetailsDisplayed() {
        assertTrue(
                getSchemePage().isJoinedSchemeDetailsDisplayed(),
                "Joined scheme details were not displayed"
        );
    }

    // --- Add New Applicant Flow ---

    @When("the user proceeds to Select Applicant")
    public void proceedToSelectApplicant() {
        verifySelectApplicantScreen();
    }

    @When("the user clicks Add New Applicant")
    public void clickAddNewApplicant() {
        getSchemePage().clickAddNewApplicant();
    }

    @When("the user enters the new applicant details")
    public void enterNewApplicantDetails() {
        getSchemePage().enterNewApplicantDetails(
                ConfigReader.getTestData("applicant.name")
        );
    }

    @When("the user enters the contact information")
    public void enterContactInformation() {
        getSchemePage().enterContactInformation(
                ConfigReader.getTestData("applicant.mobile")
        );
    }

    @When("the user enters the address details")
    public void enterAddressDetails() {
        getSchemePage().enterAddressDetails(
                ConfigReader.getTestData("applicant.address")
        );
    }

    @When("the user enters the KYC information")
    public void enterKycInformation() {
        getSchemePage().enterKycInformation(
                ConfigReader.getTestData("applicant.aadhaar")
        );
    }

    @When("the user enters the nominee details")
    public void enterNomineeDetails() {
        getSchemePage().enterNomineeDetails(
                ConfigReader.getTestData("applicant.nominee")
        );
    }

    @When("the user clicks Next on the application form")
    public void clickNextOnApplicationForm() {
        getSchemePage().clickNext();
    }

    // --- Flexible Payment Flow ---

    @When("the user selects a Gold Flexible Monthly scheme")
    public void selectAGoldFlexibleMonthlyScheme() {
        selectGoldFlexibleMonthly();
    }

    @When("the user completes the authorized live photo verification")
    public void completeAuthorizedLivePhotoVerification() {
        assertTrue(
                getSchemePage().captureLivePhotoWhenFaceOk(),
                "Live photo verification (Face OK) was not completed"
        );
    }

    @When("the user clicks Next on the applicant photo screen")
    public void clickNextOnApplicantPhotoScreen() {
        getSchemePage().clickNextOnApplicantPhoto();
    }

    @When("the user enters a valid scheme amount")
    public void enterValidSchemeAmount() {
        getSchemePage().enterAmount(
                ConfigReader.getTestData("flexible.amount")
        );
    }

    @When("the user configures the optional target")
    public void configureOptionalTarget() {
        getSchemePage().clickSetTarget();
        assertTrue(
                getSchemePage().isTargetWeightPopupDisplayed(),
                "Set Target popup was not displayed"
        );
        getSchemePage().enterTargetWeight(
                ConfigReader.getTestData("flexible.target.grams")
        );
        getSchemePage().clickSetTargetConfirm();
    }

    @When("the user accepts the Terms and Conditions")
    public void acceptTermsAndConditionsStep() {
        getSchemePage().acceptTermsAndConditions();
    }

    @Then("the Swipe To Pay option should be displayed")
    public void verifySwipeToPayDisplayed() {
        assertTrue(
                getSchemePage().isSwipeToPayDisplayed(),
                "Swipe To Pay option was not displayed"
        );
    }

    // --- One-Time Payment Flow ---

    @When("the user selects a Gold One-Time Payment scheme")
    public void selectAGoldOneTimePaymentScheme() {
        selectGoldOneTimePayment();
    }

    @When("the user proceeds from the one-time scheme intro screen")
    public void proceedFromOneTimeIntro() {
        getSchemePage().proceedFromOneTimeIntro();
    }

    @Then("the Set Amount screen should be displayed")
    public void verifySetAmountScreen() {
        assertTrue(
                getSchemePage().isSetAmountScreenDisplayed(),
                "Set Amount screen was not displayed"
        );
    }

    @When("the user enters a valid one-time scheme amount")
    public void enterValidOneTimeSchemeAmount() {
        getSchemePage().enterAmount(
                ConfigReader.getTestData("onetime.amount")
        );
    }

    // --- Fixed Monthly Payment Flow ---

    @When("the user selects a Gold Fixed Monthly scheme")
    public void selectAGoldFixedMonthlyScheme() {
        selectGoldFixedMonthly();
    }

    @Then("the payment amount screen should be displayed")
    public void verifyPaymentAmountScreen() {
        assertTrue(
                getSchemePage().isPaymentAmountScreenDisplayed(),
                "Payment amount screen was not displayed"
        );
    }

    @When("the user enters a valid fixed monthly scheme amount")
    public void enterValidFixedMonthlyAmount() {
        getSchemePage().enterAmount(
                ConfigReader.getTestData("fixed.amount")
        );
    }

    // --- Silver Scheme Selection Wrappers ---

    @When("the user selects a Silver Flexible Monthly scheme")
    public void selectASilverFlexibleMonthlyScheme() {
        selectSilverFlexibleMonthly();
    }

    @When("the user selects a Silver One-Time Payment scheme")
    public void selectASilverOneTimePaymentScheme() {
        selectSilverOneTimePayment();
    }

    @When("the user selects a Silver Fixed Monthly scheme")
    public void selectASilverFixedMonthlyScheme() {
        selectSilverFixedMonthly();
    }

    // --- Razorpay Payment Flow (Sandbox / Test Environment) ---

    @When("the user completes the Gold Flexible Monthly scheme joining flow")
    public void completeGoldFlexibleMonthlyJoiningFlow() {
        selectAGoldFlexibleMonthlyScheme();
        clickJoinScheme();
        selectAnApplicant();
        completeApplicationForm();
        clickNextOnApplicationForm();
        verifyApplicantPhotoScreen();
        completeAuthorizedLivePhotoVerification();
        clickNextOnApplicantPhotoScreen();
        verifyEnterAmountScreen();
        enterValidSchemeAmount();
    }

    @When("the user clicks Swipe To Pay")
    public void clickSwipeToPay() {
        getSchemePage().swipeToPay();
    }

    @Then("the Razorpay checkout screen should be displayed")
    public void verifyRazorpayCheckoutScreen() {
        throw new PendingException("Inspect Razorpay checkout UI before adding locator");
    }

    @When("the user completes payment using successful test credentials")
    public void completePaymentWithSuccessCredentials() {
        throw new PendingException("Inspect Razorpay checkout UI before automating sandbox success flow");
    }

    @Then("the payment success screen should be displayed")
    public void verifyPaymentSuccessScreen() {
        throw new PendingException("Inspect post-payment success screen before adding locator");
    }

    @Then("the scheme joining should be confirmed")
    public void verifySchemeJoiningConfirmed() {
        throw new PendingException("Inspect scheme joining confirmation screen before adding locator");
    }

    @When("the user completes payment using failure test credentials")
    public void completePaymentWithFailureCredentials() {
        throw new PendingException("Inspect Razorpay checkout UI before automating sandbox failure flow");
    }

    @Then("the payment failure message should be displayed")
    public void verifyPaymentFailureMessage() {
        throw new PendingException("Inspect post-payment failure screen before adding locator");
    }

    @Then("the user should be able to retry the payment")
    public void verifyPaymentRetryOption() {
        throw new PendingException("Inspect retry payment control before adding locator");
    }
}
