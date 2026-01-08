package edu.wm.cs.cs301.guimemorygame.model;

public class CharacterGamePiece implements GamePiece {
	private final Character symbol;
	int f;
	
	public CharacterGamePiece(char s) {
		this.symbol = s;	
	}

	public Character getSymbol() {
		return symbol;
	}
	
	public boolean isVisible() {
		if (f == 1){
			return true;
			}
		else if (f == 0) {
			return false;
			}
		else {
			return false;
			}
		}
	
	public void setVisible(boolean v) {
		if (v == true) {
			f = 1;}
		else if (v == false){
			f = 0;
		}
			}
	
	public boolean equals(GamePiece other) {
		if (other.getSymbol().equals(this.getSymbol())) {			
			return true;
				}
		else {
			return false;
				}
			}

}
