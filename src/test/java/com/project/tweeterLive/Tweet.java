package com.project.tweeterLive;

public class Tweet {

	
	private int id;
	private String text;
	private String sentiment; 
	public Tweet(int id, String text, String sentiment) 
	{
	
	this.id = id; 
	this.text = text; 
	this.sentiment = sentiment; 
	}
	public int getId() 
	{ 
		return id; 
		} 
	public String getText() 
	{ 
		return text;
		} 
	public String getSentiment() 
	{ 
		
		return sentiment; 
		}
}
