package pages;

import baseСlasses.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import static org.testng.Assert.assertNotNull;

public class VideoPage extends BasePage {

    public VideoPage(WebDriver driver) {
        super(driver);
    }

    private final By authorAvatar = By.cssSelector("a.yt-simple-endpoint.ytd-video-owner-renderer");
    private final By channelName = By.xpath("//ytd-channel-name[@id='channel-name']//a");
    private final By videoTitle = By.cssSelector("h1.ytd-watch-metadata yt-formatted-string[title]");

    public VideoPage clickOnAuthorAvatar() {
        click(authorAvatar);
        return this;
    }

    public ChannelPage clickOnChannelName() {
        click(channelName);
        return new ChannelPage(driver);
    }

    public VideoPage assertVideoPageVisible() {
        WebElement titleElement = findElement(videoTitle);
        String title = titleElement.getDomProperty("title");
        assertNotNull(title);
        return this;
    }
}
