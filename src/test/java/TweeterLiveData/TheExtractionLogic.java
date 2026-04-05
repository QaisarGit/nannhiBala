package TweeterLiveData;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TheExtractionLogic {

	
	private WebDriver driver;

    // Locators (Note: Twitter frequently changes XPaths, these may need updates)
    private By searchBox = By.xpath("//input[@aria-label='Search query']");
    private By tweetText = By.xpath("//div[@data-testid='tweetText']");

    public TheExtractionLogic(WebDriver driver) {
        this.driver = driver;
    }

    public void searchHashtag(String hashtag) {
        driver.get("https://x.com/search?q=" + hashtag + "&src=typed_query");
    }

    public void collectLiveTweets(int limit) {
        System.out.println("--- Extracting Social Data for Indian Election Analysis ---");
        List<WebElement> tweets = driver.findElements(tweetText);
        
        int count = 0;
        for (WebElement tweet : tweets) {
            if (count >= limit) break;
            String content = tweet.getText();
            
            // Basic cleaning for Sentiment Analysis
            System.out.println("Tweet " + (count + 1) + ": " + content.replace("\n", " "));
            count++;
        }
	
    }}
