package edu.wm.cs.cs301.guimemorygame.model;

public class LatinAlphabet implements Alphabet {
	
	public char[] la = 
		{
				'A',
				'B',
				'C',
				'D',
				'E',
				'F',
				'G',
				'H',
				'I',
				'J',
				'K',
				'L',
				'M',
				'N',
				'O',
				'P',
				'Q',
				'R',
				'S',
				'T',
				'U',
				'V',
				'W',
				'X',
				'Y',
				'Z',
				'a',
				'b',
				'c'
		};
	
	/* constructor */
	public LatinAlphabet() {}
		
	public char[] toCharArray() {
		
		return la;
		
	}
}
	