package edu.wm.cs.cs301.guimemorygame.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GameBoard {

	public char[] charChosen;
	public Character[] charUsed;
	
	private int r,c;
	private final GamePiece[][] board;
	
	public GameBoard(int rows, int cols, Alphabet a) 
		
		/* easy = 12 (3 * 4) (6) med = 28 (4 * 7) (14) hard = 56 (7 * 8)(28)
		 * make separate array containing the characters, two of each, I need with GamePiece type
		 * shuffle array and put them in the GameBoard with nested loop. */
		
		{ r = rows;
		c = cols;
		int p_num;
		
		this.board = new GamePiece [r][c];
		this.charChosen = a.toCharArray();
		
		if (r == 3) {
			p_num = 6;
		}
		else if (r == 4) {
			p_num = 14;
		}
		else if (r == 7) {
			p_num = 28;
		}
		else { 
			p_num = -1;
		}
		
		this.charUsed = new Character[p_num * 2];
		
		for (int i = 0; i <= p_num - 1; i++) {
			this.charUsed[i * 2] = this.charChosen[i];
			this.charUsed[(i * 2) + 1] = this.charChosen[i];
		}
		
		List<Character> charUsedList = Arrays.asList(charUsed);
		Collections.shuffle(charUsedList);
		charUsedList.toArray(charUsed);
		
		int z = 0;
		for (int i = 0; i <= r - 1 ; i++) {
			for (int j = 0; j <= c - 1; j++) {
			
			GamePiece new_p = new CharacterGamePiece(charUsed[z]);
			this.board[i][j] = new_p;
			
			//cheat
			//System.out.println((i + 1) + " " + (j + 1) + " " + new_p.getSymbol());
			
			z++;
				}
			}
		
		String boardRep = "GB Rep: \n"
				+ ""; 
		for (int i = 0; i < r; i++) {
			boardRep += (i > 0) ? "\n" : "" ;
			for (int j = 0; j < c; j++) {
				boardRep += this.board[i][j].getSymbol().toString();
			}
		}
		System.out.println(boardRep);
	}
		
	public GamePiece returnElement(int rows, int cols) {
		return this.board[rows][cols];}
	
}	
	
