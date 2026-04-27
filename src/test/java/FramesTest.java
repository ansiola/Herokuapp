import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class FramesTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/frames");
    }

    @Test
    public void testIFrameText() {
        driver.findElement(By.linkText("iFrame")).click();
        driver.switchTo().frame("mce_0_ifr");

        try {
            // Ждем появления body с таймаутом 10 секунд
            WebElement bodyElement = wait.withTimeout(Duration.ofSeconds(10))
                    .until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

            String actualText = bodyElement.getText().trim();
            System.out.println("Текст внутри iFrame: '" + actualText + "'");

            Assert.assertEquals(actualText, "Your content goes here.",
                    "Текст в iFrame не соответствует ожидаемому");

        } catch (TimeoutException e) {
            System.err.println("Ошибка: Элемент body не найден в течение 10 секунд!");
            driver.quit(); //  закрываем браузер
            Assert.fail("Тест провалился: не удалось получить текст из iFrame");
        }

        driver.switchTo().defaultContent();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        System.out.println("Закрытие браузера");

        if (driver != null) {
            try {
                driver.quit();
                System.out.println("Браузер успешно закрыт");
            } catch (Exception e) {
                System.err.println("Ошибка при закрытии браузера: " + e.getMessage());
            }
        }
    }
}