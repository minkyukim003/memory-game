package edu.wm.cs.cs301.guimemorygame.view;

import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.AbstractAction;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;

import java.awt.event.ActionEvent;
import java.awt.BorderLayout;
import java.awt.Dimension;

import java.io.IOException;

import edu.wm.cs.cs301.guimemorygame.model.MemoryModel;

public class EndDialog extends JDialog {
	
	private static final long serialVersionUID = 1L;
	
	private MemoryFrame view;
	private MemoryModel model;
	
	private ExitAction exitAction;
	private PlayAgain playAgain;
	
	private JTextField textField;
	
	public EndDialog(MemoryFrame view, MemoryModel model) {
		super(view.getFrame(), "End of Game", true);
		this.exitAction = new ExitAction();
		this.playAgain = new PlayAgain();
		this.view = view;
		this.model = model;
		
		add(createTitleP(), BorderLayout.NORTH);
		add(createTextField(), BorderLayout.CENTER);
		add(createButtonP(), BorderLayout.SOUTH);
		
		pack();
		setLocationRelativeTo(view.getFrame());
		setVisible(true);
	}
	
	private JPanel createTitleP() {
		JPanel panel = new JPanel();
		
		JLabel label = new JLabel("You won!");
		label.setFont(AppFonts.getTitleFont());
		panel.add(label);
		return panel;
	}
	
	private JPanel createTextField() {
		JPanel panel = new JPanel();
		
		
		JTextField textField = new JTextField("Enter your name here.");
		textField.setPreferredSize(new Dimension(200,30));
		this.textField = textField;
		panel.add(this.textField);
		
		return panel;
		
	}
	
	private JPanel createButtonP() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
		
		JButton exitButton = new JButton("Exit");
		exitButton.addActionListener(exitAction);
		JButton playAgainButton = new JButton("Play again");
		playAgainButton.addActionListener(playAgain);
		
		panel.add(playAgainButton);
		panel.add(exitButton);
		
		return panel;
		
	}
	
	private class ExitAction extends AbstractAction {
		private static final long serialVersionUID = 1L;
		
		@Override
		public void actionPerformed(ActionEvent event) {
			try {
				if (textField.getText().equals("Enter your name here.")) {
					textField.setText("name");
				}
				model.writeStats(model.getTurn(), model.getDiff(), textField.getText());
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			System.exit(0);
		}
	}
	
	private class PlayAgain extends AbstractAction {
		private static final long serialVersionUID = 1L;
		
		@Override
		public void actionPerformed(ActionEvent event) {
			//have leaderboard.
			try {
				if (textField.getText().equals("Enter your name here.")) {
					textField.setText("name");
				}
				model.writeStats(model.getTurn(), model.getDiff(), textField.getText());

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			MemoryModel newModel = new MemoryModel(); 
			view.getFrame().dispose();
			
			new MemoryFrame(newModel);
		}
	}
}
