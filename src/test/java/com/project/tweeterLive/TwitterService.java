package com.project.tweeterLive;

import java.util.ArrayList;
import java.util.List;

import javax.management.Query;

import twitter4j.QueryResult;
import twitter4j.Status;
import twitter4j.Twitter;
import twitter4j.TwitterFactory;
import twitter4j.conf.ConfigurationBuilder;

public class TwitterService {
	
	public List<String> fetchTweets(int maxTweets) throws Exception 
	{ 
		ConfigurationBuilder cb = TwitterConfig.getConfig();
		Twitter twitter = new TwitterFactory(cb.build()).getInstance(); 
		List<String> tweets = new ArrayList<>(); 
		Query query = new Query("#IndiaElection OR #Politics"); 
		query.value(100);
		//query.setCount(100); 
		while (tweets.size() < maxTweets) 
		{ 
			QueryResult result = twitter.search(query); 
			for 
			(
					Status status : result.getTweets()) 
			{ 
				tweets.add(status.getText()); 
				if (tweets.size() >= maxTweets) 
					break; } query = result.nextQuery();
					if (query == null) 
						break; 
					} 
		System.out.println("Real Tweets Collected: " + tweets.size()); 
		return tweets; 
		}

}
