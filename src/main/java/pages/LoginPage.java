package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {

    // Заголовок страницы авторизации
    private final By loginPageTitle = By.xpath("//h2[normalize-space()='Вход']");

    // Поле Email
    private final By fieldEmail = By.xpath("//label[normalize-space()='Email']/following-sibling::input");

    // Поле Пароль
    private final By fieldPassword = By.xpath("//label[normalize-space()='Пароль']/following-sibling::input");

    // Кнопка "Войти"
    private final By loginButton = By.xpath("//button[normalize-space()='Войти']");

    // Ссылка "Зарегистрироваться"
    private final By registerLink = By.cssSelector("a[href='/register']");

    // Ссылка "Восстановить пароль"
    private final By forgotPasswordLink = By.cssSelector("a[href*='forgot-password']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться загрузки страницы авторизации")
    public void waitForLoadLoginPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginPageTitle));
    }
    @Step("Проверить, что страница авторизации открыта")
    public boolean isLoginPageOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(loginPageTitle)).isDisplayed();
    }

    @Step("Заполнение поля Email")
    public void enterEmail(String email) {
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(fieldEmail));
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    @Step("Заполнение поля Пароль")
    public void enterPassword(String password) {
        WebElement passwordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(fieldPassword));
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    @Step("Нажать кнопку Войти")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Нажать на ссылку Восстановить пароль")
    public void clickForgotPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgotPasswordLink)).click();
    }

    @Step("Нажать на ссылку Зарегистрироваться")
    public void clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    @Step("Выполнить вход с email и паролем")
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }
}