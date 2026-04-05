package com.project.tweeter;

import java.util.List;

public class MainRunner {
	public static void main(String[] args) { // Step 1: Create object using parent reference
		BaseFetcherClass fetcher = new TwitterFetcher();
		// Step 2: Fetch data
		List<String> tweets = fetcher.fetchData();
		// Step 3: Sentiment Count
		int pos = 0, neg = 0, neu = 0;
		for (String tweet : tweets) {
			String clean = TextCleaner.clean(tweet);
			String sentiment = SentimentAnalyzer.analyze(clean);
			if (sentiment.equals("Positive"))
				pos++;
			else if (sentiment.equals("Negative"))
				neg++;
			else
				neu++;
		}
		// Step 4: Print Result
		System.out.println("\nSentiment Summary:");
		System.out.println("Positive: " + pos);
		System.out.println("Negative: " + neg);
		System.out.println("Neutral: " + neu);

		// Step 5: Display UI
		TwitterUI.showUI(tweets);
	}
}
