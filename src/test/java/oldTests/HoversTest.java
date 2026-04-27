package oldTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class HoversTest {

    @Test
    public void checkHovers() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/hovers");

        Actions actions = new Actions(driver);

        // Проверяем 3 профиля
        for (int i = 1; i <= 3; i++) {
            // Наведение на профиль
            WebElement avatar = driver.findElement(By.xpath("//div[@class='figure'][" + i + "]"));
            actions.moveToElement(avatar).perform();

            // Проверка имени
            String name = driver.findElement(By.xpath("//div[@class='figure'][" + i + "]//h5")).getText();
            Assert.assertEquals(name, "name: user" + i);

            // Клик по ссылке и проверка 404
            driver.findElement(By.xpath("//div[@class='figure'][" + i + "]//a")).click();
            Assert.assertFalse(driver.getCurrentUrl().contains("404"));
            Assert.assertFalse(driver.getPageSource().contains("404"));

            // Возврат назад для следующего профиля
            if (i < 3) driver.navigate().back();
        }

        driver.quit();
    }
}

