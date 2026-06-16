package com.autoqa.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class AdminPage extends BasePage {

    // Локатор пункта меню Admin в боковой навигации
    private static final By ADMIN_MENU = By.xpath(
        "//span[contains(@class,'oxd-main-menu-item--name') and text()='Admin']"
    );

    // Локатор заголовка страницы Admin — используется для проверки загрузки страницы
    private static final By ADMIN_PAGE_TITLE = By.xpath("//h6[text()='Admin']");

    // Локатор контейнера таблицы пользователей
    private static final By USERS_TABLE = By.xpath("//div[@class='orangehrm-container']");

    // Локатор кнопки Add — открывает форму создания пользователя
    private static final By ADD_BUTTON = By.xpath(
        "//button[normalize-space()='Add']"
    );

    // Локатор кнопки Save — сохраняет форму создания пользователя
    private static final By SAVE_BUTTON = By.xpath(
        "//button[@type='submit' and normalize-space()='Save']"
    );

    // Локатор дропдауна User Role в форме создания пользователя
    private static final By USER_ROLE_DROPDOWN = By.xpath(
        "//label[text()='User Role']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text')]"
    );

    // Локатор дропдауна Status в форме создания пользователя
    private static final By STATUS_DROPDOWN = By.xpath(
        "//label[text()='Status']/parent::div/following-sibling::div//div[contains(@class,'oxd-select-text')]"
    );

    // Локатор поля ввода имени сотрудника с автокомплитом
    private static final By EMPLOYEE_NAME_INPUT = By.xpath(
        "//input[@placeholder='Type for hints...']"
    );

    // Локатор поля ввода пароля
    private static final By PASSWORD_INPUT = By.xpath(
        "//label[text()='Password']/parent::div/following-sibling::div//input[@type='password']"
    );

    // Локатор поля подтверждения пароля
    private static final By CONFIRM_PASSWORD_INPUT = By.xpath(
        "//label[text()='Confirm Password']/parent::div/following-sibling::div//input[@type='password']"
    );

    // Локатор поля ввода имени пользователя (Username)
    private static final By USERNAME_INPUT = By.xpath(
        "//label[text()='Username']/parent::div/following-sibling::div//input"
    );

    // Локатор всплывающего уведомления об успешном сохранении
    private static final By SUCCESS_TOAST = By.xpath(
        "//div[contains(@class,'oxd-toast--success')]"
    );


    // ===== NAVIGATION =====

    // Кликает по пункту Admin в боковом меню — переход на страницу управления пользователями
    @Step("Click 'Admin' in main menu")
    public void clickAdminMenu() {
        click(ADMIN_MENU);
    }

    // ===== USER LIST ACTIONS =====

    // Кликает по кнопке Add — открывает форму создания нового пользователя
    @Step("Click 'Add' button to open user creation form")
    public void clickAddButton() {
        click(ADD_BUTTON);
    }

    // ===== USER FORM ACTIONS =====

    // Открывает дропдаун выбора роли пользователя
    @Step("Open User Role dropdown")
    public void clickUserRoleDropdown() {
        click(USER_ROLE_DROPDOWN);
    }

    // Выбирает опцию роли по тексту из открытого дропдауна
    @Step("Select User Role: {role}")
    public void selectUserRole(String role) {
        By option = By.xpath(
            String.format("//div[@role='option']//span[text()='%s']", role)
        );
        click(option);
    }

    // Открывает дропдаун выбора статуса пользователя
    @Step("Open Status dropdown")
    public void clickStatusDropdown() {
        click(STATUS_DROPDOWN);
    }

    // Выбирает опцию статуса по тексту из открытого дропдауна
    @Step("Select Status: {status}")
    public void selectStatus(String status) {
        By option = By.xpath(
            String.format("//div[@role='option']//span[text()='%s']", status)
        );
        click(option);
    }

    // Вводит имя сотрудника в поле автокомплита
    @Step("Type employee name: {employeeName}")
    public void inputEmployeeName(String employeeName) {
        sendKeys(EMPLOYEE_NAME_INPUT, employeeName);
    }

    // Ожидает появления списка автокомплита и кликает по первому совпадению
    @Step("Select '{employeeName}' from autocomplete dropdown")
    public void selectEmployeeFromDropdown(String employeeName) {
        By option = By.xpath(
            String.format("//div[@role='listbox']//span[contains(text(),'%s')]", employeeName)
        );
        waitForElement(option);
        click(option);
    }

    // Вводит имя пользователя (Username) в соответствующее поле формы
    @Step("Enter username: {username}")
    public void inputUsername(String username) {
        sendKeys(USERNAME_INPUT, username);
    }

    // Вводит пароль в поле Password
    @Step("Enter password")
    public void inputPassword(String password) {
        sendKeys(PASSWORD_INPUT, password);
    }

    // Вводит пароль в поле Confirm Password
    @Step("Confirm password")
    public void inputConfirmPassword(String confirmPassword) {
        sendKeys(CONFIRM_PASSWORD_INPUT, confirmPassword);
    }

    // Кликает по кнопке Save — отправляет форму создания пользователя
    @Step("Click 'Save' button")
    public void clickSaveButton() {
        click(SAVE_BUTTON);
    }

    // ===== ASSERTIONS / STATE CHECKS =====

    // Проверяет что заголовок страницы Admin виден — страница загружена
    public boolean isAdminPageLoaded() {
        return isElementDisplayed(ADMIN_PAGE_TITLE);
    }

    // Проверяет что таблица пользователей отображается на странице
    public boolean isUsersTableDisplayed() {
        return isElementDisplayed(USERS_TABLE);
    }

    // Ожидает появления success toast до 15 секунд — подтверждение сохранения
    public boolean isSuccessMessageDisplayed() {
        try {
            waitForElement(SUCCESS_TOAST);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Ищет строку в таблице где совпадают все четыре поля карточки пользователя
    // employeeName проверяется через contains — имя может отображаться в сокращённом формате
    public boolean isUserPresentInTable(String username, String role, String employeeName, String status) {
        By row = By.xpath(String.format(
            "//div[contains(@class,'oxd-table-body')]//div[@role='row']" +
            "[.//div[normalize-space()='%s']]" +
            "[.//div[normalize-space()='%s']]" +
            "[.//div[contains(normalize-space(),'%s')]]" +
            "[.//div[normalize-space()='%s']]",
            username, role, employeeName, status
        ));
        try {
            waitForElement(row);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Возвращает текущий URL страницы — используется для проверки навигации
    public String getPageUrl() {
        return getCurrentUrl();
    }
}
