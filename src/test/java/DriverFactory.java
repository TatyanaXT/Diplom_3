import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class DriverFactory {
    public static WebDriver create(String browser) {
        WebDriver driver;
        if ("yandex".equalsIgnoreCase(browser)) {
            String yandexPath = "C:/Users/tanya/AppData/Local/Yandex/YandexBrowser/Application/browser.exe";
            ChromeOptions options = new ChromeOptions();
            options.setBinary(yandexPath);
            driver = new ChromeDriver(options);
        } else {
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }
}

