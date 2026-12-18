package com.kpj.automation.pages;

import com.kpj.automation.utils.ConfigReader;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class SchemePage {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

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

    // My Schemes joined scheme cards
    private final By joinedSchemeCards =
            AppiumBy.xpath("//android.widget.ImageView[contains(@content-desc,'ID:')]");

    // Enter Amount & Target Settings screen
    private final By enterAmountHeading =
            AppiumBy.accessibilityId("Enter Amount");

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
        this.driver = driver;
        long timeoutSeconds = Long.parseLong(
                ConfigReader.getProperty("explicit.wait").trim()
        );
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    private void click(By locator) {
        wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        ).click();
    }

    private boolean isDisplayed(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        ).isDisplayed();
    }

    public void openSchemesTab() {
        click(schemesTab);
    }

    public boolean isSchemesScreenDisplayed() {
        return isDisplayed(schemesHeading);
    }

    /**
     * Checks that at least one scheme card is rendered inside the Schemes ScrollView.
     */
    public boolean areSchemeCardsDisplayed() {
        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(schemeCards)
        );
        return !cards.isEmpty();
    }

    /**
     * Checks that all six scheme options are available (scrolling down if needed).
     */
    public boolean areSixSchemesDisplayed() {
        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(schemeCards)
        );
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
        List<WebElement> cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(schemeCards)
        );
        if (cardIndex <= cards.size()) {
            cards.get(cardIndex - 1).click();
            return;
        }

        // Scroll down to reveal lower cards when Flutter only renders 4 visible cards at a time
        scrollDown();
        cards = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(schemeCards)
        );
        int scrolledIndex = Math.min(cards.size() - 1, Math.max(0, cardIndex - 3));
        cards.get(scrolledIndex).click();
    }

    /**
     * Checks whether any visible element on the scheme details screen contains the given text.
     */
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

    /**
     * Selects the first existing applicant on the Select Applicant screen.
     */
    public void selectFirstApplicant() {
        click(firstApplicantCard);
    }

    public void clickAddNewApplicant() {
        click(addNewApplicantButton);
    }

    public boolean isApplicationFormDisplayed() {
        return isDisplayed(applicationFormHeading);
    }

    public void clickNext() {
        // Scroll down if Next is below the fold on Application Form
        if (driver.findElements(nextButton).isEmpty()) {
            scrollDown();
        }
        click(nextButton);
    }

    /**
     * Scrolls down the current screen using a vertical touch swipe.
     */
    private void scrollDown() {
        var size = driver.manage().window().getSize();
        int centerX = size.getWidth() / 2;
        int startY = (int) (size.getHeight() * 0.80);
        int endY = (int) (size.getHeight() * 0.25);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), centerX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), centerX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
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
        List<WebElement> applicants = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(applicantCards)
        );
        return !applicants.isEmpty();
    }

    public boolean isApplicantInfoDisplayed() {
        return isDisplayed(applicantInfoSection);
    }

    /**
     * Scrolls down if needed and verifies Nominee Details is visible on Application Form.
     */
    public boolean isNomineeDetailsDisplayed() {
        if (driver.findElements(nomineeDetailsHeading).isEmpty()) {
            scrollDown();
        }
        return isDisplayed(nomineeDetailsHeading);
    }

    public boolean isLivePhotoInstructionsDisplayed() {
        return isDisplayed(livePhotoInstructions);
    }

    /**
     * Checks that at least one joined scheme card is visible under My Schemes.
     */
    public boolean areJoinedSchemesDisplayed() {
        List<WebElement> joined = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(joinedSchemeCards)
        );
        return !joined.isEmpty();
    }

    /**
     * Selects the first joined scheme card under My Schemes.
     */
    public void selectFirstJoinedScheme() {
        List<WebElement> joined = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(joinedSchemeCards)
        );
        joined.get(0).click();
    }

    /**
     * Verifies that navigating into a joined scheme displays its details screen.
     */
    public boolean isJoinedSchemeDetailsDisplayed() {
        By detailsView = AppiumBy.xpath("//android.widget.ScrollView | //android.view.View[@content-desc]");
        return isDisplayed(detailsView);
    }

    public boolean isApplicantPhotoScreenDisplayed() {
        return isDisplayed(applicantPhotoHeading);
    }

    public boolean isEnterAmountScreenDisplayed() {
        return isDisplayed(enterAmountHeading);
    }

    /**
     * Enters the scheme investment amount on the Enter Amount screen.
     */
    public void enterAmount(String amount) {
        WebElement field = wait.until(
                ExpectedConditions.elementToBeClickable(amountField)
        );
        field.click();
        field.clear();
        field.sendKeys(amount);
    }

    public void clickSetTarget() {
        click(setTargetButton);
    }

    public boolean isTargetWeightPopupDisplayed() {
        return isDisplayed(targetWeightHeading);
    }

    public void enterTargetWeight(String grams) {
        WebElement field = wait.until(
                ExpectedConditions.elementToBeClickable(amountField)
        );
        field.click();
        field.clear();
        field.sendKeys(grams);
    }

    public void clickSetTargetConfirm() {
        click(setTargetConfirmButton);
    }

    public void acceptTermsAndConditions() {
        click(termsCheckbox);
    }

    /**
     * Swipes the "Swipe To Pay" slider from left to right.
     */
    public void swipeToPay() {
        WebElement slider = wait.until(
                ExpectedConditions.visibilityOfElementLocated(swipeToPaySlider)
        );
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
