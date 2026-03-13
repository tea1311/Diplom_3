package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import pages.HomePage;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу Соусы")
    @Description("Проверка перехода к разделу Соусы")
    public void shouldOpenSaucesTab() {

        HomePage homePage = new HomePage(driver);
        homePage.waitForLoadHomePage();

        // переход на вкладку Соусы
        homePage.clickSaucesTab();

        // проверка активной вкладки
        assertTrue(homePage.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу Начинки")
    @Description("Проверка перехода к разделу Начинки")
    public void shouldOpenFillingsTab() {

        HomePage homePage = new HomePage(driver);
        homePage.waitForLoadHomePage();

        // переход на вкладку Начинки
        homePage.clickFillingsTab();

        // проверка активной вкладки
        assertTrue(homePage.isFillingsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу Булки")
    @Description("Проверка перехода к разделу Булки")
    public void shouldOpenBunsTab() {

        HomePage homePage = new HomePage(driver);
        homePage.waitForLoadHomePage();

        // сначала перейти в Соусы
        homePage.clickSaucesTab();

        // затем обратно в Булки
        homePage.clickBunsTab();

        // проверка активной вкладки
        assertTrue(homePage.isBunsTabActive());
    }
}