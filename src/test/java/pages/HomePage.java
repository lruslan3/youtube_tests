package pages;

import baseСlasses.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    private final By inputField = By.xpath("//input[@name='search_query']");
    private final By searchButton = By.xpath("//button[@aria-label='Search'] | //button[@aria-label='Пошук']");

    public HomePage enterSearchQuery(String query) {
        sendKeys(inputField, query);
        return this;
    }

    public HomePage clickSearchButton() {
        click(searchButton);
        return this;
    }

    public HomePage assertTitle(String expectedTitle) {
        super.assertTitle(expectedTitle);
        return this;
    }

}
