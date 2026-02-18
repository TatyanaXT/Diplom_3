import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Properties;

public abstract class BaseTest {

    protected static WebDriver driver;
    private Properties config;

    public static final String BASE_URI = "https://stellarburgers.education-services.ru";

    private void loadConfig() {
        if (config != null) {
            return;
        }
        config = new Properties();
        Path projectDir = Paths.get(System.getProperty("user.dir"));
        Path configPath = projectDir.resolve("config.properties");

        try (FileInputStream fis = new FileInputStream(configPath.toFile())) {
            config.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Не удалось прочитать config.properties: " + configPath, e);
        }
    }

    private WebDriver createDriver() {
        loadConfig();

        String browser = config.getProperty("browser", "chrome").toLowerCase();

        if (browser.equals("yandex")) {
            Path projectDir = Paths.get(System.getProperty("user.dir"));
            Path yandexDriverPath = projectDir.resolve("drivers").resolve("yandexdriver.exe");
            System.setProperty("webdriver.chrome.driver", yandexDriverPath.toString());
            ChromeOptions options = new ChromeOptions();
            String yaBinary = config.getProperty("yandex.binary");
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
        driver.get(BASE_URI);
    }

    @AfterEach
    @DisplayName("Закрытие браузера")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
