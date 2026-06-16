package com.autoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.autoqa.config.ConfigManager;
import com.autoqa.utils.DriverManager;

import java.time.Duration;

public class BasePage {

    // Each subclass gets its own logger name via getClass()
    protected final Logger logger = LoggerFactory.getLogger(getClass());

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    private final WebDriverWait shortWait;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigManager.getExplicitWait()));
        this.shortWait = new WebDriverWait(driver, Duration.ofSeconds(2));
    }

    public void navigateTo(String url) {
        driver.navigate().to(url);
        logger.info("Navigated to: {}", url);
    }

    public WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        element.click();
        logger.debug("Clicked: {}", locator);
    }

    public void sendKeys(By locator, String text) {
        WebElement element = waitForElement(locator);
        element.clear();
        element.sendKeys(text);
        logger.debug("Typed '{}' into: {}", text, locator);
    }

    public String getText(By locator) {
        return waitForElement(locator).getText();
    }

    /**
     * Uses a short wait to avoid false negatives from instant findElement.
     * Returns false if the element is not visible within 2 seconds.
     */
    public boolean isElementDisplayed(By locator) {
        try {
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (Exception e) {
            logger.debug("Element not visible: {}", locator);
            return false;
        }
    }

    public void waitForElementToDisappear(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        logger.debug("Element disappeared: {}", locator);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
