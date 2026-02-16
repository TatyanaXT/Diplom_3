import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public abstract class BaseTest {

    protected static WebDriver driver;

    private WebDriver createDriver() {
        String browser = "chrome";
        //String browser = "yandex";

        if (browser.equals("yandex")) {
            System.setProperty("webdriver.chrome.driver", "D:/05_JavaYa/Final_Project_Tatyana_Pautova_55/Diplom_3/drivers/yandexdriver.exe");
            String yaPath = "C:/Users/tanya/AppData/Local/Yandex/YandexBrowser/Application/browser.exe";
            ChromeOptions options = new ChromeOptions();
            options.setBinary(yaPath);
            driver = new ChromeDriver(options);
        } else {
            driver = new ChromeDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        return driver;
    }

    @BeforeEach
    public void setUp() {
        driver = createDriver();
        driver.get("https://stellarburgers.education-services.ru/");
    }

    @AfterEach
    @DisplayName("Закрытие браузера")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
