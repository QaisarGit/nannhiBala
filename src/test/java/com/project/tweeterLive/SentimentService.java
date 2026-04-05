package com.project.tweeterLive;

public class SentimentService {
	public static String analyze(String text) 
	{
		if (text.contains("good") || text.contains("growth") || text.contains("development")) 
			return "Positive"; 
		else if (text.contains("bad") || text.contains("corruption") || text.contains("unemployment"))
			return "Negative"; 
		else return "Neutral";
	}

}
