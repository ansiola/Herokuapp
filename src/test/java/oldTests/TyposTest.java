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

public class TyposTest {

    @Test
    public void checkTypos() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/typos");

        // Находим все параграфы
        List<WebElement> paragraphs = driver.findElements(By.tagName("p"));

        // Проверяем первый параграф
        Assert.assertEquals(paragraphs.get(0).getText(),
                "This example demonstrates a typo being introduced. It does it randomly on each page load.");

        // Проверяем второй параграф - должен содержать апостроф, а не запятую
        String text = paragraphs.get(1).getText();

        // Проверяем, что слово "won't" написано правильно (с апострофом, а не с запятой)
        Assert.assertTrue(text.contains("won't"),
                "Текст должен содержать 'won't' с апострофом. Обнаружена опечатка: " + text);

        // Проверяем, что нет опечатки "won,t"
        Assert.assertFalse(text.contains("won,t"),
                "Текст не должен содержать опечатку 'won,t' (запятая вместо апострофа). Фактический текст: " + text);

        // Полная проверка текста
        Assert.assertEquals(text, "Sometimes you'll see a typo, other times you won't.",
                "Текст второго параграфа содержит орфографическую ошибку. Ожидалось: 'Sometimes you'll see a typo, other times you won't.', Получено: " + text);

        driver.quit();
    }
}