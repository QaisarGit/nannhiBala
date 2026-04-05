package com.project.tweeter;

import java.util.List;

public class TwitterFetcher extends BaseFetcherClass {

	@Override
	public List<String> fetchData() {
		// Simulating 5000 tweets
		for (int i = 1; i <= 10000; i++) {
			if (i % 2 == 0) {
				tweets.add("Government policies are improving and development is strong " + i);
				tweets.add("amazing"+i);
			} 
			else
				tweets.add("Corruption and unemployment are rising issues " + i);
		}
		System.out.println("Tweets Collected: " + tweets.size());
		return tweets;
	}
}
