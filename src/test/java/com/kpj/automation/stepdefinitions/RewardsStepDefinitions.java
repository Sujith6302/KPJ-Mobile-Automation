package com.kpj.automation.stepdefinitions;

import com.kpj.automation.driver.DriverFactory;
import com.kpj.automation.pages.RewardsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class RewardsStepDefinitions {

    private RewardsPage getRewardsPage() {
        return new RewardsPage(DriverFactory.getDriver());
    }

    @When("the user opens the Rewards tab")
    public void openRewardsTab() {
        getRewardsPage().openRewardsTab();
    }

    @Then("the Rewards screen should be displayed")
    public void verifyRewardsScreenDisplayed() {
        assertTrue(
                getRewardsPage().isRewardsScreenDisplayed(),
                "Rewards screen was not displayed"
        );
    }

    @When("the user opens the Reward Transactions screen")
    public void openRewardTransactionsScreen() {
        getRewardsPage().openRewardTransactionsScreen();
    }

    @Then("the Reward Transactions screen should be displayed")
    public void verifyRewardTransactionsScreenDisplayed() {
        assertTrue(
                getRewardsPage().isRewardTransactionsScreenDisplayed(),
                "Reward Transactions screen was not displayed"
        );
    }

    @Then("the No transactions found message should be displayed")
    public void verifyNoTransactionsFoundMessageDisplayed() {
        assertTrue(
                getRewardsPage().isNoTransactionsMessageDisplayed(),
                "No transactions found message was not displayed"
        );
    }

    @Then("the Redeem Points button should be displayed")
    public void verifyRedeemPointsButtonDisplayed() {
        assertTrue(
                getRewardsPage().isRedeemPointsButtonDisplayed(),
                "Redeem Points button was not displayed"
        );
    }

    @When("the user navigates back")
    public void navigateBack() {
        getRewardsPage().navigateBack();
    }
}
