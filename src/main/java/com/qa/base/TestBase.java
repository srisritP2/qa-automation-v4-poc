package com.qa.base;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Properties;

public class TestBase {
    protected static final Logger logger = LoggerFactory.getLogger(TestBase.class);
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Properties prop;

    public TestBase() {
        loadPropertiesIfNeeded();
    }

    protected static void loadPropertiesIfNeeded() {
        if (prop != null) {
            return;
        }
        prop = new Properties();
        String configPath = System.getProperty("user.dir") + "/src/test/resources/config/config.properties";
        try (FileInputStream ip = new FileInputStream(configPath)) {
            prop.load(ip);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties from " + configPath, e);
        }
    }

    public static String getTargetUrl() {
        loadPropertiesIfNeeded();
        String override = System.getProperty("url");
        if (override != null && !override.trim().isEmpty()) {
            return override.trim();
        }
        return prop.getProperty("url", "https://srisritP2.github.io/geocall-dev-poc/#/login").trim();
    }

    public static void initialization() {
        loadPropertiesIfNeeded();
        String browserName = System.getProperty("browser", prop.getProperty("browser", "chrome")).trim().toLowerCase();
        boolean isHeadless = Boolean.parseBoolean(System.getProperty("headless", prop.getProperty("headless", "false")));
        int width = Integer.parseInt(System.getProperty("screen.width", "1920"));
        int height = Integer.parseInt(System.getProperty("screen.height", "1080"));

        switch (browserName) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-notifications", "--incognito");
                if (isHeadless) {
                    chromeOptions.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--disable-gpu");
                    chromeOptions.addArguments("--window-size=" + width + "," + height);
                } else {
                    chromeOptions.addArguments("--start-maximized");
                }
                driver = new ChromeDriver(chromeOptions);
                break;

            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (isHeadless) {
                    firefoxOptions.addArguments("-headless", "--width=" + width, "--height=" + height);
                }
                driver = new FirefoxDriver(firefoxOptions);
                break;

            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                edgeOptions.addArguments("--incognito");
                if (isHeadless) {
                    edgeOptions.addArguments("--headless=new", "--window-size=" + width + "," + height);
                }
                driver = new EdgeDriver(edgeOptions);
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browserName);
        }

        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        String targetUrl = getTargetUrl();
        logger.info("Navigating to target URL: {} (browser={}, headless={})", targetUrl, browserName, isHeadless);
        driver.get(targetUrl);
        waitForPageLoad();
    }

    public static void waitForPageLoad() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(20)).until(webDriver ->
                    "complete".equals(((JavascriptExecutor) webDriver).executeScript("return document.readyState")));
        } catch (TimeoutException e) {
            logger.warn("Page load wait timed out, continuing...");
        }
    }

    public static WebElement waitForVisible(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .ignoring(StaleElementReferenceException.class)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(By locator) {
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .ignoring(StaleElementReferenceException.class)
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean isDisplayed(By locator) {
        return isDisplayed(locator, 10);
    }

    public static boolean isDisplayed(By locator, int timeoutSeconds) {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
                    .ignoring(StaleElementReferenceException.class)
                    .until(ExpectedConditions.visibilityOfElementLocated(locator))
                    .isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public static void safeClick(By locator) {
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement el = waitForClickable(locator);
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
                el.click();
                return;
            } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                attempts++;
            }
        }
        throw new RuntimeException("Failed to click element after retries: " + locator);
    }

    public static void enterText(By locator, String value) {
        WebElement el = waitForVisible(locator);
        el.clear();
        el.sendKeys(value);
    }

    public static void selectByVisibleText(By locator, String visibleText) {
        WebElement el = waitForVisible(locator);
        new Select(el).selectByVisibleText(visibleText);
    }

    public static void selectByValue(By locator, String value) {
        WebElement el = waitForVisible(locator);
        new Select(el).selectByValue(value);
    }

    public static String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    public static byte[] captureScreenshotBytes() {
        if (driver == null) {
            return new byte[0];
        }
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            logger.warn("Unable to capture screenshot bytes: {}", e.getMessage());
            return new byte[0];
        }
    }

    public static void takeScreenshot(String testName) {
        if (driver == null) {
            return;
        }
        try {
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destDir = new File(System.getProperty("user.dir") + File.separator + "screenshots");
            if (!destDir.exists()) {
                destDir.mkdirs();
            }
            String safeName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
            File destFile = new File(destDir, safeName + "_" + System.currentTimeMillis() + ".png");
            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            logger.info("Screenshot saved: {}", destFile.getAbsolutePath());
        } catch (Exception e) {
            logger.warn("Error saving screenshot: {}", e.getMessage());
        }
    }
}
