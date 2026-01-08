package edu.wm.cs.cs301.guimemorygame.view;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.AbstractAction;
import javax.swing.JDialog;

public class Instructions extends JDialog {
	
	private static final long serialVersionUID = 1L;
	
	private CancelAction cancelAction;
	
	public Instructions(MemoryFrame view) {
		super(view.getFrame(), "Instructions", true);
		this.cancelAction = new CancelAction();
		
		add(createTitlePanel(),BorderLayout.NORTH);
		add(createInstructions(), BorderLayout.CENTER);
		add(createButton(), BorderLayout.SOUTH);
		
		pack();
		setLocationRelativeTo(view.getFrame());
		setVisible(true);

	}
	
	private JPanel createTitlePanel() {
		JPanel panel = new JPanel();
		
		JLabel title = new JLabel("Instructions");
		title.setFont(AppFonts.getTitleFont());
		panel.add(title);
		
		return panel; 
	}
	
	private JPanel createInstructions() {
		JPanel panel = new JPanel();
		
		JLabel instructions = new JLabel("<html> <body> <ol>"
				+ "<li> A set of cards will be laid out on your screen. </li>"
				+ "<li> Click on two different tiles to see if they match. <br> "
				+ "If the two cards match, the characters will stay shown. <br> "
				+ "If you fail to match them, they will be hidden again. </li> "
				+ "<li> Repeat until you match all the cards. </li>  </ol> </body> </html>");
		
		instructions.setFont(AppFonts.getTextFont());
		panel.add(instructions);
		return panel; 
	}
	
	private JPanel createButton() {
		JPanel panel = new JPanel();
		
		JButton exitButton = new JButton("OK");
		exitButton.addActionListener(cancelAction);
		panel.add(exitButton);
		
		return panel;
	}
	
	private class CancelAction extends AbstractAction { 
		
		private static final long serialVersionUID = 1L;
		
		@Override
		public void actionPerformed(ActionEvent event) {
			dispose();
		}
		
	}

}
