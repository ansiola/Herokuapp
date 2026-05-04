package oldTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class CheckboxesTest {

    @Test
    public void checkCheckboxes() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // открываем страницу с чекбоксами по указанному url
        driver.get("https://the-internet.herokuapp.com/checkboxes");

        // Находим все чекбоксы на странице
        List<WebElement> checkboxes = driver.findElements(By.cssSelector("[type='checkbox']"));

        // Проверяем, что первый чекбокс unchecked
        Assert.assertFalse(checkboxes.get(0).isSelected(), "Первый чекбокс должен быть unchecked");

        // Отмечаем первый чекбокс
        checkboxes.get(0).click();

        // Проверяем, что первый чекбокс стал checked
        Assert.assertTrue(checkboxes.get(0).isSelected(), "Первый чекбокс должен быть checked");

        // Проверяем, что второй чекбокс checked
        Assert.assertTrue(checkboxes.get(1).isSelected(), "Второй чекбокс должен быть checked");

        // Снимаем отметку со второго чекбокса (делаем uncheck)
        checkboxes.get(1).click();

        // Проверяем, что второй чекбокс стал unchecked
        Assert.assertFalse(checkboxes.get(1).isSelected(), "Второй чекбокс должен быть unchecked");

        // закрывает браузер
        driver.quit();
    }
}