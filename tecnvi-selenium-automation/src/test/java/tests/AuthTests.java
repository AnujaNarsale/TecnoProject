package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import pages.SignupPage;
import utils.ConfigReader;
import utils.TestDataGenerator;

/**
 * Covers: User Registration, Login (positive + negative), Logout.
 * Matches Part 2 test cases AUTH-01, AUTH-02, AUTH-05, AUTH-06, AUTH-08.
 */
public class AuthTests extends BaseTest {

    @Test(priority = 1, description = "TC01: Register a new user with valid, unique details")
    public void testUserRegistrationWithValidData() {
        SignupPage signupPage = new SignupPage(driver);
        String uniqueEmail = TestDataGenerator.uniqueEmail();
        String password = TestDataGenerator.randomPassword();

        signupPage.signUp("QA Automation User", uniqueEmail, password);

        // Assertion: after successful signup we should land away from the signup page
        // (either a dashboard or a trial/membership page)
        Assert.assertFalse(driver.getCurrentUrl().contains("signup"),
                "Expected to be redirected away from signup page after successful registration");
    }

    @Test(priority = 2, description = "TC02: Registration should be blocked when the email is already registered")
    public void testRegistrationWithDuplicateEmailIsBlocked() {
        SignupPage signupPage = new SignupPage(driver);

        // Uses the same known/existing test email from config on purpose
        signupPage.signUp("Duplicate User", ConfigReader.get("test.email"), "SomePassword123!");

        Assert.assertTrue(signupPage.isErrorDisplayed(),
                "Expected a duplicate-email error message, but none was shown");
    }

    @Test(priority = 3, description = "TC03: Login with valid credentials should reach the HQ dashboard")
    public void testLoginWithValidCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.email"), ConfigReader.get("test.password"));

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardLoaded(),
                "Expected the HQ Dashboard to load after a valid login");
    }

    @Test(priority = 4, description = "TC04: Login with an incorrect password should show an error and NOT log in")
    public void testLoginWithInvalidPasswordShowsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.email"), "WrongPassword999!");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Expected an invalid-credentials error message");
        Assert.assertFalse(driver.getCurrentUrl().contains("dashboard"),
                "User should NOT reach the dashboard with a wrong password");
    }

    @Test(priority = 5, description = "TC05: Logout should end the session and prevent dashboard access afterwards")
    public void testLogoutEndsSession() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.email"), ConfigReader.get("test.password"));

        DashboardPage dashboardPage = new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isDashboardLoaded(), "Pre-condition: should be logged in first");

        dashboardPage.logout();

        // Try re-visiting the dashboard URL directly after logout
        driver.get(ConfigReader.get("base.url") + "/admin-users/overview");
        Assert.assertFalse(new DashboardPage(driver).isDashboardLoaded(),
                "Dashboard should NOT be accessible after logout (session should be cleared)");
    }
}
