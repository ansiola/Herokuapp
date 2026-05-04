package oldTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class NotificationMessagesTest {

    @Test
    public void checkNotificationMessages() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/notification_message_rendered");

        // Кликаем на кнопку
        driver.findElement(By.linkText("Click here")).click();

        // Получаем текст нотификации (тест может упасть, если элемент не появился)
        String notificationText = driver.findElement(By.id("flash")).getText().replace("×", "").trim();

        // Проверяем соответствие текста
        boolean isValid = notificationText.equals("Action successful") ||
                notificationText.equals("Action unsuccesful, please try again");

        Assert.assertTrue(isValid, "Текст нотификации не соответствует ожидаемому. Получено: " + notificationText);

        driver.quit();
    }
}