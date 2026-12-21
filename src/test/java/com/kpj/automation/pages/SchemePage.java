package com.kpj.automation.pages;

import com.kpj.automation.utils.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class SchemePage extends BasePage {

    // Bottom navigation & Schemes screen
    private final By schemesTab =
            AppiumBy.accessibilityId("Schemes");

    private final By mySchemesTab =
            AppiumBy.accessibilityId("My Schemes");

    private final By schemesHeading =
            AppiumBy.accessibilityId("Schemes");

    // Scheme cards on the Schemes screen have no content-desc, so locate clickable ImageViews inside ScrollView
    private final By schemeCards =
            AppiumBy.xpath("//android.widget.ScrollView//android.widget.ImageView[@clickable='true']");

    // Scheme details ("Steps to join & redeem" / "Steps to Join") screen
    private final By stepsHeading =
            AppiumBy.xpath("//android.view.View[@content-desc='Steps to join & redeem' or @content-desc='Steps to Join']");

    // One-Time Payment scheme intro screen
    private final By oneTimeSchemeHeading =
            AppiumBy.accessibilityId("Fixed One - Time Payment");

    private final By payAmountOnceText =
            AppiumBy.accessibilityId("Pay Amount Once");

    private final By joinSchemeButton =
            AppiumBy.accessibilityId("Join Scheme");

    // Scheme joining instructions ("Steps to join & redeem") locators
    private final By customerInfoText =
            AppiumBy.accessibilityId("Customer Informations");

    private final By documentVerificationText =
            AppiumBy.accessibilityId("Document Verification");

    private final By fixAmountAndJoinText =
            AppiumBy.accessibilityId("Fix amount & Join Scheme");

    // Select Applicant screen
    private final By selectApplicantHeading =
            AppiumBy.accessibilityId("Select Applicant");

    private final By applicantCards =
            AppiumBy.xpath("//android.widget.ImageView[contains(@content-desc,'Select Applicant')]");

    private final By firstApplicantCard =
            AppiumBy.xpath("(//android.widget.ImageView[contains(@content-desc,'Select Applicant')])[1]");

    private final By addNewApplicantButton =
            AppiumBy.accessibilityId("Add New Applicant");

    // Application Form screen
    private final By applicationFormHeading =
            AppiumBy.accessibilityId("Application Form");

    private final By formEditTexts =
            AppiumBy.className("android.widget.EditText");

    private final By addressSection =
            AppiumBy.accessibilityId("Address");

    private final By kycSection =
            AppiumBy.accessibilityId("KYC Verification");

    private final By applicantInfoSection =
            AppiumBy.xpath("//android.view.View[@content-desc='Basic Informations' or @content-desc='Contact Informations' or @content-desc='Address']");

    private final By nomineeDetailsHeading =
            AppiumBy.accessibilityId("Nominee Details");

    private final By nextButton =
            AppiumBy.accessibilityId("Next");

    // Applicant Photo screen
    private final By applicantPhotoHeading =
            AppiumBy.accessibilityId("Applicant Photo");

    private final By livePhotoInstructions =
            AppiumBy.xpath("//android.view.View[contains(@content-desc,'live photo')]");

    private final By faceOkIndicator =
            AppiumBy.accessibilityId("Face OK");

    // My Schemes joined scheme cards
    private final By joinedSchemeCards =
            AppiumBy.xpath("//android.widget.ImageView[contains(@content-desc,'ID:')]");

    // Enter Amount & Target Settings screen
    private final By enterAmountHeading =
            AppiumBy.accessibilityId("Enter Amount");

    private final By setAmountHeading =
            AppiumBy.accessibilityId("Set Amount");

    private final By paymentAmountScreen =
            AppiumBy.xpath("//android.view.View[@content-desc='Enter Amount' or @content-desc='Set Amount']");

    private final By amountField =
            AppiumBy.className("android.widget.EditText");

    private final By setTargetButton =
            AppiumBy.accessibilityId("Set Target");

    private final By targetWeightHeading =
            AppiumBy.accessibilityId("Enter gold weight you wish to save");

    private final By setTargetConfirmButton =
            AppiumBy.accessibilityId("Set");

    private final By termsCheckbox =
            AppiumBy.xpath("//android.view.View[@content-desc='I agree to the']/preceding-sibling::android.view.View[1]");

    private final By swipeToPaySlider =
            AppiumBy.accessibilityId("Swipe To Pay");

    public SchemePage(AppiumDriver driver) {
        super(driver);
    }

    public void openSchemesTab() {
        click(schemesTab);
    }

    public boolean isSchemesScreenDisplayed() {
        return isDisplayed(schemesHeading);
    }

    public boolean areSchemeCardsDisplayed() {
        return !waitUtils.waitForAllVisible(schemeCards).isEmpty();
    }

    public boolean areSixSchemesDisplayed() {
        List<WebElement> cards = waitUtils.waitForAllVisible(schemeCards);
        if (cards.size() < 6) {
            scrollDown();
            cards = driver.findElements(schemeCards);
        }
        return cards.size() >= 6;
    }

    /**
     * Opens a scheme card by 1-based index (scrolls down for cards 5-6 since Flutter recycles off-screen cards).
     */
    public void selectSchemeByIndex(int cardIndex) {
        List<WebElement> cards = waitUtils.waitForAllVisible(schemeCards);
        if (cardIndex <= cards.size()) {
            cards.get(cardIndex - 1).click();
            return;
        }

        scrollDown();
        cards = waitUtils.waitForAllVisible(schemeCards);
        int scrolledIndex = Math.min(cards.size() - 1, Math.max(0, cardIndex - 3));
        cards.get(scrolledIndex).click();
    }

    public boolean isSchemeDetailTextDisplayed(String expectedText) {
        By textLocator = AppiumBy.xpath(
                "//*[contains(@content-desc,'" + expectedText + "') or contains(@text,'" + expectedText + "')]"
        );
        return isDisplayed(textLocator);
    }

    public boolean isSchemeDetailsDisplayed() {
        return isDisplayed(stepsHeading);
    }

    public boolean isOneTimeSchemeDetailsDisplayed() {
        return isDisplayed(oneTimeSchemeHeading);
    }

    public boolean isPayAmountOnceDisplayed() {
        return isDisplayed(payAmountOnceText);
    }

    public void clickJoinScheme() {
        click(joinSchemeButton);
    }

    public boolean isSelectApplicantScreenDisplayed() {
        return isDisplayed(selectApplicantHeading);
    }

    public void selectFirstApplicant() {
        click(firstApplicantCard);
    }

    public void clickAddNewApplicant() {
        click(addNewApplicantButton);
    }

    /**
     * Enters the applicant name into the first EditText under Basic Informations.
     */
    public void enterNewApplicantDetails(String fullName) {
        List<WebElement> fields = waitUtils.waitForAllVisible(formEditTexts);
        typeIntoElement(fields.get(0), fullName);
    }

    /**
     * Enters contact mobile numbers into the EditText fields under Contact Informations.
     */
    public void enterContactInformation(String mobile) {
        List<WebElement> fields = waitUtils.waitForAllVisible(formEditTexts);
        for (int i = 1; i < Math.min(fields.size(), 4); i++) {
            typeIntoElement(fields.get(i), mobile);
        }
    }

    /**
     * Scrolls to Address if needed and enters address details.
     */
    public void enterAddressDetails(String address) {
        if (driver.findElements(addressSection).isEmpty()) {
            scrollDown();
        }
        List<WebElement> fields = waitUtils.waitForAllVisible(formEditTexts);
        // Address fields follow Contact Informations (indices 4 and 5 when all are visible)
        int startIndex = Math.max(0, fields.size() - 3);
        int endIndex = Math.min(fields.size(), startIndex + 2);
        for (int i = startIndex; i < endIndex; i++) {
            typeIntoElement(fields.get(i), address);
        }
    }

    /**
     * Scrolls to KYC Verification if needed and enters the Aadhaar number in the field right below it.
     */
    public void enterKycInformation(String aadhaar) {
        if (driver.findElements(kycSection).isEmpty()) {
            scrollDown();
        }
        typeIntoElement(findFirstFieldBelow(kycSection), aadhaar);
    }

    /**
     * Scrolls to Nominee Details if needed and enters the nominee name in the field right below it.
     */
    public void enterNomineeDetails(String nomineeName) {
        if (driver.findElements(nomineeDetailsHeading).isEmpty()) {
            scrollDown();
        }
        typeIntoElement(findFirstFieldBelow(nomineeDetailsHeading), nomineeName);
    }

    /**
     * Finds the first EditText positioned vertically below the given section heading.
     */
    private WebElement findFirstFieldBelow(By sectionHeading) {
        int sectionY = waitUtils.waitForVisibility(sectionHeading).getRect().getY();
        List<WebElement> fields = waitUtils.waitForAllVisible(formEditTexts);
        for (WebElement field : fields) {
            if (field.getRect().getY() > sectionY) {
                return field;
            }
        }
        throw new IllegalStateException("No EditText found below section: " + sectionHeading);
    }

    private void typeIntoElement(WebElement element, String text) {
        element.click();
        element.clear();
        element.sendKeys(text);
        hideKeyboardSafely();
    }

    public boolean isApplicationFormDisplayed() {
        return isDisplayed(applicationFormHeading);
    }

    /**
     * Checks immediately (without waiting) if the Application Form is already open.
     */
    public boolean isApplicationFormCurrentlyOpen() {
        return !driver.findElements(applicationFormHeading).isEmpty();
    }

    public void clickNext() {
        if (driver.findElements(nextButton).isEmpty()) {
            scrollDown();
        }
        click(nextButton);
    }

    public void openMySchemesTab() {
        click(mySchemesTab);
    }

    public boolean isMySchemesScreenDisplayed() {
        return isDisplayed(mySchemesTab);
    }

    /**
     * Expands "Steps to join & redeem" if collapsed, then checks Customer Informations is visible.
     */
    public boolean isCustomerInfoDisplayed() {
        if (driver.findElements(customerInfoText).isEmpty()) {
            click(stepsHeading);
        }
        return isDisplayed(customerInfoText);
    }

    public boolean isDocumentVerificationDisplayed() {
        return isDisplayed(documentVerificationText);
    }

    public boolean isFixAmountAndJoinDisplayed() {
        return isDisplayed(fixAmountAndJoinText);
    }

    public boolean areApplicantsDisplayed() {
        return !waitUtils.waitForAllVisible(applicantCards).isEmpty();
    }

    public boolean isApplicantInfoDisplayed() {
        return isDisplayed(applicantInfoSection);
    }

    public boolean isNomineeDetailsDisplayed() {
        if (driver.findElements(nomineeDetailsHeading).isEmpty()) {
            scrollDown();
        }
        return isDisplayed(nomineeDetailsHeading);
    }

    public boolean isLivePhotoInstructionsDisplayed() {
        return isDisplayed(livePhotoInstructions);
    }

    public boolean areJoinedSchemesDisplayed() {
        return !waitUtils.waitForAllVisible(joinedSchemeCards).isEmpty();
    }

    public void selectFirstJoinedScheme() {
        waitUtils.waitForAllVisible(joinedSchemeCards).get(0).click();
    }

    public boolean isJoinedSchemeDetailsDisplayed() {
        By detailsView = AppiumBy.xpath("//android.widget.ScrollView | //android.view.View[@content-desc]");
        return isDisplayed(detailsView);
    }

    public boolean isApplicantPhotoScreenDisplayed() {
        return isDisplayed(applicantPhotoHeading);
    }

    /**
     * Waits for live face detection ("Face OK") and taps the shutter button up to 3 times,
     * returning true only once Face OK disappears (indicating photo capture).
     */
    public boolean captureLivePhotoWhenFaceOk() {
        String implicitWait = ConfigReader.getProperty("implicit.wait");
        long seconds = (implicitWait != null && !implicitWait.isBlank())
                ? Long.parseLong(implicitWait.trim()) : 10L;

        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);

            long faceWaitEnd = System.currentTimeMillis() + 15000;
            while (System.currentTimeMillis() < faceWaitEnd) {
                if (!driver.findElements(faceOkIndicator).isEmpty()) {
                    break;
                }
                Thread.sleep(300);
            }

            if (driver.findElements(faceOkIndicator).isEmpty()) {
                return false;
            }

            var size = driver.manage().window().getSize();
            int shutterX = size.getWidth() / 2;
            int shutterY = (int) (size.getHeight() * 0.675);

            for (int attempt = 1; attempt <= 3; attempt++) {
                tapAt(shutterX, shutterY);

                long captureWaitEnd = System.currentTimeMillis() + 5000;
                while (System.currentTimeMillis() < captureWaitEnd) {
                    if (driver.findElements(faceOkIndicator).isEmpty()) {
                        // Allow the captured photo upload/crop spinner to finish before clicking Next
                        Thread.sleep(3000);
                        return true;
                    }
                    Thread.sleep(300);
                }
            }

            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        }
    }

    public boolean isSwipeToPayDisplayed() {
        return isDisplayed(swipeToPaySlider);
    }

    public void clickNextOnApplicantPhoto() {
        String implicitWait = ConfigReader.getProperty("implicit.wait");
        long seconds = (implicitWait != null && !implicitWait.isBlank())
                ? Long.parseLong(implicitWait.trim()) : 10L;
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            for (int attempt = 0; attempt < 6; attempt++) {
                if (!driver.findElements(paymentAmountScreen).isEmpty()) {
                    return;
                }
                if (!driver.findElements(nextButton).isEmpty()) {
                    driver.findElement(nextButton).click();
                }
                try {
                    waitUtils.waitForVisibility(paymentAmountScreen, 3);
                    return;
                } catch (Exception ignored) {
                    // Photo upload/crop spinner may still be running; retry Next
                }
            }
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        }
    }

    public boolean isEnterAmountScreenDisplayed() {
        return isDisplayed(enterAmountHeading);
    }

    public boolean isSetAmountScreenDisplayed() {
        return isDisplayed(setAmountHeading);
    }

    public boolean isPaymentAmountScreenDisplayed() {
        return isDisplayed(paymentAmountScreen);
    }

    /**
     * Proceeds from the One-Time Payment intro screen to Select Applicant.
     */
    public void proceedFromOneTimeIntro() {
        String implicitWait = ConfigReader.getProperty("implicit.wait");
        long seconds = (implicitWait != null && !implicitWait.isBlank())
                ? Long.parseLong(implicitWait.trim()) : 10L;
        try {
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            if (!driver.findElements(joinSchemeButton).isEmpty()) {
                driver.findElement(joinSchemeButton).click();
                return;
            }
        } finally {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
        }

        // Fallback: tap the bottom-most ImageView action button below Terms & Conditions
        List<WebElement> images = waitUtils.waitForAllVisible(
                AppiumBy.className("android.widget.ImageView")
        );
        images.get(images.size() - 1).click();
    }

    public void enterAmount(String amount) {
        type(amountField, amount);
    }

    public void clickSetTarget() {
        click(setTargetButton);
    }

    public boolean isTargetWeightPopupDisplayed() {
        return isDisplayed(targetWeightHeading);
    }

    public void enterTargetWeight(String grams) {
        // Do not call hideKeyboardSafely() here: Android Back dismisses the Set Target popup
        WebElement field = waitUtils.waitForClickable(amountField);
        field.click();
        field.clear();
        field.sendKeys(grams);
    }

    public void clickSetTargetConfirm() {
        click(setTargetConfirmButton);
        try {
            // Let the Set Target modal close, then dismiss the numeric keyboard if still open
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        hideKeyboardSafely();
    }

    public void acceptTermsAndConditions() {
        if (driver.findElements(termsCheckbox).isEmpty()) {
            scrollDown();
        }
        WebElement checkbox = waitUtils.waitForVisibility(termsCheckbox);
        // Only click if Swipe To Pay is not already enabled/visible
        if (driver.findElements(swipeToPaySlider).isEmpty()
                && !"true".equalsIgnoreCase(checkbox.getAttribute("checked"))) {
            checkbox.click();
        }
    }

    public void swipeToPay() {
        WebElement slider = waitUtils.waitForVisibility(swipeToPaySlider);
        Rectangle rect = slider.getRect();
        int startX = rect.getX() + (int) (rect.getWidth() * 0.15);
        int endX = rect.getX() + (int) (rect.getWidth() * 0.90);
        int centerY = rect.getY() + rect.getHeight() / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, centerY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), endX, centerY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }
}
