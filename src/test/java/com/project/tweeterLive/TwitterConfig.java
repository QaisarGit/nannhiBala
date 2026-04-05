package com.project.tweeterLive;

import twitter4j.conf.ConfigurationBuilder;

public class TwitterConfig {
	public static ConfigurationBuilder getConfig() 
	{ 
	ConfigurationBuilder cb = new ConfigurationBuilder(); 
	cb.setDebugEnabled(true) 
	.setOAuthConsumerKey("YOUR_API_KEY") 
	.setOAuthConsumerSecret("YOUR_API_SECRET") 
	.setOAuthAccessToken("YOUR_ACCESS_TOKEN") 
	.setOAuthAccessTokenSecret("YOUR_ACCESS_SECRET"); 
	
	return cb; 
	}

}
