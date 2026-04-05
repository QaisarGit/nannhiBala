package LiveTweeterSentimentsPack;

import java.util.List;

public class MainRunner {
	public static void main(String[] args) 
	{ 
		System.out.println("Application Started...\n");
		BaseFetcher fetcher = new LiveTwitterFetcher(); 
		// Step 1: Fetch live tweets 
		List<String> tweets = fetcher.fetchLiveTweets();
		int pos = 0, neg = 0, neu = 0; 
		
		// Step 2: Sentiment Analysis 
		
		for (String tweet : tweets)  
		{
			String sentiment = SentimentAnalyzer.analyze(tweet); 
		if (sentiment.equals("Positive")) pos++; 
		else if (sentiment.equals("Negative")) neg++; 
		else neu++; } 
		// Step 3: Output
		System.out.println("\n===== FINAL RESULT ====="); 
		System.out.println("Total Tweets: " + tweets.size()); 
		System.out.println("Positive: " + pos); 
		System.out.println("Negative: " + neg); 
		System.out.println("Neutral: " + neu); 
		// Step 4: Show UI  
		TwitterUI.showUI(tweets);  
		}
		
	}


