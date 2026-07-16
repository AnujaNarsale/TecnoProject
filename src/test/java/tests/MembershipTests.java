package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.MembershipPage;
import utils.ConfigReader;

/**
 * Covers: HQ Creation / trial activation and plan-related UI validation.
 * Matches Part 2 test cases MEM-01 to MEM-05.
 */
public class MembershipTests extends BaseTest {

    @Test(priority = 1, description = "TC06: Activate the 14-day Free Trial from the Membership page")
    public void testActivateFreeTrial() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.email"), ConfigReader.get("test.password"));

        MembershipPage membershipPage = new MembershipPage(driver);
        // Navigate directly to membership page - update the path once confirmed
        driver.get(ConfigReader.get("base.url") + "/admin-users/membership");

        membershipPage.activateFreeTrial();

        Assert.assertFalse(membershipPage.isAccessRestrictedShown(),
                "Access should NOT be restricted after activating the free trial");
    }

    @Test(priority = 2, description = "TC07: Currency toggle (INR <-> USD) should update displayed prices")
    public void testCurrencyToggleUpdatesPrice() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.get("test.email"), ConfigReader.get("test.password"));

        MembershipPage membershipPage = new MembershipPage(driver);
        driver.get(ConfigReader.get("base.url") + "/admin-users/membership");

        String priceInInr = membershipPage.getMarvelPlanPriceText();
        membershipPage.switchToUSD();
        String priceInUsd = membershipPage.getMarvelPlanPriceText();

        Assert.assertNotEquals(priceInInr, priceInUsd,
                "Price text should change when currency is switched from INR to USD");
    }
}
