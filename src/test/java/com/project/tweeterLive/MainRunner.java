package com.project.tweeterLive;

import java.util.ArrayList;
import java.util.List;

public class MainRunner {
	public static void main(String[] args) throws Exception {
		TwitterService service = new TwitterService(); 
		// Step 1: Fetch real tweets 
		List<String> rawTweets = service.fetchTweets(5000); 
		List<Tweet> processedTweets = new ArrayList<>(); 
		int id = 1; 
		int pos = 0, neg = 0, neu = 0;
		for (String t : rawTweets) 
		{ 
			String clean = TextCleaner.clean(t); 
			String sentiment = SentimentService.analyze(clean);
			processedTweets.add(new Tweet(id++, t, sentiment)); 
			if (sentiment.equals("Positive")) pos++;
			else if (sentiment.equals("Negative")) neg++; 
			else neu++; } 
		// Step 2: Print Summary 
		System.out.println("\n===== FINAL RESULT ====="); 
		System.out.println("Total Tweets: " + rawTweets.size()); 
		System.out.println("Positive: " + pos); 
		System.out.println("Negative: " + neg); 
		System.out.println("Neutral: " + neu); 
		
		// Step 3: Show UI 
		TwitterUI.show(processedTweets); 
		}
	}


