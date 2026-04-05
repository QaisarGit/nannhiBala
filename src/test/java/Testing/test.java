package Testing;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class test {

	public static void main(String[] args) throws InterruptedException {
		// 1. Setup Chrome with Indian Locale
		WebDriverManager.chromedriver().setup();
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--lang=en-IN"); // Critical for "Indian Perspective"

		WebDriver driver = new ChromeDriver(options);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().window().maximize();
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		// js.executeScript("window.scrollBy(0,1500)");

		// Define the Storage Array: [Row Index][0 = Tweet Text, 1 = Sentiment Label]
		String[][] sentimentData = new String[10][2];

		try {
			// 2. Target Live Election Search

			String hashtag = "%23IndianElections2026";
			// driver.get("https://x.com");
			Thread.sleep(5000);
			js.executeScript("window.scrollBy(0,1500)");

			// WebElement login= driver.findElement(By.className("css-1jxf684 r-bcqeeo
			// r-1ttztb7 r-qvutc0 r-poiln3"));
			// WebElement
			// login=driver.findElement(By.xpath("/html/body/div/div/div/div[2]/main/div/div/div[1]/div/div/div[3]/div[4]/a/div/div/span/span"));
			WebElement login = driver.findElement(
					By.xpath("/html/body/div/div/div/div[2]/main/div/div/div[1]/div/div/div[3]/div[4]/a/div"));
			login.click();
			Thread.sleep(3000);

			WebElement user = driver.findElement(By.xpath(
					"/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div/div/div/div[4]/label/div/div[2]/div/input"));
			Thread.sleep(3000);
			user.sendKeys("qaisar.fareed@gmail.com");
			Thread.sleep(3000);

			driver.findElement(By.xpath(
					"/html/body/div/div/div/div[1]/div/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div/div/div/button[2]/div/div/span/span"))
					.click();

			// driver.get("https://x.com/search?q=" + hashtag + "&f=live");

			// Allow time for the "Live" feed to populate
			Thread.sleep(5000);

			// 3. Extraction Logic
			List<WebElement> tweetElements = driver.findElements(By.xpath("//div[@data-testid='tweetText']"));

			int count = 0;
			for (WebElement element : tweetElements) {
				if (count >= 10)
					break; // Limit to array size

				String rawText = element.getText().replace("\n", " ");

				// 4. Basic Sentiment Logic (Replace with your PhD Model/API later)
				String sentiment = analyzeSentiment(rawText);

				// Store in Array
				sentimentData[count][0] = rawText;
				sentimentData[count][1] = sentiment;

				count++;
			}

			// 5. Display Stored Results from Array
			System.out.println("--- STORED SENTIMENT DATA ARRAY ---");
			System.out.printf("%-80s | %-10s\n", "TWEET CONTENT", "SENTIMENT");
			System.out.println("-".repeat(95));

			for (int i = 0; i < count; i++) {
				String shortText = sentimentData[i][0].length() > 75 ? sentimentData[i][0].substring(0, 75) + "..."
						: sentimentData[i][0];
				System.out.printf("%-80s | %-10s\n", shortText, sentimentData[i][1]);
			}

		} catch (Exception e) {
			System.out.println("Error during extraction: " + e.getMessage());
		} finally {
			// driver.quit();
		}
	}

	public static String analyzeSentiment(String text) {
		String input = text.toLowerCase();

		// Positive Keywords (English & Hinglish)
		if (input.contains("jeet") || input.contains("win") || input.contains("vikas") || input.contains("good")) {
			return "POSITIVE";
		}
		// Negative Keywords (English & Hinglish)
		else if (input.contains("haar") || input.contains("loss") || input.contains("fail") || input.contains("bura")) {
			return "NEGATIVE";
		}
		// Default
		else {
			return "NEUTRAL";
		}

	}
}