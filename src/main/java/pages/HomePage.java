package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    // заголовок главной страницы
    private final By constructorTitle =
            By.xpath("//h1[contains(text(),'Соберите бургер')]");

    // кнопка "Личный кабинет"
    private final By personalAccountButton =
            By.cssSelector("a[href='/account']");

    // кнопка "Войти в аккаунт"
    private final By loginButton =
            By.xpath("//button[normalize-space()='Войти в аккаунт']");

    // вкладки конструктора
    private final By bunsTab =
            By.xpath("//span[normalize-space()='Булки']/parent::div");

    private final By saucesTab =
            By.xpath("//span[normalize-space()='Соусы']/parent::div");

    private final By fillingsTab =
            By.xpath("//span[normalize-space()='Начинки']/parent::div");

    // активные вкладки (когда выбрана)
    private final By activeBunsTab =
            By.xpath("//div[contains(@class,'tab_tab_type_current')]/span[normalize-space()='Булки']");

    private final By activeSaucesTab =
            By.xpath("//div[contains(@class,'tab_tab_type_current')]/span[normalize-space()='Соусы']");

    private final By activeFillingsTab =
            By.xpath("//div[contains(@class,'tab_tab_type_current')]/span[normalize-space()='Начинки']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Дождаться загрузки главной страницы")
    public void waitForLoadHomePage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(constructorTitle));
    }

    @Step("Проверить, что главная страница открыта")
    public boolean isHomePageOpened() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(constructorTitle)).isDisplayed();
    }


    @Step("Нажать на кнопку Личный кабинет")
    public void clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
    }

    @Step("Нажать на кнопку Войти в аккаунт")
    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Перейти на вкладку Булки")
    public void clickBunsTab() {
        clickTab(bunsTab);
    }

    @Step("Перейти на вкладку Соусы")
    public void clickSaucesTab() {
        clickTab(saucesTab);
    }

    @Step("Перейти на вкладку Начинки")
    public void clickFillingsTab() {
        clickTab(fillingsTab);
    }

    private void clickTab(By tabLocator) {
        WebElement tab = wait.until(ExpectedConditions.elementToBeClickable(tabLocator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", tab
        );
        tab.click();
    }

    @Step("Проверить, что вкладка Булки активна")
    public boolean isBunsTabActive() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeBunsTab)).isDisplayed();
    }

    @Step("Проверить, что вкладка Соусы активна")
    public boolean isSaucesTabActive() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeSaucesTab)).isDisplayed();
    }

    @Step("Проверить, что вкладка Начинки активна")
    public boolean isFillingsTabActive() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(activeFillingsTab)).isDisplayed();
    }
}