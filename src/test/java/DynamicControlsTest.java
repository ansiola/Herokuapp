import org.openqa.selenium.By;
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

public class DynamicControlsTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
    }

    @Test
    public void testDynamicControls() {
        // 1. Нажать на кнопку Remove около чекбокса
        WebElement removeButton = driver.findElement(By.xpath("//button[text()='Remove']"));
        removeButton.click();

        // 2. Дождаться надписи "It's gone!"
        WebElement goneMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        Assert.assertTrue(goneMessage.getText().contains("It's gone!"),
                "Не появилась надпись 'It's gone!'");

        // 3. Проверить, что чекбокса нет
        boolean checkboxExists = driver.findElements(By.xpath("//input[@type='checkbox']")).size() > 0;
        Assert.assertFalse(checkboxExists, "Чекбокс всё ещё присутствует на странице");

        // 4. Найти инпут и проверить, что он disabled
        WebElement inputField = driver.findElement(By.xpath("//input[@type='text']"));
        Assert.assertFalse(inputField.isEnabled(), "Инпут должен быть disabled");

        // 5. Нажать на кнопку Enable
        WebElement enableButton = driver.findElement(By.xpath("//button[text()='Enable']"));
        enableButton.click();

        // 6. Дождаться надписи "It's enabled!"
        WebElement enabledMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("message")));
        Assert.assertTrue(enabledMessage.getText().contains("It's enabled!"),
                "Не появилась надпись 'It's enabled!'");

        // 7. Проверить, что инпут enabled
        inputField = driver.findElement(By.xpath("//input[@type='text']"));
        Assert.assertTrue(inputField.isEnabled(), "Инпут должен быть enabled");

        System.out.println("Все проверки успешно пройдены!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}