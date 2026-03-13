package tests;

import api.UserClient;
import base.BaseTest;
import data.TestData;
import data.TestUser;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SignUpPage;

import static org.junit.Assert.assertTrue;

public class RegistrationTest extends BaseTest {
    private final UserClient userClient = new UserClient();
    private String accessToken;

    @After
    public void deleteUserAfterTest() {
        if (accessToken != null && !accessToken.isEmpty()) {
            userClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка успешной регистрации пользователя")
    public void shouldRegisterSuccessfully() {

        // создание тестового пользователя
        TestUser user = TestData.generateUser();

        //инициализация Page Object
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);

        // переход на страницу регистрации
        homePage.clickLoginButton();
        loginPage.waitForLoadLoginPage();
        loginPage.clickRegisterLink();

        // заполнение формы регистрации
        signUpPage.waitForLoadSignUpPage();
        signUpPage.register(user.getName(), user.getEmail(), user.getPassword());

        // проверка перехода на страницу входа
        assertTrue(loginPage.isLoginPageOpened());

        // получение токена для удаления пользователя
        accessToken = userClient.loginUser(user)
                .then()
                .extract()
                .path("accessToken");
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем короче 6 символов")
    @Description("Проверка ошибки при регистрации с паролем короче 6 символов")
    public void shouldErrorForInvalidPassword() {
        // создание тестового пользователя c некорректным паролем
        TestUser user = TestData.generateUserWithInvalidPassword();

        //инициализация Page Object
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);
        SignUpPage signUpPage = new SignUpPage(driver);

        // переход на страницу регистрации
        homePage.clickLoginButton();
        loginPage.waitForLoadLoginPage();
        loginPage.clickRegisterLink();

        // заполнение формы регистрации
        signUpPage.waitForLoadSignUpPage();
        signUpPage.register(user.getName(), user.getEmail(), user.getPassword());

        // проверка текста ошибки
        Assert.assertEquals(
                "Некорректный пароль",
                signUpPage.getErrorPasswordMessage()
        );
    }
}
