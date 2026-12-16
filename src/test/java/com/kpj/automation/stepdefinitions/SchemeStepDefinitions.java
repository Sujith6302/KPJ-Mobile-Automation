package com.kpj.automation.stepdefinitions;

import com.kpj.automation.driver.DriverFactory;
import com.kpj.automation.pages.SchemePage;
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
}
