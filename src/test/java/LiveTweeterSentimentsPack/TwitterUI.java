package LiveTweeterSentimentsPack;

import java.awt.Color;
import java.awt.Component;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class TwitterUI {
	
	/*
	public static void showUI(List<String> tweets) 
	{ 
		SwingUtilities.invokeLater(() -> { JFrame frame = new 
				JFrame("Live Twitter Sentiment Dashboard"); 
		frame.setSize(900, 500); 
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
		String[] cols = {"ID", "Tweet", "Sentiment"}; DefaultTableModel model = 
				new DefaultTableModel(cols, 0); 
		int id = 1; 
		for 
		(String tweet : tweets) 
		{ 
			String sentiment = SentimentAnalyzer.analyze(tweet); 
			model.addRow(new Object[]{id++, tweet, sentiment}); 
			} 
		JTable table = new JTable(model); table.setRowHeight(30); 
		JScrollPane pane = new JScrollPane(table); frame.add(pane); 
		frame.setVisible(true); }); 
		}
	*/
	
    public static void showUI(List<String> tweets) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Live Twitter Sentiment Dashboard");
            frame.setSize(900, 500);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            String[] cols = {"ID", "Tweet", "Sentiment"};
            DefaultTableModel model = new DefaultTableModel(cols, 0);

            int id = 1;

            for (String tweet : tweets) {
                String sentiment = SentimentAnalyzer.analyze(tweet);
                model.addRow(new Object[]{id++, tweet, sentiment});
            }

            JTable table = new JTable(model);
            table.setRowHeight(30);

            // 🎨 COLOR CODING (MAIN PART)
            table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() 
            {

                @Override
                public Component getTableCellRendererComponent(
                        JTable table, Object value, boolean isSelected,
                        boolean hasFocus, int row, int column) {

                    Component c = super.getTableCellRendererComponent(
                            table, value, isSelected, hasFocus, row, column);

                    String sentiment = table.getValueAt(row, 2).toString();

                    if (sentiment.equals("Positive")) {
                        c.setBackground(new Color(144, 238, 144)); // Light Green
                    } else if (sentiment.equals("Negative")) {
                        c.setBackground(new Color(255, 182, 193)); // Light Red
                    } else {
                        c.setBackground(Color.WHITE);
                    }

                    return c;
                } 
            });

            JScrollPane pane = new JScrollPane(table);
            frame.add(pane);

            frame.setVisible(true);
        });
    }


}
