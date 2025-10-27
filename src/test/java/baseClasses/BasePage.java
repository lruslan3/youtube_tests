package baseСlasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static utills.UrlsReader.getProperty;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // ==================== Window Management ====================
    // Managing browser window (maximize, resize, etc.)
    public BasePage maximizeWindow() {
        driver.manage().window().maximize();
        return this;
    }

    // ==================== Navigation ====================
    // Opening URLs and navigating between pages
    public void openUrl(String url) {
        driver.get(url);
    }

    public BasePage openBaseUrl() {
        openUrl(getProperty("base.url"));
        return this;
    }

    public String getTitle() {
        return driver.getTitle();
    }

    // ==================== Element Finding ====================
    // Finding single or multiple elements with waiters
    protected WebElement findElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected List<WebElement> findElements(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return driver.findElements(locator);
    }

    // ==================== Click Actions ====================
    // Clicking on elements with different strategies
    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    protected void clickByIndex(By locator, int index) {
        findElements(locator).get(index).click();
    }

    // ==================== Scroll Actions ====================
    // Scrolling to make elements visible
    protected void scrollToElement(WebElement element) {
        new Actions(driver)
            .scrollToElement(element)
            .perform();
    }

    // ==================== Text Operations ====================
    // Getting text from elements
    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    public <T extends Enum<T> & TextEnum> String getText(T textEnum) {
        return textEnum.getText();
    }

    // ==================== Input Operations ====================
    // Sending text to input fields
    protected void sendKeys(By locator, String text) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }

    protected void sendKeys(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    // ==================== Assertions ====================
    // Asserting page title matches expected value
    protected BasePage assertTitle(String expectedTitle) {
        assertEquals(getTitle(), expectedTitle);
        return this;
    }

    // ==================== Interfaces ====================
    // Helper interfaces for enum text handling
    public interface TextEnum {
        String getText();
    }

}
