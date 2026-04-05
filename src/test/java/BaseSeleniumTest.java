import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseSeleniumTest {
    protected WebDriver driver;
    // Значение можно передавать через системную переменную
    private final String browser = System.getProperty("browser", "chrome").toLowerCase();

    @BeforeEach
    public void setUp() {
        switch (browser) {
            case "chrome":
                driver = new ChromeDriver();
                break;
            case "firefox":
                driver = new FirefoxDriver();
                break;
            default:
                // Выбрасываем исключение, если браузер не опознан
                throw new IllegalArgumentException("Ошибка: Браузер '" + browser + "' не поддерживается. Используйте 'chrome' или 'firefox'.");
        }

        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}