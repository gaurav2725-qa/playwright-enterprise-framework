package com.playwright.automation.tests;

import com.playwright.automation.base.BaseTest;
import com.playwright.automation.config.ConfigManager;
import com.playwright.automation.driver.PlaywrightManager;
import com.playwright.automation.pages.HomePage;
import com.playwright.automation.pages.LoginPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.Assert;
import org.testng.annotations.Test;

@Feature("Login")
public class LoginTest extends BaseTest {

    @Test
    @Story("Valid Login")
    @Description("Verify user can login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void testValidLogin() {
        String username = ConfigManager.getInstance()
                .getRequired("app.username");
        String password = ConfigManager.getInstance()
                .getRequired("app.password");

        HomePage homePage = new LoginPage()
                .loginAs(username, password);

        Assert.assertTrue(
                homePage.isSuccessMessageDisplayed(),
                "Success message should be displayed");
        Assert.assertTrue(
                homePage.getSuccessMessage()
                        .contains("You logged into a secure area!"),
                "Success message text mismatch");
    }

    @Test
    @Story("Invalid Login")
    @Description("Verify error shown with invalid credentials")
    @Severity(SeverityLevel.NORMAL)
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage()
                .enterUsername("wronguser")
                .enterPassword("wrongpass");

        loginPage.clickLogin();

        Assert.assertTrue(
                loginPage.isErrorDisplayed(),
                "Error message should be displayed");
    }

    @Test
    @Story("Valid Login")
    @Description("Verify user can logout successfully")
    @Severity(SeverityLevel.NORMAL)
    public void testLogout() {
        String username = ConfigManager.getInstance()
                .getRequired("app.username");
        String password = ConfigManager.getInstance()
                .getRequired("app.password");

        new LoginPage()
                .loginAs(username, password)
                .logout();

        Assert.assertTrue(
                PlaywrightManager.getPage().url().startsWith(
                        ConfigManager.getInstance().get("app.url")),
                "Should redirect to the configured login page after logout");
    }
}