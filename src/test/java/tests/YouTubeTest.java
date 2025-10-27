package tests;

import baseСlasses.TestInit;
import org.testng.annotations.Test;
import pages.ChannelPage;
import pages.HomePage;
import pages.ResultsPage;
import pages.VideoPage;
import static enums.YouTubeTestTexts.*;
import static utills.RandomValue.generateRandomDigits;

public class YouTubeTest extends TestInit {

    @Test
    public void testSearchAndClickSecondVideo() {
        HomePage homePage = openYouTube()
            .assertTitle(HOME_PAGE_YOUTUBE_TITLE.getText())
            .enterSearchQuery(generateRandomDigits())
            .clickSearchButton();
        
        ResultsPage resultsPage = new ResultsPage(driver);
        resultsPage
            .assertResultsPageVisible()
            .clickOnVideoNumber(2);
        
        VideoPage videoPage = new VideoPage(driver);
        videoPage
            .assertVideoPageVisible();
    }

    @Test
    public void testSearchAndSubscribeToChannel() {
        HomePage homePage = openYouTube()
            .assertTitle(HOME_PAGE_YOUTUBE_TITLE.getText())
            .enterSearchQuery(generateRandomDigits())
            .clickSearchButton();
        
        ResultsPage resultsPage = new ResultsPage(driver);
        resultsPage.assertResultsPageVisible();
        
        resultsPage
            .clickOnVideoNumber(4);
        
        VideoPage videoPage = new VideoPage(driver);
        videoPage
            .assertVideoPageVisible()
            .clickOnAuthorAvatar();
        
        ChannelPage channelPage = new ChannelPage(driver);
        channelPage
            .clickOnSubscribe()
            .assertModalWindowDisplayed()
            .assertSignInButtonText(CHANNEL_PAGE_MODAL_SIGN_IN_BUTTON.getAllTexts());
    }
}
