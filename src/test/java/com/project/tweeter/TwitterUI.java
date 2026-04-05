package com.project.tweeter;

import java.awt.Color;
import java.awt.Component;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class TwitterUI {

	public static void showUI(List<String> tweets) {
		JFrame frame = new JFrame("Twitter Sentiment Dashboard");
		frame.setSize(1000, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		String[] cols = { "ID", "Tweet", "Sentiment" };
		DefaultTableModel model = new DefaultTableModel(cols, 0);
		int id = 1;
		for (String tweet : tweets) {
			String clean = TextCleaner.clean(tweet);
			String sentiment = SentimentAnalyzer.analyze(clean);
			model.addRow(new Object[] { id++, tweet, sentiment });
		}
		JTable table = new JTable(model);
		table.setRowHeight(35);
		JScrollPane pane = new JScrollPane(table);

		// Color Renderer
		table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent
			(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) 
			{
				Component c = super.getTableCellRendererComponent

				(table, value, isSelected, hasFocus, row, column);
				String sentiment = table.getValueAt(row, 2).toString();
				if (sentiment.equals("Positive"))
					c.setBackground(Color.GREEN);
				else if (sentiment.equals("Negative"))
					c.setBackground(Color.PINK);
				else
					c.setBackground(Color.WHITE);
				return c;
			}
		});
		frame.add(pane);
		frame.setVisible(true);
	}
}
