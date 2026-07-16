package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the HQ Dashboard / Overview page.
 *
 * Good news: these locators use TEXT WE HAVE ACTUALLY SEEN on the real app
 * (e.g. "CREDITS", "ROLE: ADMIN", "Total Clients"), so they are more likely
 * to work out of the box than pure guesses. Still confirm with Inspect if a
 * test fails on one of these.
 */
public class DashboardPage extends BasePage {

    private final By welcomeAdminText = By.xpath("//*[contains(text(),'Welcome')]");
    private final By roleAdminBadge = By.xpath("//*[contains(text(),'ROLE: ADMIN')]");
    private final By creditsBadge = By.xpath("//*[contains(text(),'CREDITS:')]");
    private final By freeTrialPlanBadge = By.xpath("//*[contains(text(),'Free Trial Plan')]");
    private final By logoutButton = By.cssSelector("button[class*='logout'], [aria-label='Logout'], svg[class*='logout']");

    private final By totalClientsCard = By.xpath("//*[contains(text(),'Total Clients')]/following-sibling::*[1]");
    private final By activeClientsCard = By.xpath("//*[contains(text(),'Active Clients')]/following-sibling::*[1]");

    private final By clientAccountsHeading = By.xpath("//*[contains(text(),'Client Accounts')]");
    private final By searchBox = By.cssSelector("input[placeholder*='Search by business name']");

    // Sidebar menu items - matched by their visible label text
    private final By sidebarDashboard = By.xpath("//*[contains(text(),'Dashboard')]");
    private final By sidebarAccountManagement = By.xpath("//*[contains(text(),'Account Manage')]");
    private final By sidebarCustomers = By.xpath("//*[contains(text(),'Customers')]");
    private final By sidebarCatalogs = By.xpath("//*[contains(text(),'Catalogs')]");
    private final By sidebarProfileSetup = By.xpath("//*[contains(text(),'Profile Setup')]");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDashboardLoaded() {
        return isDisplayed(welcomeAdminText) && isDisplayed(clientAccountsHeading);
    }

    public boolean isRoleAdminVisible() {
        return isDisplayed(roleAdminBadge);
    }

    public String getCreditsText() {
        return getText(creditsBadge);
    }

    public void searchClient(String query) {
        type(searchBox, query);
    }

    public void logout() {
        click(logoutButton);
    }

    public void goToCustomers() {
        click(sidebarCustomers);
    }

    public void goToCatalogs() {
        click(sidebarCatalogs);
    }

    public void goToProfileSetup() {
        click(sidebarProfileSetup);
    }

    public void goToAccountManagement() {
        click(sidebarAccountManagement);
    }
}
