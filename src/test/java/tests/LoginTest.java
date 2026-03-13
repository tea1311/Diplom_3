package tests;

import api.UserClient;
import base.BaseTest;
import data.TestData;
import data.TestUser;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import pages.ForgotPasswordPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SignUpPage;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {

    private final UserClient userClient = new UserClient();
    private TestUser user;
    private String accessToken;

    @Before
    public void createUserBeforeTest() {

        // создание тестового пользователя через API
        user = TestData.generateUser();

        // получение токена
        accessToken = userClient.createUser(user)
                .then()
                .extract()
                .path("accessToken");
    }

    @After
    public void deleteUserAfterTest() {

        // удаление пользователя после теста
        if (accessToken != null && !accessToken.isEmpty()) {
            userClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Вход по кнопке Войти в аккаунт на главной странице")
    @Description("Проверка входа по кнопке Войти в аккаунт на главной странице")
    public void shouldLoginFromMainPageButton() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // переход на страницу входа с главной страницы
        homePage.clickLoginButton();
        loginPage.waitForLoadLoginPage();

        // авторизация
        loginPage.login(user.getEmail(), user.getPassword());

        // проверка перехода на главную страницу
        homePage.waitForLoadHomePage();
        assertTrue(homePage.isHomePageOpened());
    }

    @Test
    @DisplayName("Вход через кнопку Личный кабинет")
    @Description("Проверка входа через кнопку Личный кабинет")
    public void shouldLoginFromPersonalAccountButton() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        // переход на страницу входа через кнопку Личный кабинет
        homePage.clickPersonalAccountButton();
        loginPage.waitForLoadLoginPage();

        // авторизация
        loginPage.login(user.getEmail(), user.getPassword());

        // проверка перехода на главную страницу
        homePage.waitForLoadHomePage();
        assertTrue(homePage.isHomePageOpened());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа через кнопку в форме регистрации")
    public void shouldLoginFromRegisterPageLink() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);

        // переход на страницу регистрации
        homePage.clickLoginButton();
        loginPage.waitForLoadLoginPage();
        loginPage.clickRegisterLink();
        signUpPage.waitForLoadSignUpPage();

        // переход на страницу входа из формы регистрации
        signUpPage.clickLoginLink();
        loginPage.waitForLoadLoginPage();

        // авторизация
        loginPage.login(user.getEmail(), user.getPassword());

        // проверка перехода на главную страницу
        homePage.waitForLoadHomePage();
        assertTrue(homePage.isHomePageOpened());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа через кнопку в форме восстановления пароля")
    public void shouldLoginFromForgotPasswordPageLink() {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);

        // переход на страницу восстановления пароля
        homePage.clickLoginButton();
        loginPage.waitForLoadLoginPage();
        assertTrue(loginPage.isLoginPageOpened());
        loginPage.clickForgotPasswordLink();
        forgotPasswordPage.waitForLoadForgotPasswordPage();

        // переход на страницу входа из формы восстановления пароля
        forgotPasswordPage.clickLoginLink();
        loginPage.waitForLoadLoginPage();

        // авторизация
        loginPage.login(user.getEmail(), user.getPassword());

        // проверка перехода на главную страницу
        homePage.waitForLoadHomePage();
        assertTrue(homePage.isHomePageOpened());
    }
}