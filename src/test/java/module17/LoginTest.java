package module17;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest {
    WebDriver driver;

    @BeforeTest
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void openLMSWebsite() {
        driver.get("https://lms.edubottechnologies.com/");
        String title = driver.getTitle();
        Assert.assertTrue(title.contains("Edubot"), "Title does not match!");
    }

    @AfterTest
    public void tearDown() {
        driver.quit();
    }
}
