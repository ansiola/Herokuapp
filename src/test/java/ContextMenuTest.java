import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class ContextMenuTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testContextMenu() {
        // Открываем страницу
        driver.get("https://the-internet.herokuapp.com/context_menu");

        // Находим элемент для правого клика
        WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("hot-spot")));

        // Выполняем правый клик
        Actions act = new Actions(driver);
        act.moveToElement(element)
                .contextClick()
                .perform();

        // Ожидаем появление алерта
        Alert popup = wait.until(ExpectedConditions.alertIsPresent());

        // Получаем текст алерта и проверяем
        String alertText = popup.getText();
        System.out.println("Текст алерта: " + alertText);

        // Валидация текста алерта с помощью Assert
        Assert.assertEquals(alertText, "You selected a context menu",
                "Текст алерта не соответствует ожидаемому");

        // Закрываем алерт
        popup.accept();

        System.out.println("Тест успешно пройден!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}