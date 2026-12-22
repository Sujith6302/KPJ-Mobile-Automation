package com.kpj.automation.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class RewardsPage extends BasePage {

    // Rewards screen locators
    private final By rewardsTab =
            AppiumBy.accessibilityId("Rewards");

    private final By rewardPointsHeading =
            AppiumBy.accessibilityId("Reward Points");

    private final By topActionButton =
            AppiumBy.className("android.widget.Button");

    private final By redeemPointsButton =
            AppiumBy.xpath("//*[contains(@content-desc,'Redeem Points') or contains(@content-desc,'Steps To Redeem')]");

    // Reward Transactions screen locators
    private final By rewardTransactionsHeading =
            AppiumBy.accessibilityId("Reward Transactions");

    private final By noTransactionsMessage =
            AppiumBy.xpath("//android.view.View[contains(@content-desc,'No transactions')]");

    public RewardsPage(AppiumDriver driver) {
        super(driver);
    }

    public void openRewardsTab() {
        click(rewardsTab);
    }

    public boolean isRewardsScreenDisplayed() {
        return isDisplayed(rewardPointsHeading);
    }

    /**
     * Opens the Rewards tab and taps the Reward Transactions icon in the top bar.
     */
    public void openRewardTransactionsScreen() {
        if (driver.findElements(rewardPointsHeading).isEmpty()) {
            openRewardsTab();
            waitUtils.waitForVisibility(rewardPointsHeading);
        }
        // The first ImageView on the Rewards screen is the top-right Transactions icon
        waitUtils.waitForAllVisible(AppiumBy.className("android.widget.ImageView")).get(0).click();
    }

    public boolean isRewardTransactionsScreenDisplayed() {
        return isDisplayed(rewardTransactionsHeading);
    }

    public boolean isNoTransactionsMessageDisplayed() {
        return isDisplayed(noTransactionsMessage);
    }

    public boolean isRedeemPointsButtonDisplayed() {
        if (driver.findElements(redeemPointsButton).isEmpty()) {
            scrollDown();
        }
        return isDisplayed(redeemPointsButton);
    }

    public void navigateBack() {
        click(topActionButton);
    }
}
