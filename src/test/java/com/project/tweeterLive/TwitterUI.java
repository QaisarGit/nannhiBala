package com.project.tweeterLive;

import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class TwitterUI {
	
	public static void show
	(
			List<Tweet> tweetList)
	{ 
		JFrame frame = new JFrame("Real-Time Twitter Sentiment Dashboard"); 
	frame.setSize(1100, 600); String[] cols = {"ID", "Tweet", "Sentiment"}; 
	DefaultTableModel model = new DefaultTableModel(cols, 0); 
	for (Tweet t : tweetList) 
	{ 
		model.addRow(new Object[]{t.getId(), t.getText(), t.getSentiment()}); 
	} 
	JTable table = new JTable(model); 
	table.setRowHeight(30); 
	JScrollPane pane = new JScrollPane(table); 
	frame.add(pane); frame.setVisible(true); }

}
