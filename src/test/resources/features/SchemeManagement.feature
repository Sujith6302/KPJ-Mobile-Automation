@All
Feature: KPJ Mobile Application - Scheme Management

  Background:
    Given the KPJ mobile application is launched
    And the user is logged into the KPJ application
    And the user opens the Schemes tab

  @ViewSchemes
  Scenario: Verify available schemes are displayed
    Then the Schemes screen should be displayed
    And the available scheme options should be displayed

  @FixedGold
  Scenario: Verify Gold Fixed Monthly Scheme
    When the user selects Gold Fixed Monthly scheme
    Then the fixed monthly scheme details should be displayed
    And the scheme duration should be 11 months

  @FixedSilver
  Scenario: Verify Silver Fixed Monthly Scheme
    When the user selects Silver Fixed Monthly scheme
    Then the fixed monthly scheme details should be displayed
    And the scheme duration should be 11 months

  @FlexibleGold
  Scenario: Verify Gold Flexible Monthly Scheme
    When the user selects Gold Flexible Monthly scheme
    Then the flexible scheme details should be displayed
    And the scheme duration should be 11 months

  @FlexibleSilver
  Scenario: Verify Silver Flexible Monthly Scheme
    When the user selects Silver Flexible Monthly scheme
    Then the flexible scheme details should be displayed
    And the scheme duration should be 11 months

  @OneTimeGold
  Scenario: Verify Gold One-Time Payment Scheme
    When the user selects Gold One-Time Payment scheme
    Then the one-time scheme details should be displayed
    And only one payment should be required

  @OneTimeSilver
  Scenario: Verify Silver One-Time Payment Scheme
    When the user selects Silver One-Time Payment scheme
    Then the one-time scheme details should be displayed
    And only one payment should be required
