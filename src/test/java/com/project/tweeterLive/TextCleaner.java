package com.project.tweeterLive;

public class TextCleaner {
	
	public static String clean(String text) 
	{ 
		return 
				text.replaceAll("http\\S+", "") .replaceAll("@\\w+", "") 
				.replaceAll("[^a-zA-Z ]", "") 
				.toLowerCase(); }

}
