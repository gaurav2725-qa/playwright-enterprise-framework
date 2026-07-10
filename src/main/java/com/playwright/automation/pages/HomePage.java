package com.playwright.automation.pages;

import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HomePage extends BasePage {

    private static final Logger logger =
            LoggerFactory.getLogger(HomePage.class);

    private static final String SUCCESS_MSG = ".flash.success";
    private static final String LOGOUT_BTN  = "a[href='/logout']";
    private static final String HEADING      = "h2";

    @Step("Get success message")
    public String getSuccessMessage() {
        waitForSelector(SUCCESS_MSG);
        return getText(SUCCESS_MSG);
    }

    @Step("Check success message displayed")
    public boolean isSuccessMessageDisplayed() {
        return isVisible(SUCCESS_MSG);
    }

    @Step("Get page heading")
    public String getPageHeading() {
        return getText(HEADING);
    }

    @Step("Logout")
    public LoginPage logout() {
        logger.info("Logging out");
        click(LOGOUT_BTN);
        return new LoginPage();
    }
}