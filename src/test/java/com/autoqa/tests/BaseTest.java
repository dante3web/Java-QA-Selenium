package com.autoqa.tests;

import io.qameta.allure.Step;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.autoqa.config.ConfigManager;
import com.autoqa.utils.DriverManager;

public class BaseTest {
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    @BeforeMethod
    @Step("Initialize WebDriver and navigate to base URL")
    public void setUp() {
        logger.info("Starting test setup");
        DriverManager.initializeDriver();
        DriverManager.getDriver().navigate().to(ConfigManager.getBaseUrl());
        logger.info("Test setup completed. Base URL: {}", ConfigManager.getBaseUrl());
    }

    @AfterMethod
    @Step("Quit WebDriver")
    public void tearDown() {
        logger.info("Starting test teardown");
        DriverManager.quitDriver();
        logger.info("Test teardown completed");
    }
}
