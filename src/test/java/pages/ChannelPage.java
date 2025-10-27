package pages;

import baseСlasses.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.testng.Assert.assertTrue;

public class ChannelPage extends BasePage {
    
    private final By subscribeButton = By.xpath("//div[text()='Підписатися' or text()='Subscribe' or text()='Подписаться']/parent::button");
    private final By modalWindow = By.cssSelector("ytd-modal-with-title-and-button-renderer[modal=\"true\"]");
    private final By signInButton = By.cssSelector("ytd-modal-with-title-and-button-renderer a.yt-spec-button-shape-next--filled");

    public ChannelPage(WebDriver driver) {
        super(driver);
    }

    public ChannelPage clickOnSubscribe() {
        click(subscribeButton);
        return this;
    }

    public ChannelPage clickSignInButton() {
        click(signInButton);
        return this;
    }

    public String getTextSignInButton() {
        return getText(signInButton);
    }

    public ChannelPage assertModalWindowDisplayed() {
        WebElement modal = findElement(modalWindow);
        assertTrue(modal.isDisplayed());
        return this;
    }

    public ChannelPage assertSignInButtonText(String... expectedTexts) {
        String actualText = getText(signInButton);
        
        boolean found = java.util.Arrays.asList(expectedTexts).contains(actualText);
        
        assertTrue(found, "Expected button text to match one of: " + String.join(", ", expectedTexts) + ", but was: " + actualText);
        return this;
    }
}