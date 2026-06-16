package com.autoqa.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.Test;
import com.autoqa.data.TestData;
import com.autoqa.pages.HomePage;
import com.autoqa.pages.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Authentication")
public class LoginTest extends BaseTest {

    @Test
    @Story("Successful login")
    @Description("Valid credentials should redirect user to the Dashboard page")
    @Severity(SeverityLevel.BLOCKER)
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.login(TestData.USERNAME, TestData.PASSWORD);

        HomePage homePage = new HomePage();
        assertThat(homePage.isPageLoaded())
            .as("Dashboard header should be visible after successful login")
            .isTrue();
    }

    @Test
    @Story("Failed login")
    @Description("Invalid credentials should show an error message")
    @Severity(SeverityLevel.CRITICAL)
    public void testLoginWithInvalidCredentials() {
        LoginPage loginPage = new LoginPage();
        loginPage.login("invalidUser", "wrongPassword");

        assertThat(loginPage.getErrorMessage())
            .as("Error message text")
            .isEqualTo("Invalid credentials");
    }
}
