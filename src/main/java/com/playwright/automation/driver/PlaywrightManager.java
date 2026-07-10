package com.playwright.automation.driver;

import com.microsoft.playwright.*;
import com.playwright.automation.config.ConfigManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlaywrightManager {

    private static final Logger logger =
            LoggerFactory.getLogger(PlaywrightManager.class);

    private static final ThreadLocal<Playwright> playwrightThread =
            new ThreadLocal<>();
    private static final ThreadLocal<Browser> browserThread =
            new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> contextThread =
            new ThreadLocal<>();
    private static final ThreadLocal<Page> pageThread =
            new ThreadLocal<>();

    private PlaywrightManager() {}

    public static void initBrowser() {
        String browserName = ConfigManager.getInstance()
                .get("browser", "chromium");
        boolean headless = ConfigManager.getInstance()
                .getBoolean("headless", false);
        boolean tracingEnabled = ConfigManager.getInstance()
                .getBoolean("tracing.enabled", true);

        logger.info("Initialising {} browser | headless={}",
                browserName, headless);

        Playwright playwright = Playwright.create();
        playwrightThread.set(playwright);

        Browser browser = createBrowser(playwright,
                browserName, headless);
        browserThread.set(browser);

        BrowserContext context = browser.newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1920, 1080));

        if (tracingEnabled) {
            context.tracing().start(
                    new Tracing.StartOptions()
                            .setScreenshots(true)
                            .setSnapshots(true)
                            .setSources(true));
            logger.info("Tracing started");
        }

        contextThread.set(context);
        pageThread.set(context.newPage());

        logger.info("Browser initialised successfully");
    }

    private static Browser createBrowser(Playwright playwright,
                                         String browserName,
                                         boolean headless) {
        BrowserType.LaunchOptions options =
                new BrowserType.LaunchOptions()
                        .setHeadless(headless);

        return switch (browserName.toLowerCase()) {
            case "chromium" -> playwright.chromium().launch(options);
            case "firefox"  -> playwright.firefox().launch(options);
            case "webkit"   -> playwright.webkit().launch(options);
            default -> throw new RuntimeException(
                    "Unsupported browser: " + browserName);
        };
    }

    public static Page getPage() {
        return pageThread.get();
    }

    public static void saveTrace(String testName) {
        try {
            String tracePath = "target/traces/" + testName + ".zip";
            contextThread.get().tracing().stop(
                    new Tracing.StopOptions().setPath(
                            java.nio.file.Paths.get(tracePath)));
            logger.info("Trace saved: {}", tracePath);
        } catch (Exception e) {
            logger.warn("Failed to save trace: {}", e.getMessage());
        }
    }

    public static void closeBrowser() {
        try {
            if (contextThread.get() != null) {
                contextThread.get().close();
                contextThread.remove();
            }
            if (browserThread.get() != null) {
                browserThread.get().close();
                browserThread.remove();
            }
            if (playwrightThread.get() != null) {
                playwrightThread.get().close();
                playwrightThread.remove();
            }
            pageThread.remove();
            logger.info("Browser closed successfully");
        } catch (Exception e) {
            logger.error("Error closing browser: {}", e.getMessage());
        }
    }
}