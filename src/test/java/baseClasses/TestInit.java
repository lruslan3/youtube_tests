package baseСlasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;

public class TestInit {

    protected static WebDriver driver;

    @BeforeMethod
    public void openBrowser() {
        driver = new ChromeDriver();
        maximizeWindow();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    public static void maximizeWindow() {
        driver.manage().window().maximize();
    }

    protected HomePage openYouTube() {
        HomePage homePage = new HomePage(driver);
        homePage.openBaseUrl();
        return homePage;
    }

}
