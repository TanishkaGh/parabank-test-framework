# ParaBank Test Automation Framework

![Tests](https://github.com/TanishkaGh/parabank-test-framework/actions/workflows/tests.yml/badge.svg)

UI test automation framework for the [ParaBank](https://parabank.parasoft.com/parabank/) demo banking app, built with **Selenium WebDriver, TestNG and Java** using the **Page Object Model**.

## Tech stack
- Java 11, Maven
- Selenium WebDriver 4.27
- TestNG 7.10 (groups, DataProviders, parallel execution)
- GitHub Actions (CI, headless Chrome)
- REST Assured (API checks)
- Jenkins (local CI pipeline via Jenkinsfile)

## What's covered

| Module | Tests | Covers |
|---|---|---|
| Registration | 13 | Valid sign-up, 10 required-field checks (DataProvider), password mismatch, duplicate username |
| Login | 6 | Valid login, empty fields, invalid credentials, logout |
| Accounts | 7 | Accounts overview, open Checking/Savings, new account in overview, account details |
| Transfer Funds | 10 | Valid and decimal transfers, amount check, empty, letters, negative, zero, over-balance, same account |
| Bill Pay | 13 | Valid payment, required fields, account mismatch, negative amount |
| **Total** | **49** | 42 active + 7 tagged as known defects |

## Bugs found

Each bug was found by automation and confirmed manually. Its test is tagged `knownDefect` so the main suite stays green.

| # | Area | Bug | Severity |
|---|---|---|---|
| 1 | Login | Wrong password is accepted | Critical |
| 2 | Login | Unknown username is accepted | Critical |
| 3 | Transfer | Negative amount is accepted | High |
| 4 | Transfer | Zero amount is accepted | Medium |
| 5 | Transfer | Amount above balance is accepted | High |
| 6 | Transfer | Transfer to the same account is accepted | Medium |
| 7 | Bill Pay | Negative payment amount is accepted | High |

## Framework design
- **Page Object Model**: 6 page classes keep locators and actions separate from tests
- **BaseTest**: browser setup and teardown, shared helpers
- **ThreadLocal WebDriver**: each parallel thread gets its own browser
- **Parallel runs**: `testng.xml` runs test classes in parallel
- **Explicit waits**: handle the app's dynamic page loading
- **Failure screenshots**: saved automatically when a test fails
- **Shared test user per class**: reduces load on the public demo site to avoid rate limiting
- **UI-vs-API validation**: account balance shown in the UI is cross-checked against the ParaBank REST API using REST Assured

## How to run

```bash
# Full suite (skips known defects)
mvn test -DsuiteXmlFile=testng.xml

# Smoke tests only (5 critical flows)
mvn test -DsuiteXmlFile=smoke.xml
```

HTML report: `target/surefire-reports/index.html`

## CI
- **GitHub Actions** runs the smoke suite on every push (headless Chrome). The full suite runs on demand, because the public demo site rate-limits CI servers.
- **Jenkins** runs the same smoke suite through a `Jenkinsfile` (Pipeline as code), with JUnit test results and the HTML report archived.