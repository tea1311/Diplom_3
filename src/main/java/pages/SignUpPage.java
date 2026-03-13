package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SignUpPage extends BasePage {

    // Заголовок страницы регистрации
    private final By title = By.xpath("//h2[normalize-space()='Регистрация']");

    // Поле Имя
    private final By nameInput = By.xpath("//label[normalize-space()='Имя']/following-sibling::input");

    // Поле Email
    private final By emailInput = By.xpath("//label[normalize-space()='Email']/following-sibling::input");

    // Поле Пароль
    private final By passwordInput = By.xpath("//label[normalize-space()='Пароль']/following-sibling::input");

    // Ссылка "Войти"
    private final By loginLink = By.cssSelector("a[href='/login']");

    // Кнопка "Зарегистрироваться"
    private final By registerButton = By.xpath("//button[normalize-space()='Зарегистрироваться']");

    // Ошибка "Некорректный пароль"
    private final By errorPasswordMessage = By.xpath("//p[normalize-space()='Некорректный пароль']");

    public SignUpPage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться загрузки страницы регистрации")
    public void waitForLoadSignUpPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(title));
    }

    @Step("Заполнение поля Имя")
    public void enterName(String name) {
        WebElement inputName = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        inputName.clear();
        inputName.sendKeys(name);
    }

    @Step("Заполнение поля Email")
    public void enterEmail(String email) {
        WebElement inputEmail = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        inputEmail.clear();
        inputEmail.sendKeys(email);
    }

    @Step("Заполнение поля Пароль")
    public void enterPassword(String password) {
        WebElement inputPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        inputPassword.clear();
        inputPassword.sendKeys(password);
    }

    @Step("Нажать на кнопку Зарегистрироваться")
    public void clickRegisterButton() {
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Нажать на ссылку Войти")
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    @Step("Выполнить регистрацию с именем, email и паролем")
    public void register(String name, String email, String password) {
        enterName(name);
        enterEmail(email);
        enterPassword(password);
        clickRegisterButton();
    }

    @Step("Получить текст ошибки пароля")
    public String getErrorPasswordMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorPasswordMessage)).getText();
    }
}