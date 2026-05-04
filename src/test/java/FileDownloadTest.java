import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class FileDownloadTest {

    @Test
    public void testDownload() throws InterruptedException {
        // Указываем путь к моей папке загрузок
        String downloadDir = "C:\\Users\\ansio\\Downloads";

        // Настраиваем Chrome для загрузки в указанную папку
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadDir);
        prefs.put("download.prompt_for_download", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://the-internet.herokuapp.com/download");

            // Получаем имя файла и кликаем
            String fileName = driver.findElement(By.cssSelector(".example a")).getText();
            System.out.println("Загружаем файл: " + fileName);
            driver.findElement(By.cssSelector(".example a")).click();

            // Ждем загрузки (увеличил до 10 секунд для надежности)
            Thread.sleep(10000);

            // Проверяем наличие файла в папке Downloads
            File downloadedFile = new File(downloadDir + "\\" + fileName);

            if (downloadedFile.exists()) {
                System.out.println("✓ Файл успешно скачан: " + downloadedFile.getAbsolutePath());
            } else {
                // Если файл не найден, выводим список файлов в папке
                System.out.println("Файлы в папке " + downloadDir + ":");
                File folder = new File(downloadDir);
                File[] files = folder.listFiles();
                if (files != null) {
                    for (File file : files) {
                        System.out.println(" - " + file.getName());
                    }
                }
            }

            Assert.assertTrue(downloadedFile.exists(), "Файл не скачан: " + fileName);

        } finally {
            driver.quit();
        }
    }
}