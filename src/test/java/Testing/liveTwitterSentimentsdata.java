package Testing;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class liveTwitterSentimentsdata {

	private static String[][] sentimentData = new String[10][2];

    public static void main(String[] args) {
        // 1. Setup Browser for Indian Context
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--lang=en-IN"); // Localization for India
        
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            // 2. Navigate to Live Election Search
            String hashtag = "%23IndianElections2026";
            driver.get("https://x.com/search?q=" + hashtag + "&f=live");

            // 3. Wait for Tweets to Render
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//article[@data-testid='tweet']")));

            // 4. Extract and Store in Array
            List<WebElement> tweetElements = driver.findElements(By.xpath("//div[@data-testid='tweetText']"));
            
            int count = 0;
            for (WebElement element : tweetElements) {
                if (count >= 10) break; // Limit to array size

                String rawText = element.getText().replace("\n", " ");
                
                // Perform Sentiment Analysis
                String sentiment = analyzeSentiment(rawText);

                // Store in 2D Array
                sentimentData[count][0] = rawText;
                sentimentData[count][1] = sentiment;
                
                count++;
            }

            // 5. Display the Array Output
            printResults(count);

        } catch (Exception e) {
            System.err.println("Scraping Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    /**
     * Baseline Sentiment Logic for Indian Context.
     * Checks for English and Hinglish (transliterated Hindi) keywords.
     */
    public static String analyzeSentiment(String text) {
        String input = text.toLowerCase();
        
        // Positive Keywords (English & Hinglish)
        if (input.contains("win") || input.contains("jeet") || input.contains("vikas") || input.contains("progress")) {
            return "POSITIVE";
        } 
        // Negative Keywords (English & Hinglish)
        else if (input.contains("loss") || input.contains("haar") || input.contains("fail") || input.contains("dhoka")) {
            return "NEGATIVE";
        } 
        return "NEUTRAL"; 
    }

    public static void printResults(int count) {
        System.out.println("\n" + "=".repeat(100));
        System.out.printf("%-85s | %-10s\n", "LIVE TWEET CONTENT", "SENTIMENT");
        System.out.println("-".repeat(100));
        
        for (int i = 0; i < count; i++) {
            String displayContent = sentimentData[i][0].length() > 80 ? 
                                   sentimentData[i][0].substring(0, 80) + "..." : sentimentData[i][0];
            System.out.printf("%-85s | %-10s\n", displayContent, sentimentData[i][1]);
        } 
    } 
}
