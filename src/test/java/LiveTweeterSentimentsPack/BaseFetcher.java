package LiveTweeterSentimentsPack;

import java.util.ArrayList;
import java.util.List;

public  abstract class BaseFetcher {
	
	protected List<String> tweets = new ArrayList<>(); 
	public abstract List<String> fetchLiveTweets(); 
}




