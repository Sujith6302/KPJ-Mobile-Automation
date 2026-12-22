@All @Profile
Feature: KPJ Mobile Application - Profile

  Background:
    Given the KPJ mobile application is launched
    And the user is logged into the KPJ application
    And the user opens the Profile tab

  @ProfileScreen
  Scenario: Verify Profile screen is displayed
    Then the Profile screen should be displayed
    And the user profile information should be displayed
    And the profile edit option should be displayed

  @ProfileSettings
  Scenario: Verify all settings options are displayed
    Then the Change M-Pin option should be displayed
    And the Notification option should be displayed
    And the Support option should be displayed
    And the Store Location option should be displayed
    And the Refer and Earn option should be displayed
    And the Privacy Policy option should be displayed
    And the Terms and Conditions option should be displayed
    And the Delete Account option should be displayed
    And the Logout option should be displayed

  @ChangeMPIN
  Scenario: Verify Change M-Pin navigation
    When the user clicks the Change M-Pin option
    Then the Change M-Pin screen should be displayed

  @Notification
  Scenario: Verify Notification navigation
    When the user clicks the Notification option
    Then the Notification screen should be displayed

  @Support
  Scenario: Verify Support navigation
    When the user clicks the Support option
    Then the Support screen should be displayed

  @StoreLocation
  Scenario: Verify Store Location navigation
    When the user clicks the Store Location option
    Then the Store Location screen should be displayed

  @ReferAndEarn
  Scenario: Verify Refer and Earn navigation
    When the user clicks the Refer and Earn option
    Then the Refer and Earn screen should be displayed

  @PrivacyPolicy
  Scenario: Verify Privacy Policy navigation
    When the user clicks the Privacy Policy option
    Then the Privacy Policy screen should be displayed

  @TermsAndConditions
  Scenario: Verify Terms and Conditions navigation
    When the user clicks the Terms and Conditions option
    Then the Terms and Conditions screen should be displayed

  @DeleteAccount
  Scenario: Verify Delete Account option
    When the user clicks the Delete Account option
    Then the Delete Account confirmation screen should be displayed

  @Logout
  Scenario: Verify Logout confirmation
    When the user clicks the Logout option
    Then the Logout confirmation popup should be displayed

  @ProfileNavigation
  Scenario: Verify bottom navigation on Profile screen
    Then the Home navigation option should be displayed
    And the Schemes navigation option should be displayed
    And the Rewards navigation option should be displayed
    And the Profile navigation option should be displayed
