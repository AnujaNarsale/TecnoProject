# Tecnvirons AI - Selenium + TestNG Automation Suite

Automation project for the QA assignment on **www.tecnvi-ai.com**.
Built with **Selenium WebDriver + Java + TestNG**, following the **Page Object Model (POM)**.

---

## Why Selenium + TestNG (not Playwright/Cypress)

The assignment allows any framework. Selenium + TestNG was chosen because:
- It matches real, in-demand Core Java / Selenium / TestNG skills (widely used across QA teams in India).
- TestNG gives built-in test prioritization, listeners (for auto screenshots), and easy suite/xml based execution — useful for demonstrating structure in an interview.
- WebDriverManager removes the old pain of manually downloading/matching chromedriver versions.

---

## Folder Structure

```
tecnvi-selenium-automation/
├── pom.xml                          # Maven dependencies (Selenium, TestNG, WebDriverManager)
├── src/
│   ├── main/java/
│   │   ├── pages/                   # Page Object Model - one class per screen
│   │   │   ├── BasePage.java        # Shared click/type/getText helpers
│   │   │   ├── SignupPage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── DashboardPage.java
│   │   │   ├── ClientAccountsPage.java   # Business Unit creation/search/impersonate
│   │   │   └── MembershipPage.java       # Trial/plan/currency toggles
│   │   └── utils/
│   │       ├── ConfigReader.java     # Reads config.properties (no hardcoded values)
│   │       ├── DriverManager.java    # Creates/quits WebDriver (ThreadLocal-safe)
│   │       ├── WaitUtils.java        # All explicit waits live here
│   │       ├── TestDataGenerator.java# Generates unique emails/names per run
│   │       └── ScreenshotUtils.java  # Screenshot capture logic
│   └── test/
│       ├── java/tests/
│       │   ├── BaseTest.java         # @BeforeMethod/@AfterMethod driver setup
│       │   ├── TestListener.java     # Auto screenshot-on-failure (TestNG listener)
│       │   ├── AuthTests.java        # TC01-TC05: Registration, Login, Logout
│       │   ├── MembershipTests.java  # TC06-TC07: Trial activation, currency toggle
│       │   ├── BusinessUnitTests.java# TC08-TC11: BU creation, linking, search
│       │   └── ValidationTests.java  # TC12-TC13: Required field + email validation
│       └── resources/
│           ├── config.properties     # base URL, credentials, timeouts
│           └── testng.xml            # Suite definition + listener registration
├── screenshots/                      # Auto-created; failure screenshots land here
└── README.md
```

---

## Test Cases Automated (13 total)

| # | Test Case | File | Maps to Assignment Workflow |
|---|---|---|---|
| TC01 | Register with valid, unique data | AuthTests | User Registration |
| TC02 | Registration blocked on duplicate email | AuthTests | Validation Errors |
| TC03 | Login with valid credentials | AuthTests | Login |
| TC04 | Login with wrong password shows error | AuthTests | Validation Errors |
| TC05 | Logout ends session properly | AuthTests | Logout |
| TC06 | Activate 14-day Free Trial | MembershipTests | HQ Creation |
| TC07 | Currency toggle (INR/USD) updates price | MembershipTests | Form Submission |
| TC08 | Create Business Unit with valid data | BusinessUnitTests | Business Unit Creation, Record Creation |
| TC09 | Dashboard reflects HQ-BU link (Role/Client count) | BusinessUnitTests | HQ–Business Unit Linking |
| TC10 | Creating BU beyond plan limit prompts payment | BusinessUnitTests | Business Rule / Filters validation |
| TC11 | Search filters Client Accounts list | BusinessUnitTests | Search |
| TC12 | Blank BU form shows validation error | ValidationTests | Validation Errors, Form Submission |
| TC13 | Invalid email format blocked on signup | ValidationTests | Validation Errors |

**Not automated yet (documented honestly, not guessed):**
- **Record Update** and **Delete** — the app screens for editing/deleting a Business Unit were not yet located during manual exploration. Add a page object method + test once found.
- **Impersonate flow** — locator scaffolding exists in `ClientAccountsPage.impersonateButton`, but wasn't confirmed against the real DOM at time of writing. Confirm and it becomes a 14th test case.

---

## Prerequisites

1. **Java JDK 11+** installed (`java -version` to check)
2. **Maven** installed (`mvn -version` to check)
3. **Google Chrome** installed (WebDriverManager handles the driver binary automatically)

---

## Setup

1. Unzip/clone the project.
2. Open `src/test/resources/config.properties` and fill in:
   - `test.email` — a real test account email you registered on tecnvi-ai.com
   - `test.password` — that account's password
   - `base.url` — leave as-is unless testing a staging environment
3. **Before running for the first time**, open the app in Chrome and confirm the actual selectors for elements marked `// TODO` inside the `pages/` classes (Right-click element → Inspect → copy the real `name`/`id`/`class`). This is expected and normal — every automation project needs selector confirmation against the real, live DOM once.

## Running the Tests

```bash
# Run the entire suite
mvn test

# Run a single test class
mvn test -Dtest=AuthTests

# View the TestNG HTML report after a run
# (auto-generated at test-output/index.html)
```

## Reports & Screenshots

- TestNG auto-generates an HTML report at `test-output/index.html` after every run.
- Any FAILED test automatically saves a screenshot to `/screenshots/<testName>_<timestamp>.png` via `TestListener.java` — no manual work needed.

## Design Notes (for the "Automation Framework Evaluation" - Part 8 of the assignment)

- **Reusable Page Objects:** every screen is its own class; tests never contain a raw `driver.findElement(...)` call.
- **Explicit waits everywhere:** `WaitUtils` centralizes all waits — no `Thread.sleep()` anywhere in the project, which avoids flaky, slow tests.
- **Test data management:** `TestDataGenerator` creates a unique email/business name per run (using a timestamp), so re-running the suite never fails on "duplicate already exists" by accident.
- **Config-driven:** base URL, credentials, and timeouts live in `config.properties` — nothing is hardcoded inside test logic.
- **CI/CD readiness (bonus):** since this is a standard Maven + TestNG project, it can be plugged into GitHub Actions with just:
  ```yaml
  - run: mvn test
  ```
  A `.github/workflows/tests.yml` can be added once selectors are fully confirmed and tests reliably pass locally.
