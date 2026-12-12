# Playwright Enterprise Framework

Java UI automation framework using Playwright, TestNG, and Allure against the
local login fixture in the Cypress E2E repository.

## Description and workflow

**Description:** A Java Playwright, TestNG, and Allure UI test project that exercises the shared local login
fixture.

**Workflow:**
1. Start the shared fixture from the sibling Cypress repository.
2. Run the TestNG tests using Playwright and the configured headless browser.
3. On failures, inspect the screenshots and traces under `target/`; CI starts the
   fixture and installs Chromium.

**Run and validate:** Start the fixture with `npm run start:fixture` in `..\cypress-e2e-framework`, then
   run `mvn test` here.

## Requirements

- Java 17
- Maven
- Node.js and npm for the local fixture

## Configuration

The framework uses local fixture URL and demo credentials by default; no
external account is required. Start the fixture in another terminal:

```powershell
Set-Location ..\cypress-e2e-framework
npm ci
npm run start:fixture
```

Then, in this project, run:

```powershell
mvn test
```

Playwright Chromium must be installed locally (see the [Playwright Java
installation guide](https://playwright.dev/java/docs/intro#installing-browsers)).
The GitHub Actions workflow installs Chromium and starts the same public local
fixture automatically; no external account or secret is required.
The default browser is headless. Override `APP_URL`, `APP_USERNAME`,
`APP_PASSWORD`, `BROWSER`, or `HEADLESS` through environment variables for an
authorized target. Java does not load `.env` files automatically. Stop the
fixture with Ctrl+C after the run. Failure screenshots and traces are generated
under `target/`.