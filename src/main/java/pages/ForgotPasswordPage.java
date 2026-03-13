package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ForgotPasswordPage extends BasePage {

    // Заголовок страницы восстановления пароля
    private final By title = By.xpath("//h2[normalize-space()='Восстановление пароля']");

    // Ссылка "Войти"
    private final By loginLink = By.cssSelector("a[href='/login']");

    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    // Дождаться загрузки страницы восстановления пароля
    @Step("Дождаться загрузки страницы восстановления пароля")
    public void waitForLoadForgotPasswordPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(title));
    }

    // Клик на ссылку "Войти"
    @Step("Нажать на ссылку Войти")
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }
}