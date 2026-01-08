package edu.wm.cs.cs301.guimemorygame.controller;

import edu.wm.cs.cs301.guimemorygame.view.GameBoardPanel;
import edu.wm.cs.cs301.guimemorygame.view.MemoryFrame;
import edu.wm.cs.cs301.guimemorygame.model.MemoryModel;
import edu.wm.cs.cs301.guimemorygame.view.EndDialog;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import java.util.ArrayList;
import java.util.List;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


public class HandleInput extends AbstractAction {
	
	private static final long serialVersionUID = 1L;
	
	//figure delay out
	
	private MemoryModel model;
	
	private MemoryFrame frame;
	
	private GameBoardPanel board;
	
	private List<int[]> cardSelect, matchedCards;
	
	private ScheduledExecutorService scheduler;

	public HandleInput(MemoryModel model, MemoryFrame frame, GameBoardPanel board) {
		this.model = model;
		this.frame = frame;
		this.board = board;
		
		this.cardSelect = new ArrayList<>();
		this.matchedCards = new ArrayList<>();
		ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
		this.scheduler = scheduler;
	}
	
	private void setVisible(int r, int c, boolean v) {
		model.getBoard().returnElement(r, c).setVisible(v);
	}
	
	//runs every time button is pressed
	@Override
	public void actionPerformed(ActionEvent e) {
		int[] temp = new int[2];
		for (int i = 0; i < model.getRow(); i++) {
			for (int j = 0; j < model.getCol(); j++) {
				if (e.getSource() == board.getCards()[i][j]) {
					temp[0] = i;
					temp[1] = j;
					if (model.getBoard().
							returnElement(i, j).isVisible() == true) {
						System.out.println("Already picked");
						break;
					}
					cardSelect.add(temp);
					board.flipCard(temp[0],temp[1]);
					setVisible(temp[0],temp[1],true);
					}
				}	
		}
		
		if (cardSelect.size() == 2) {
			int c1r = cardSelect.get(0)[0];
			int c1c = cardSelect.get(0)[1];
			int c2r = cardSelect.get(1)[0];
			int c2c = cardSelect.get(1)[1];
			
			System.out.println("Activate model");
			//activate model
			int match;
			model.setSelectedCards(cardSelect);
			match = model.turn();
			
			scheduler.schedule(() -> {
				if (match == 0) {
					System.out.println("Run no match cond");
					board.unflipCard(c1r, c1c);
					board.unflipCard(c2r, c2c);
					//turn +1

					}
				
			}, 2, TimeUnit.SECONDS);
		
			if (match == 1) {
				matchedCards.add(cardSelect.get(0));
				matchedCards.add(cardSelect.get(1));
				System.out.println("Run match cond");
				//turn +1
			}
			
			board.callIncrementFrame();
			cardSelect.clear();
		}
		
		if (matchedCards.size() == model.getCol() * model.getRow()) {
			System.out.println("All matched");
			matchedCards.clear();
			new EndDialog(frame, model);
			//initiate Leaderboard sequence
			
			
		}
	}
}
