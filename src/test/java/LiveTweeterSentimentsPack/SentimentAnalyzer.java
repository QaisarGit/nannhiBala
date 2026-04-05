package LiveTweeterSentimentsPack;

public class SentimentAnalyzer {
	
	public static String analyze(String text) 
	{ 
		text = text.toLowerCase(); 
		if (text.contains("growth") ||
				text.contains("improving") || 
				text.contains("happy")||
				text.contains("super")||
				text.contains("strong")|| 
				text.contains("good")||
				text.contains("awesom")||
				text.contains("better")|| 
				text.contains("great")) 
			return "Positive";  
		else if (text.contains("corruption") ||  
				text.contains("unemployment") || 
				text.contains("unhappy"))
			return "Negative"; 
		else 
			return "Neutral"; }

}
