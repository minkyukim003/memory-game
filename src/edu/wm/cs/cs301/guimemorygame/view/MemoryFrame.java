package edu.wm.cs.cs301.guimemorygame.view;

import java.awt.BorderLayout;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JLabel;

import edu.wm.cs.cs301.guimemorygame.model.MemoryModel;

public class MemoryFrame {
	
	private MemoryModel model;
	private JFrame frame;
	private GameBoardPanel gameBoard;
	
	private JLabel turn;
	private int turnNum;
	
	public MemoryFrame (MemoryModel model) {
		
		this.turnNum = 0;
		this.turn = new JLabel("Turn: " + String.valueOf(turnNum));
		this.model = model;
		this.gameBoard = new GameBoardPanel(this.model, this);
		this.frame = generateGUI();
		try {
			new LeaderboardDialog(this, model);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public JFrame generateGUI() {
		JFrame myFrame = new JFrame("MemoryGame");
		myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		myFrame.setJMenuBar(createMenuBar());
		myFrame.setResizable(false);
		
		myFrame.add(createTitlePanel(), BorderLayout.NORTH);
		myFrame.add(gameBoard, BorderLayout.CENTER);
		myFrame.add(createTurnPanel(), BorderLayout.SOUTH);
		
		myFrame.pack();
		myFrame.setLocationByPlatform(true);
		myFrame.setVisible(true);
		
		return myFrame;
	}
	
	private JMenuBar createMenuBar() {
		JMenuBar menuBar = new JMenuBar();
		
		JMenu options = new JMenu("Options");
		menuBar.add(options);
		
		JMenuItem instructions = new JMenuItem("Instructions");
		instructions.addActionListener(event -> {new Instructions(this);});
		options.add(instructions);
		
		JMenuItem exit = new JMenuItem("Exit");
		exit.addActionListener(event -> {System.exit(0);});
		options.add(exit);
		
		
		
		JMenu difficultyMenu = new JMenu("Difficulty");
		menuBar.add(difficultyMenu);
		
		JMenuItem easySel = new JMenuItem("Easy: 3 x 4");
		easySel.addActionListener(event -> {diffSelection(0);});
		difficultyMenu.add(easySel);
		
		JMenuItem medSel = new JMenuItem("Med: 4 x 7");
		medSel.addActionListener(event -> {diffSelection(1);});
		difficultyMenu.add(medSel);
		
		JMenuItem hardSel = new JMenuItem("Hard: 7 x 8");
		hardSel.addActionListener(event -> {diffSelection(2);});
		difficultyMenu.add(hardSel);
		
		return menuBar;
	}
	
	private void diffSelection(int diff) {
		MemoryModel model = new MemoryModel(diff);
		this.frame.dispose();
		new MemoryFrame(model);
	}
	
	private JPanel createTitlePanel() {
		JPanel panel = new JPanel();
		
		JLabel label = new JLabel("Memory Game");
		label.setFont(AppFonts.getTitleFont());
		panel.add(label);
		
		return panel;
	}
	
	private JPanel createTurnPanel() {
		JPanel panel = new JPanel();
		
		panel.add(this.turn);
		
		return panel;
	}
	
	public void incrementTurn() {
		turnNum++;
		turn.setText("Turn: " + String.valueOf(turnNum));
	}
	
	public JFrame getFrame() {
		return frame;
	}
	
	public GameBoardPanel getBoard() {
		return gameBoard;
	}
	
}
