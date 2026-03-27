package sentimentBased.sentimentBasedClass;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

import org.testng.annotations.Test;

public class sentimentClass {
	 static Set<String> positiveWords = new HashSet<>(Arrays.asList(
	            "good", "great", "excellent", "happy", "love", "amazing"
	    ));

	    static Set<String> negativeWords = new HashSet<>(Arrays.asList(
	            "bad", "worst", "poor", "sad", "hate", "terrible" ,"not good "
	    ));


	@Test
	public void senti() {
		
		//String str  = "This service is awesome but the way served was bad";
		System.out.println("kindly enter your emotion");
		Scanner sc = new Scanner(System.in);
		String str=sc.next();
		String low= str.toLowerCase();
		String strNeg = "bad";
		String strNeg1 = "not good";
		String strNeg2 = "not bad"; 
		String strPos= "good";
		if (low.contains(strNeg)||low.contains(strNeg1)) { 
		    System.out.println("NEGATIVE Sentiments!");}
		    
		if 
			(low.contains(strPos)) {
			
			System.out.println("POSITIVE Sentiments");
		}
		 if (low.contains(strNeg2))
			System.out.println("NEUTRAL");
		sc.nextLine();
		System.out.println("Kindly enter your opinion");
		//Scanner sci = new Scanner(System.in);

		int scr =sc.nextInt(); 
	   // int score = 0;

	    String[] words = str.toLowerCase().split("\\s+");

	    for (String word : words) {
	        if (positiveWords.contains(word)) { 
	            scr++;
	        } else if (negativeWords.contains(word)) {
	            scr--;  
	        }
	    }

	    if (scr > 0) {
	        System.out.println("Positive Sentiment 😊");
	    } else if (scr < 0) {
	        System.out.println("Negative Sentiment 😡");
	    } else { 
	        System.out.println("Neutral Sentiment 😐");
	    }
	    } 

		
	}

