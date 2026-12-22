
@All
Feature: KPJ Mobile Application - Scheme Management

  Background:
    Given the KPJ mobile application is launched
    And the user is logged into the KPJ application
    And the user opens the Schemes tab

  # Available Schemes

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

  # Scheme Joining

  @JoinScheme
  Scenario: Verify scheme joining process
    When the user selects a scheme
    Then the Steps to Join and Redeem screen should be displayed
    And Customer Informations should be displayed
    And Document Verification should be displayed
    And Fix Amount and Join Scheme should be displayed
    When the user clicks the Join Scheme button
    Then the Select Applicant screen should be displayed

  @SelectApplicant
  Scenario: Verify applicant selection
    When the user selects a scheme
    And the user clicks the Join Scheme button
    Then the Select Applicant screen should be displayed
    And the available applicants should be displayed

  @ApplicationForm
  Scenario: Verify application form
    When the user selects a scheme
    And the user clicks the Join Scheme button
    And the user selects an applicant
    Then the Application Form screen should be displayed
    And the applicant information should be displayed
    And the nominee details should be displayed

  @ApplicantPhoto
  Scenario: Verify applicant photo verification
    When the user completes the application form
    And the user clicks Next
    Then the Applicant Photo screen should be displayed
    And the live photo verification instructions should be displayed

  @AddNewApplicant
  Scenario: Verify scheme joining with a new applicant
    When the user selects a scheme
    And the user clicks the Join Scheme button
    And the user proceeds to Select Applicant
    And the user clicks Add New Applicant
    Then the Application Form screen should be displayed
    When the user enters the new applicant details
    And the user enters the contact information
    And the user enters the address details
    And the user enters the KYC information
    And the user enters the nominee details
    And the user clicks Next on the application form
    Then the Applicant Photo screen should be displayed

  @FlexiblePayment
  Scenario: Verify flexible monthly scheme payment process
    When the user selects a Gold Flexible Monthly scheme
    And the user clicks the Join Scheme button
    And the user selects an applicant
    And the user completes the application form
    And the user clicks Next on the application form
    Then the Applicant Photo screen should be displayed
    When the user completes the authorized live photo verification
    And the user clicks Next on the applicant photo screen
    Then the Enter Amount screen should be displayed
    When the user enters a valid scheme amount
    And the user accepts the Terms and Conditions
    Then the Swipe To Pay option should be displayed

  @OneTimePayment
  Scenario: Verify one-time payment scheme process
    When the user selects a Gold One-Time Payment scheme
    And the user proceeds from the one-time scheme intro screen
    And the user selects an applicant
    And the user completes the application form
    And the user clicks Next on the application form
    Then the Applicant Photo screen should be displayed
    When the user completes the authorized live photo verification
    And the user clicks Next on the applicant photo screen
    Then the payment amount screen should be displayed
    When the user enters a valid one-time scheme amount
    Then the Swipe To Pay option should be displayed

  @FixedPayment
  Scenario: Verify fixed monthly scheme payment process
    When the user selects a Gold Fixed Monthly scheme
    And the user clicks the Join Scheme button
    And the user selects an applicant
    And the user completes the application form
    And the user clicks Next on the application form
    Then the Applicant Photo screen should be displayed
    When the user completes the authorized live photo verification
    And the user clicks Next on the applicant photo screen
    Then the payment amount screen should be displayed
    When the user enters a valid fixed monthly scheme amount
    And the user accepts the Terms and Conditions
    Then the Swipe To Pay option should be displayed

  @SilverFlexiblePayment
  Scenario: Verify silver flexible monthly scheme payment process
    When the user selects a Silver Flexible Monthly scheme
    And the user clicks the Join Scheme button
    And the user selects an applicant
    And the user completes the application form
    And the user clicks Next on the application form
    Then the Applicant Photo screen should be displayed
    When the user completes the authorized live photo verification
    And the user clicks Next on the applicant photo screen
    Then the Enter Amount screen should be displayed
    When the user enters a valid scheme amount
    And the user accepts the Terms and Conditions
    Then the Swipe To Pay option should be displayed

  @SilverOneTimePayment
  Scenario: Verify silver one-time payment scheme process
    When the user selects a Silver One-Time Payment scheme
    And the user proceeds from the one-time scheme intro screen
    And the user selects an applicant
    And the user completes the application form
    And the user clicks Next on the application form
    Then the Applicant Photo screen should be displayed
    When the user completes the authorized live photo verification
    And the user clicks Next on the applicant photo screen
    Then the payment amount screen should be displayed
    When the user enters a valid one-time scheme amount
    Then the Swipe To Pay option should be displayed

  @SilverFixedPayment
  Scenario: Verify silver fixed monthly scheme payment process
    When the user selects a Silver Fixed Monthly scheme
    And the user clicks the Join Scheme button
    And the user selects an applicant
    And the user completes the application form
    And the user clicks Next on the application form
    Then the Applicant Photo screen should be displayed
    When the user completes the authorized live photo verification
    And the user clicks Next on the applicant photo screen
    Then the payment amount screen should be displayed
    When the user enters a valid fixed monthly scheme amount
    And the user accepts the Terms and Conditions
    Then the Swipe To Pay option should be displayed

  # My Schemes

  @MySchemes
  Scenario: Verify My Schemes screen
    When the user opens the My Schemes tab
    Then the My Schemes screen should be displayed

  @ViewJoinedSchemes
  Scenario: Verify joined schemes are displayed
    When the user opens the My Schemes tab
    Then the joined schemes should be displayed

  @ViewSchemeDetails
  Scenario: Verify joined scheme details
    When the user opens the My Schemes tab
    And the user selects an already joined scheme
    Then the joined scheme details should be displayed

  # Razorpay Payment (Test / Sandbox Environment Only)

  @PaymentSuccess
  Scenario: Verify successful Razorpay payment
    When the user completes the Gold Flexible Monthly scheme joining flow
    And the user accepts the Terms and Conditions
    And the user clicks Swipe To Pay
    Then the Razorpay checkout screen should be displayed
    When the user completes payment using successful test credentials
    Then the payment success screen should be displayed
    And the scheme joining should be confirmed

  @PaymentFailure
  Scenario: Verify failed Razorpay payment
    When the user completes the Gold Flexible Monthly scheme joining flow
    And the user accepts the Terms and Conditions
    And the user clicks Swipe To Pay
    Then the Razorpay checkout screen should be displayed
    When the user completes payment using failure test credentials
    Then the payment failure message should be displayed
    And the user should be able to retry the payment
