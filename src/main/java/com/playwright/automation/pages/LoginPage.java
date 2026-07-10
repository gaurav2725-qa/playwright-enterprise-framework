package com.playwright.automation.pages;

import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage extends BasePage {

    private static final Logger logger =
            LoggerFactory.getLogger(LoginPage.class);

    // Selectors
    private static final String USERNAME = "#username";
    private static final String PASSWORD = "#password";
    private static final String LOGIN_BTN = "button[type='submit']";
    private static final String ERROR_MSG = ".flash.error";

    @Step("Enter username: {username}")
    public LoginPage enterUsername(String username) {
        logger.info("Entering username: {}", username);
        type(USERNAME, username);
        return this;
    }

    @Step("Enter password")
    public LoginPage enterPassword(String password) {
        logger.info("Entering password");
        type(PASSWORD, password);
        return this;
    }

    @Step("Click login button")
    public HomePage clickLogin() {
        logger.info("Clicking login button");
        click(LOGIN_BTN);
        return new HomePage();
    }

    @Step("Login as {username}")
    public HomePage loginAs(String username, String password) {
        return enterUsername(username)
                .enterPassword(password)
                .clickLogin();
    }

    public String getErrorMessage() {
        return getText(ERROR_MSG);
    }

    public boolean isErrorDisplayed() {
        return isVisible(ERROR_MSG);
    }
}