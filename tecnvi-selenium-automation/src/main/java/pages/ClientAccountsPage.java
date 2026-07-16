package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;

/**
 * Page Object for the "Client Accounts" section - creating and managing
 * Business Units (BUs), and the (still-to-be-confirmed) Impersonate action.
 *
 * TODO once you locate the actual "Create BU" form and "Impersonate" button:
 *   - Replace addBuButton / businessNameField / businessEmailField / saveBuButton
 *     locators with the confirmed real ones (Inspect element).
 *   - Replace impersonateButton locator once you find where it lives on the card.
 */
public class ClientAccountsPage extends BasePage {

    private final By searchBox = By.cssSelector("input[placeholder*='Search by business name']");
    private final By addBuButton = By.xpath("//*[contains(text(),'PAY TO ADD') or contains(text(),'Add BU')]");
    private final By payToAddButton = By.xpath("//*[contains(text(),'PAY TO ADD')]");

    // TODO: confirm once the "create BU" form is located (likely opens as a modal)
    private final By businessNameField = By.cssSelector("input[name='businessName'], input[name='name']");
    private final By businessEmailField = By.cssSelector("input[name='businessEmail'], input[type='email']");
    private final By saveBuButton = By.xpath("//button[contains(text(),'Save') or contains(text(),'Create') or contains(text(),'Submit')]");

    private final By requiredFieldError = By.cssSelector(".error, .error-message, [class*='error']");

    // A BU "card" - matched generically by the Active/status badge inside it
    private final By buCards = By.xpath("//*[contains(text(),'Active') or contains(text(),'Inactive')]/ancestor::div[contains(@class,'card') or contains(@class,'Card')][1]");

    // TODO: confirm the real Impersonate control - could be a button, an icon, or a 3-dot menu
    private final By impersonateButton = By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'impersonate')]");

    public ClientAccountsPage(WebDriver driver) {
        super(driver);
    }

    public void searchBusiness(String query) {
        type(searchBox, query);
    }

    public int getVisibleBuCardCount() {
        return driver.findElements(buCards).size();
    }

    public void openCreateBuForm() {
        click(addBuButton);
    }

    public void createBusinessUnit(String businessName, String businessEmail) {
        type(businessNameField, businessName);
        type(businessEmailField, businessEmail);
        click(saveBuButton);
    }

    public void submitBlankBuForm() {
        // deliberately does NOT fill fields - used for the "required field" negative test
        click(saveBuButton);
    }

    public boolean isValidationErrorShown() {
        return isDisplayed(requiredFieldError);
    }

    public boolean isPayToAddVisible() {
        return isDisplayed(payToAddButton);
    }

    public void clickImpersonate() {
        click(impersonateButton);
    }

    public boolean isBusinessNameVisible(String businessName) {
        List<org.openqa.selenium.WebElement> matches =
                driver.findElements(By.xpath("//*[contains(text(),'" + businessName + "')]"));
        return !matches.isEmpty();
    }
}
