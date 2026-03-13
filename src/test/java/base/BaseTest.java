package base;

import constants.Urls;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;

    @Before
    public void setUp() {
        driver = createDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

        openBaseUrl();
    }

    private WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome").toLowerCase();
        ChromeOptions options = new ChromeOptions();

        // Для стабильного старта Yandex Browser в тестовом окружении.
        // Без этих аргументов браузер может зависать на data
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-background-networking");
        options.addArguments("--disable-background-timer-throttling");
        options.addArguments("--disable-renderer-backgrounding");
        options.addArguments("--disable-backgrounding-occluded-windows");
        options.addArguments("--remote-allow-origins=*");

        if ("yandex".equals(browser)) {
            String yandexBinary = System.getProperty("user.home")
                    + "\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";

            if (!new File(yandexBinary).exists()) {
                throw new IllegalStateException("Yandex Browser не найден: " + yandexBinary);
            }

            options.setBinary(yandexBinary);

            WebDriverManager.chromedriver()
                    .driverVersion("142.0.7444.61")
                    .setup();

            System.out.println("Запуск Yandex: " + yandexBinary);
        } else {
            WebDriverManager.chromedriver().setup();
        }

        return new ChromeDriver(options);
    }

    private void openBaseUrl() {
        int attempts = 0;

        while (attempts < 3) {
            try {
                driver.get(Urls.BASE_URL);

                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
                wait.until(d ->
                        !d.getCurrentUrl().startsWith("data:")
                                && !d.getCurrentUrl().equals("about:blank")
                );

                wait.until(d -> ((JavascriptExecutor) d)
                        .executeScript("return document.readyState")
                        .equals("complete"));

                return;
            } catch (TimeoutException e) {
                attempts++;
                System.out.println("Не удалось открыть base url, попытка: " + attempts);
            }
        }

        throw new IllegalStateException("Не удалось открыть страницу: " + Urls.BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}