package oldTests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class SortableDataTablesTest {

    @Test
    public void checkSortableDataTables() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");

        System.setProperty("webdriver.chrome.driver", "src/test/resources/chromedriver.exe");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/tables");

        // Проверка первой таблицы
        Assert.assertEquals(driver.findElement(By.xpath("//table[1]//tr[1]//td[1]")).getText(), "Smith");
        Assert.assertEquals(driver.findElement(By.xpath("//table[1]//tr[1]//td[2]")).getText(), "John");
        Assert.assertEquals(driver.findElement(By.xpath("//table[1]//tr[2]//td[3]")).getText(), "fbach@yahoo.com");
        Assert.assertEquals(driver.findElement(By.xpath("//table[1]//tr[3]//td[4]")).getText(), "$100.00");
        Assert.assertEquals(driver.findElement(By.xpath("//table[1]//tr[4]//td[5]")).getText(), "http://www.timconway.com");

        // Проверка второй таблицы
        Assert.assertEquals(driver.findElement(By.xpath("//table[2]//tr[1]//td[1]")).getText(), "Smith");
        Assert.assertEquals(driver.findElement(By.xpath("//table[2]//tr[2]//td[2]")).getText(), "Frank");
        Assert.assertEquals(driver.findElement(By.xpath("//table[2]//tr[3]//td[3]")).getText(), "jdoe@hotmail.com");
        Assert.assertEquals(driver.findElement(By.xpath("//table[2]//tr[4]//td[4]")).getText(), "$50.00");

        driver.quit();
    }
}