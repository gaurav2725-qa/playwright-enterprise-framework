# Playwright Enterprise Framework

Java UI automation framework using Playwright, TestNG, and Allure against the
public demo login page configured in `config.properties`.

## Requirements

- Java 17
- Maven
- Valid demo-account credentials for the configured application

## Configuration

Set `APP_USERNAME` and `APP_PASSWORD` in the shell before running tests. Java
reads process environment variables directly; copying `.env.example` to `.env`
does not load it automatically.

```powershell
$env:APP_USERNAME = "<demo username>"
$env:APP_PASSWORD = "<demo password>"
```

## Run

```powershell
mvn clean test
```

Tests run with the browser mode configured in `config.properties`; failure
screenshots and traces are generated under `target/`.