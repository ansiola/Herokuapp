package oldTests;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class InputsTest {

    @Test
    public void checkInputs() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/inputs");

        // Находим поле ввода по тегу input
        WebElement inputField = driver.findElement(By.tagName("input"));

        // Проверка 1: Ввод цифровых значений
        inputField.clear();
        inputField.sendKeys("123");
        Assert.assertEquals(inputField.getAttribute("value"), "123", "Цифры должны вводиться");

        // Проверка 2: Ввод нецифровых значений (буквы не должны вводиться)
        inputField.clear();
        inputField.sendKeys("abc");
        Assert.assertEquals(inputField.getAttribute("value"), "", "Буквы не должны вводиться");

        // Проверка 3: Использование ARROW_UP
        inputField.clear();
        inputField.sendKeys("5");
        inputField.sendKeys(Keys.ARROW_UP);
        Assert.assertEquals(inputField.getAttribute("value"), "6", "ARROW_UP должен увеличивать значение");

        // Проверка 4: Использование ARROW_DOWN
        inputField.sendKeys(Keys.ARROW_DOWN);
        Assert.assertEquals(inputField.getAttribute("value"), "5", "ARROW_DOWN должен уменьшать значение");

        driver.quit();
    }
}