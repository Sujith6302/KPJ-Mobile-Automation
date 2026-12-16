@All
Feature: KPJ Mobile Application Authentication

  Background:
    Given the KPJ mobile application is launched

  @ValidLogin
  Scenario: Verify successful login using OTP and MPIN

    When the user enters the registered mobile number
    And the user clicks the Get OTP button
    Then the OTP verification screen should be displayed

    When the user enters the valid OTP
    And the user clicks the OTP Submit button
    Then the MPIN screen should be displayed

    When the user enters the MPIN
    And the user confirms the MPIN
    Then the KPJ home screen should be displayed

  @InvalidLogin
  Scenario: Login with invalid mobile number

    When the user enters an invalid mobile number
    And the user clicks the Get OTP button
    Then the invalid mobile number error message should be displayed

  @InvalidOtp
  Scenario: Login with valid mobile number and invalid OTP

    When the user enters the registered mobile number
    And the user clicks the Get OTP button
    Then the OTP verification screen should be displayed

    When the user enters an invalid OTP
    And the user clicks the OTP Submit button
    Then the invalid OTP error message should be displayed

  @InvalidMpin
  Scenario: Login with valid mobile number, valid OTP, and invalid MPIN

    When the user enters the registered mobile number
    And the user clicks the Get OTP button
    Then the OTP verification screen should be displayed

    When the user enters the valid OTP
    And the user clicks the OTP Submit button
    Then the MPIN screen should be displayed

    When the user enters an invalid MPIN
    And the user confirms the MPIN
    Then the invalid MPIN error message should be displayed

  @ResendOtpLogin
  Scenario: Login by resending OTP with valid mobile number, OTP, and MPIN

    When the user enters the registered mobile number
    And the user clicks the Get OTP button
    Then the OTP verification screen should be displayed

    When the user clicks the Resend OTP button
    And the user enters the valid OTP
    And the user clicks the OTP Submit button
    Then the MPIN screen should be displayed

    When the user enters the MPIN
    And the user confirms the MPIN
    Then the KPJ home screen should be displayed

  @ForgotMpin
  Scenario: Reset M-PIN using Forgot M-PIN flow

    When the user enters the registered mobile number
    And the user clicks the Get OTP button
    Then the OTP verification screen should be displayed

    When the user enters the valid OTP
    And the user clicks the OTP Submit button
    Then the MPIN screen should be displayed

    When the user clicks the Forgot M-PIN link
    Then the Forgot M-PIN screen should be displayed

    When the user enters the new M-PIN
    And the user confirms the new M-PIN
    And the user clicks the Next button
    Then the OTP verification screen should be displayed

    When the user enters the valid OTP
    And the user clicks the OTP Submit button
    Then the MPIN screen should be displayed
