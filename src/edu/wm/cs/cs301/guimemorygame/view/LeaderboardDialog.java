package edu.wm.cs.cs301.guimemorygame.view;

import java.awt.BorderLayout;

import java.io.IOException;

import javax.swing.BoxLayout;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JFrame;

import edu.wm.cs.cs301.guimemorygame.model.MemoryModel;

public class LeaderboardDialog extends JDialog{
	
	private static final long serialVersionUID = 1L;
	
	private MemoryModel model;
	
	public LeaderboardDialog(MemoryFrame view, MemoryModel model) throws IOException {
		super(view.getFrame(), "Leaderboard", false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.model = model;
		createMainPanel();
		setVisible(true);
	}
	
	private JPanel createMainPanel() throws IOException {
		JPanel panel = new JPanel(new BorderLayout());
		
		add(createTitlePanel(), BorderLayout.NORTH);
		add(createLBPanel(), BorderLayout.CENTER);
		
		pack();
		return panel;
	}
	
	private JPanel createTitlePanel() {
		JPanel panel = new JPanel();
		
		JLabel label = new JLabel("Leaderboard");
		label.setFont(AppFonts.getTitleFont());
		panel.add(label);
		
		return panel;
	}
	
	private JPanel createLBPanel() throws IOException {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		String[][] readStats = model.readStats();
		
		String[] easyStats = readStats[0];
		String[] medStats = readStats[1];
		String[] hardStats = readStats[2];
		
		JLabel hardLabel = new JLabel("No record for hard");
		JLabel medLabel = new JLabel("No record for med");
		JLabel easyLabel = new JLabel("No record for easy");
		
		if (easyStats[0].equals("name") == false) {
			easyLabel.setText("Easy: " + easyStats[0] +
				", Turn #: "+ easyStats[1]);;
		}
		
		if (medStats[0].equals("name") == false) {
			medLabel.setText("Med: " + medStats[0] +
				", Turn #: "+ medStats[1]);
		}
		
		if (hardStats[0].equals("name") == false) {
			hardLabel.setText("Hard: " + hardStats[0] +
				", Turn #: "+ hardStats[1]);
		}
		
		panel.add(easyLabel);
		panel.add(medLabel);
		panel.add(hardLabel);
		
		return panel;
	}

}
