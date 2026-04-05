package com.project.tweeter;

public class SentimentAnalyzer {
	public static String analyze(String text) {
		if (text.contains("development")
				|| text.contains("good") 
				|| text.contains("strong") 
				|| text.contains("awsome")
				|| text.contains("improving") 
				|| text.contains("amazing"))

			return "Positive";

		else if (text.contains("corruption") 
				|| text.contains("unemployment")
				|| text.contains("bad")
				|| text.contains("not good") 
				|| text.contains("shameless"))

			return "Negative";

		else
			return "Neutral";
	}
}