package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ClientAccountsPage;
import pages.LoginPage;
import pages.SignupPage;
import utils.ConfigReader;

/**
 * Covers: Validation Errors - required fields, blank submissions.
 * Matches Part 2/3 test cases AUTH-03, AUTH-04, BU-02, FRM-01.
 */
public class ValidationTests extends BaseTest {

    @Test(priority = 1, description = "TC12: Submitting the BU creation form with blank required fields should show validation errors")
    public void testCreateBuWithBlankFieldsShowsValidationError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.email"), ConfigReader.get("test.password"));

        ClientAccountsPage clientAccountsPage = new ClientAccountsPage(driver);
        clientAccountsPage.openCreateBuForm();
        clientAccountsPage.submitBlankBuForm();

        Assert.assertTrue(clientAccountsPage.isValidationErrorShown(),
                "Expected a required-field validation error when submitting a blank BU form");
    }

    @Test(priority = 2, description = "TC13: Signup with an invalid email format should be blocked with a clear error")
    public void testSignupWithInvalidEmailFormatShowsError() {
        SignupPage signupPage = new SignupPage(driver);
        signupPage.signUp("Invalid Email Test", "not-a-valid-email", "SomePassword123!");

        Assert.assertTrue(signupPage.isErrorDisplayed(),
                "Expected an invalid email format error message");
    }
}
