package com.playwright.automation.base;

import com.playwright.automation.config.ConfigManager;
import com.playwright.automation.driver.PlaywrightManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.nio.file.Files;
import java.nio.file.Paths;

public class BaseTest {

    private static final Logger logger =
            LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp(java.lang.reflect.Method method) {
        logger.info("========== TEST STARTING: {} ==========",
                method.getName());
        PlaywrightManager.initBrowser();

        String url = ConfigManager.getInstance().get("app.url");
        PlaywrightManager.getPage().navigate(url);
        logger.info("Navigated to: {}", url);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        String testName = result.getName();

        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("TEST FAILED: {}", testName);

            // Save screenshot on failure
            try {
                Files.createDirectories(
                        Paths.get("target/screenshots"));
                PlaywrightManager.getPage().screenshot(
                        new com.microsoft.playwright.Page
                                .ScreenshotOptions()
                                .setPath(Paths.get(
                                        "target/screenshots/"
                                                + testName + ".png")));
                logger.info("Failure screenshot saved for: {}",
                        testName);
            } catch (Exception e) {
                logger.warn("Could not save screenshot: {}",
                        e.getMessage());
            }
        }

        PlaywrightManager.saveTrace(testName);
        PlaywrightManager.closeBrowser();
        logger.info("========== TEST COMPLETE: {} ==========",
                testName);
    }
}