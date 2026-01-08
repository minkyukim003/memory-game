package edu.wm.cs.cs301.guimemorygame.view;

import javax.swing.JPanel;
import javax.swing.JButton;

import java.awt.GridLayout;
import java.awt.Dimension;

import edu.wm.cs.cs301.guimemorygame.model.MemoryModel;
import edu.wm.cs.cs301.guimemorygame.controller.HandleInput;

public class GameBoardPanel extends JPanel{
	
	private static final long serialVersionUID = 1L;
	
	private JButton[][] cards; 
	private	MemoryModel model;
	private MemoryFrame view;
	
	private HandleInput action;
	
	public GameBoardPanel(MemoryModel model, MemoryFrame view) {
		this.model = model;
		this.view = view;
		this.action = new HandleInput(this.model, view, this);
		makeBoard();
		}
		
	private void makeBoard() {	
		int row = model.getRow();
		int col = model.getCol();
		
		setLayout(new GridLayout(row, col));
		
		cards = new JButton[row][col];
		
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				JButton button = new JButton("?");
				button.setPreferredSize(new Dimension(80, 100));
				button.addActionListener(action);
				cards[i][j] = button;
				add(button);
			}
		}
		
		guiRep(row, col, this.cards);
		
	}
	
	public void flipCard(int r, int c) {
		cards[r][c].setText(model.getBoard().
				returnElement(r,c).getSymbol().toString());
	}
	
	public void unflipCard(int r, int c) {
		cards[r][c].setText("?");
		System.out.println("unflip card");
	}
	
	public JButton[][] getCards(){
		return cards;
	}
	
	public void callIncrementFrame() {
		this.view.incrementTurn();
	}
	
	private String guiRep(int row, int col, JButton[][] cards) {
		//show cards on GU
		String cardRow = "GUI Rep: \n"
				+ "";
		for (int i = 0; i < row; i++) { 
			if (i > 0) {
				cardRow += "\n";
				}
			for (int j = 0; j < col; j++) {
				cardRow += cards[i][j].getText().toString();
			}
		}
		cardRow += "\n";
		System.out.println(cardRow);
		
		return cardRow;
	}
	
}
