@All
Feature: KPJ Mobile Application - Rewards

  Background:
    Given the KPJ mobile application is launched
    And the user is logged into the KPJ application

  @RewardTransactions
  Scenario: Verify Reward Transactions screen
    When the user opens the Reward Transactions screen
    Then the Reward Transactions screen should be displayed

  @EmptyRewardTransactions
  Scenario: Verify empty reward transactions
    When the user opens the Reward Transactions screen
    Then the No transactions found message should be displayed

  @RedeemPoints
  Scenario: Verify Redeem Points option
    When the user opens the Rewards tab
    Then the Redeem Points button should be displayed

  @RewardTransactionsBack
  Scenario: Verify back navigation from Reward Transactions
    When the user opens the Reward Transactions screen
    And the user navigates back
    Then the Rewards screen should be displayed
