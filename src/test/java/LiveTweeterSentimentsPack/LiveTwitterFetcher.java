package LiveTweeterSentimentsPack;

import java.util.List;
import java.util.Random;

public class LiveTwitterFetcher extends BaseFetcher {
	private Random random = new Random();

	String[] positiveTweets = { "Government development is improving", "Economic growth is strong",
			"People are happy with policies", "Infrastructure development is great", 
			"ever strong super", "awesome", };
	String[] negativeTweets = { "Corruption is increasing", "Unemployment is a big issue", 
			"Policies are failing",
			"no comments", "Public is unhappy with government" };

	@Override
	public List<String> fetchLiveTweets() {
		tweets.clear();
		System.out.println(" Live Tweet Streaming Started...\n");
		for (int i = 1; i <= 100; i++) {
			// live stream sample (change to 5000 if needed
			try {
				Thread.sleep(100);
			} catch (Exception e) {
			}

			String tweet;
			if (random.nextBoolean())
				tweet = positiveTweets[random.nextInt(positiveTweets.length)];
			else
				tweet = negativeTweets[random.nextInt(negativeTweets.length)];
			tweet = tweet + " #" + i;
			tweets.add(tweet);
			System.out.println("Tweet " + i + ": " + tweet);
		}
		return tweets;
	}
}
