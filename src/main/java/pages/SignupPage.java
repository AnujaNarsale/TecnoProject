package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Signup / Free Trial signup form.
 *
 * ============================ IMPORTANT ============================
 * The By locators below use common, sensible guesses (name/type attributes,
 * visible text). Before running for the first time:
 *   1. Open the signup page in Chrome.
 *   2. Right-click each field -> Inspect.
 *   3. Confirm the actual name/id/placeholder and update the locator here
 *      ONLY in this file - tests never need to change.
 * This is exactly what "Page Object Model" gives you: one place to fix
 * selectors instead of hunting through every test file.
 * =====================================================================
 */
public class SignupPage extends BasePage {

    // TODO: confirm these against the real DOM (Inspect element)
    private final By fullNameField = By.cssSelector("input[name='name'], input[name='fullName']");
    private final By emailField = By.cssSelector("input[type='email'], input[name='email']");
    private final By passwordField = By.cssSelector("input[type='password']");
    private final By signUpButton = By.xpath("//button[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'sign up') or contains(text(),'Free Trial')]");
    private final By errorMessage = By.cssSelector(".error, .error-message, [class*='error']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public void enterFullName(String name) {
        type(fullNameField, name);
    }

    public void enterEmail(String email) {
        type(emailField, email);
    }

    public void enterPassword(String password) {
        type(passwordField, password);
    }

    public void clickSignUp() {
        click(signUpButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    /** Convenience method combining the full happy-path signup flow. */
    public void signUp(String name, String email, String password) {
        enterFullName(name);
        enterEmail(email);
        enterPassword(password);
        clickSignUp();
    }
}
