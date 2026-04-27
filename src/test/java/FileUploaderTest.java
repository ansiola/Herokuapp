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

import java.io.File;
import java.time.Duration;

public class FileUploaderTest {
    WebDriver driver;
    WebDriverWait wait;

    // Используем существующий README.md из корня проекта
    private static final String README_FILE_PATH = System.getProperty("user.dir") + "/README.md";
    private static final String README_FILE_NAME = "README.md";

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/upload");
    }

    @Test
    public void testUploadReadmeFile() {
        // Проверяем, существует ли файл README.md
        File readmeFile = new File(README_FILE_PATH);
        Assert.assertTrue(readmeFile.exists(),
                "Файл README.md не найден по пути: " + README_FILE_PATH);

        System.out.println("Найден файл README.md: " + readmeFile.length() + " байт");

        // Находим элемент input для загрузки файла
        WebElement fileInput = driver.findElement(By.id("file-upload"));

        // Загружаем README.md
        fileInput.sendKeys(readmeFile.getAbsolutePath());
        System.out.println("Файл выбран: " + README_FILE_NAME);

        // Нажимаем кнопку Upload
        WebElement uploadButton = driver.findElement(By.id("file-submit"));
        uploadButton.click();
        System.out.println("Кнопка Upload нажата");

        // Ожидаем появления имени загруженного файла на странице
        WebElement uploadedFileName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("uploaded-files"))
        );

        // Получаем имя загруженного файла со страницы
        String actualFileName = uploadedFileName.getText();
        System.out.println("Имя файла на странице: " + actualFileName);

        // Проверяем, что имя файла на странице совпадает с README.md
        Assert.assertEquals(actualFileName, README_FILE_NAME,
                "Имя файла на странице не соответствует README.md");

        // Дополнительная проверка: файл действительно загружен
        WebElement uploadedContent = driver.findElement(By.xpath("//div[@class='example']/h3"));
        Assert.assertTrue(uploadedContent.getText().contains("File Uploaded!"),
                "Сообщение об успешной загрузке не появилось");

        System.out.println("✓ README.md успешно загружен и проверен!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}