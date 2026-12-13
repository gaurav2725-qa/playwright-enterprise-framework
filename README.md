# Playwright Enterprise Framework

Java UI automation framework using Playwright, TestNG, and Allure against the
local login fixture in the Cypress E2E repository.

This is a focused reference example, not a claim that the framework is
production-ready. It is intentionally kept alongside the Selenium example so
the same login journey can be compared across both tools.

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

The portfolio-level rationale for keeping Playwright and Selenium equally
visible is documented in the
[quality engineering strategy](https://github.com/gaurav2725-qa/devops-cicd-framework/blob/master/docs/quality-engineering-strategy.md#ui-framework-comparison).