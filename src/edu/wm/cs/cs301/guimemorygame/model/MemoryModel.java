package edu.wm.cs.cs301.guimemorygame.model;

import java.io.IOException;

import java.util.List;

public class MemoryModel {
	
	private final int row, col;
	
	private GameBoard board;
	
	private int turn;
	
	private int[] loc1, loc2;
	
	private int diff;
	
	public MemoryModel() {
		this.turn = 0;
		this.row = 4;
		this.col = 7;
		this.board = initBoard(row, col);
	}
	
	public MemoryModel(int diff) {
		this.turn = 0;
		this.row = diffSelection(diff)[0];
		this.col = diffSelection(diff)[1];
		this.board = initBoard(row, col);
	}
	
	private GameBoard initBoard(int row, int col) {
		Alphabet a = new LatinAlphabet();
		this.board = new GameBoard(row, col, a);
		return board;
	}
	
	private int[] diffSelection(int diff) {
		int[] rc = new int[2];
		if (diff == 0) {
			rc[0] = 3;
			rc[1] = 4;
			this.diff = 0;
		}
		if (diff == 1) { 
			rc[0] = 4;
			rc[1] = 7; 
			this.diff = 1;
		}
		else if (diff == 2) {
			rc[0] = 7;
			rc[1] = 8;
			this.diff = 2;
		}
		return rc;
	}
	
	public int turn() {
		//match
		GamePiece p1 = board.returnElement(loc1[0], loc1[1]);
		GamePiece p2 = board.returnElement(loc2[0], loc2[1]);
		if (p1.equals(p2)){
			p1.setVisible(true);
			p2.setVisible(true);
			turn += 1;
			return 1;
			//notify view to set the cards visible
		}
		
		else {
			p1.setVisible(false);
			p2.setVisible(false);
			turn += 1;
			
			return 0; 
		}

	}
	
	public void setSelectedCards(List<int[]> cards) {
		 this.loc1 = cards.get(0);
		 this.loc2 = cards.get(1);
	}
	
	public void writeStats(int turn, int diff, String name) throws IOException {
		LeaderBoard lb = new LeaderBoard();
		lb.WriteFile(turn, diff, name);
	}
	
	public String[][] readStats() throws IOException {
		LeaderBoard lb = new LeaderBoard();
		String[][] readLb = lb.readFile();
		return readLb;
	}
	
	public int getRow() {
		return this.row;
	}
	
	public int getCol() {
		return this.col;
	}
	
	public int getTurn() {
		return turn;
	}
	
	public int getDiff() {
		return diff;
	}
	
	public void resetDiff() {
		diff = 0;
	}
	
	public void resetTurn() {
		turn = 0;
	}
	
	public GameBoard getBoard() {
		return board;
	}
}
