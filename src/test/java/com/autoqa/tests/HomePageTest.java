package com.autoqa.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.autoqa.data.TestData;
import com.autoqa.pages.HomePage;
import com.autoqa.pages.LoginPage;

import static org.assertj.core.api.Assertions.assertThat;

@Feature("Dashboard")
public class HomePageTest extends BaseTest {

    private HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        LoginPage loginPage = new LoginPage();
        loginPage.login(TestData.USERNAME, TestData.PASSWORD);
        homePage = new HomePage();
    }

    @Test
    @Story("Dashboard loads after login")
    @Description("Dashboard header should be visible after successful login")
    @Severity(SeverityLevel.BLOCKER)
    public void testDashboardIsLoaded() {
        assertThat(homePage.isPageLoaded())
            .as("Dashboard header should be visible")
            .isTrue();
    }

    @Test
    @Story("Welcome message")
    @Description("Welcome message should contain the logged-in username")
    @Severity(SeverityLevel.NORMAL)
    public void testWelcomeMessageIsDisplayed() {
        String welcome = homePage.getWelcomeMessage();

        assertThat(welcome)
            .as("Welcome message should not be empty")
            .isNotBlank();
    }
}
