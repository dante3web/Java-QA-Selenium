package com.autoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class HomePage extends BasePage {

    private static final By DASHBOARD_HEADER = By.xpath(
        "//h6[normalize-space()='Dashboard']"
    );
    private static final By WELCOME_MESSAGE = By.xpath(
        "//p[contains(@class,'oxd-userdropdown-name')]"
    );

    @Step("Check Dashboard page is loaded")
    public boolean isPageLoaded() {
        return isElementDisplayed(DASHBOARD_HEADER);
    }

    @Step("Get welcome message text")
    public String getWelcomeMessage() {
        return getText(WELCOME_MESSAGE);
    }
}
