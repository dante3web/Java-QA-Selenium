package com.autoqa.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.autoqa.data.TestData;
import com.autoqa.pages.AdminPage;
import com.autoqa.pages.LoginPage;


import static org.assertj.core.api.Assertions.assertThat;

@Feature("Admin User Management")
public class AdminPageTest extends BaseTest {

    private static final String ADMIN_URL = "web/index.php/admin/viewSystemUsers";

    private AdminPage adminPage;
    private LoginPage loginPage;

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();

        // Предусловие: логин
        loginPage = new LoginPage();
        loginPage.login(TestData.USERNAME, TestData.PASSWORD);

        // Переход в раздел Admin
        adminPage = new AdminPage();
        adminPage.clickAdminMenu();

        // Проверка 1: страница Admin загрузилась
        assertThat(adminPage.isAdminPageLoaded())
            .as("Admin page title should be visible")
            .isTrue();

        // Проверка 2: URL содержит ожидаемый путь
        assertThat(adminPage.getPageUrl())
            .as("URL should contain Admin section path")
            .contains(ADMIN_URL);
    }

    @Test
    @Story("Create new admin user")
    @Description("Verify that a new user with Admin role can be created successfully")
    @Severity(SeverityLevel.CRITICAL)
    public void testAddNewAdminUser() {
        adminPage.clickAddButton();

        // Выбор роли
        adminPage.clickUserRoleDropdown();
        adminPage.selectUserRole(TestData.USER_ROLE);

        // Выбор статуса
        adminPage.clickStatusDropdown();
        adminPage.selectStatus(TestData.STATUS);

        // Выбор сотрудника
        adminPage.inputEmployeeName(TestData.EMPLOYEE_NAME);
        adminPage.selectEmployeeFromDropdown(TestData.EMPLOYEE_NAME);

        // Ввод имени пользователя
        adminPage.inputUsername(TestData.NEW_USERNAME);

        // Ввод пароля
        adminPage.inputPassword(TestData.USER_PASSWORD);
        adminPage.inputConfirmPassword(TestData.USER_PASSWORD);

        adminPage.clickSaveButton();

        // Проверка 1: появился success toast
        assertThat(adminPage.isSuccessMessageDisplayed())
            .as("Success toast should appear after saving")
            .isTrue();

        // Проверка 2: карточка с нужными значениями есть в таблице
        assertThat(adminPage.isUserPresentInTable(
                TestData.NEW_USERNAME,
                TestData.USER_ROLE,
                TestData.EMPLOYEE_NAME,
                TestData.STATUS))
            .as("User '%s' with role '%s', employee '%s', status '%s' should be in the table",
                TestData.NEW_USERNAME, TestData.USER_ROLE, TestData.EMPLOYEE_NAME, TestData.STATUS)
            .isTrue();
    }
}
