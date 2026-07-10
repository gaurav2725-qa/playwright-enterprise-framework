package com.playwright.automation.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import com.playwright.automation.driver.PlaywrightManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BasePage {

    private static final Logger logger =
            LoggerFactory.getLogger(BasePage.class);

    protected Page page;

    public BasePage() {
        this.page = PlaywrightManager.getPage();
    }

    protected void click(String selector) {
        logger.info("Clicking: {}", selector);
        page.locator(selector).click();
    }

    protected void type(String selector, String text) {
        logger.info("Typing '{}' into: {}", text, selector);
        page.locator(selector).fill(text);
    }

    protected String getText(String selector) {
        return page.locator(selector).textContent();
    }

    protected boolean isVisible(String selector) {
        try {
            return page.locator(selector).isVisible();
        } catch (Exception e) {
            return false;
        }
    }

    protected void waitForSelector(String selector) {
        page.waitForSelector(selector,
                new Page.WaitForSelectorOptions()
                        .setState(WaitForSelectorState.VISIBLE));
    }

    protected void navigateTo(String url) {
        logger.info("Navigating to: {}", url);
        page.navigate(url);
    }

    protected String getCurrentUrl() {
        return page.url();
    }

    protected String getTitle() {
        return page.title();
    }

    protected void takeScreenshot(String name) {
        page.screenshot(new Page.ScreenshotOptions()
                .setPath(java.nio.file.Paths.get(
                        "target/screenshots/" + name + ".png")));
        logger.info("Screenshot saved: {}", name);
    }
}