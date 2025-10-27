package pages;

import baseСlasses.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import static org.testng.Assert.assertTrue;

public class ResultsPage extends BasePage {
    
    private final By videoList = By.xpath("//ytd-video-renderer//a[@id='video-title']");
    private final By uniqueElement = By.id("filter-button");

    public ResultsPage(WebDriver driver) {
        super(driver);
    }

    public ResultsPage clickOnVideoNumber(int videoNumber) {
        int index = videoNumber - 1;
        List<WebElement> videos = findElements(videoList);
        WebElement targetVideo = videos.get(index);
        
        scrollToElement(targetVideo);
        click(targetVideo);
        
        return this;
    }

    public ResultsPage assertResultsPageVisible() {
        WebElement element = findElement(uniqueElement);
        assertTrue(element.isDisplayed());
        return this;
    }

}
