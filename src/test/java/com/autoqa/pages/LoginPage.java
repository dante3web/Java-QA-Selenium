package com.autoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By USERNAME_INPUT = By.name("username");
    private static final By PASSWORD_INPUT = By.name("password");
    private static final By LOGIN_BUTTON   = By.xpath(
        "//button[@type='submit' and contains(@class,'orangehrm-login-button')]"
    );
    private static final By ERROR_MESSAGE  = By.xpath(
        "//div[contains(@class,'oxd-alert-content')]//p"
    );

    @Step("Enter username: {username}")
    public void enterUsername(String username) {
        sendKeys(USERNAME_INPUT, username);
    }

    @Step("Enter password")
    public void enterPassword(String password) {
        sendKeys(PASSWORD_INPUT, password);
    }

    @Step("Click Login button")
    public void clickLoginButton() {
        click(LOGIN_BUTTON);
    }

    @Step("Login as '{username}'")
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isUsernameFieldDisplayed() {
        return isElementDisplayed(USERNAME_INPUT);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }
}
