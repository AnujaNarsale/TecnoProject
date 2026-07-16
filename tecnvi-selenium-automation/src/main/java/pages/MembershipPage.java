package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Membership / Choose Your Plan page.
 * Locators here use real visible text seen on the actual page
 * ("Free Trial", "Try it", "INR", "USD", "Monthly", "Annual").
 */
public class MembershipPage extends BasePage {

    private final By tryItButton = By.xpath("//*[contains(text(),'Free Trial')]/ancestor::*[self::div][1]//*[contains(text(),'Try it')]");
    private final By inrToggle = By.xpath("//*[contains(text(),'INR')]");
    private final By usdToggle = By.xpath("//*[contains(text(),'USD')]");
    private final By monthlyToggle = By.xpath("//*[contains(text(),'Monthly')]");
    private final By annualToggle = By.xpath("//*[contains(text(),'Annual')]");
    private final By accessRestrictedModal = By.xpath("//*[contains(text(),'Access Restricted')]");
    private final By noActivePlanBadge = By.xpath("//*[contains(text(),'No Active Plan')]");
    private final By marvelPlanPrice = By.xpath("//*[contains(text(),'Marvel')]/ancestor::*[1]//*[contains(text(),'₹') or contains(text(),'$')]");

    public MembershipPage(WebDriver driver) {
        super(driver);
    }

    public void activateFreeTrial() {
        click(tryItButton);
    }

    public boolean isAccessRestrictedShown() {
        return isDisplayed(accessRestrictedModal);
    }

    public boolean isNoActivePlanShown() {
        return isDisplayed(noActivePlanBadge);
    }

    public void switchToUSD() {
        click(usdToggle);
    }

    public void switchToINR() {
        click(inrToggle);
    }

    public void switchToAnnual() {
        click(annualToggle);
    }

    public void switchToMonthly() {
        click(monthlyToggle);
    }

    public String getMarvelPlanPriceText() {
        return getText(marvelPlanPrice);
    }
}
