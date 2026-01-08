package edu.wm.cs.cs301.guimemorygame;

import edu.wm.cs.cs301.guimemorygame.view.MemoryFrame;
import edu.wm.cs.cs301.guimemorygame.view.Instructions;
import edu.wm.cs.cs301.guimemorygame.model.MemoryModel;


import javax.swing.SwingUtilities;

public class MemoryGame implements Runnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SwingUtilities.invokeLater(new MemoryGame());
	}
	
	@Override
	public void run() {
		
		MemoryModel model = new MemoryModel();
		MemoryFrame frame = new MemoryFrame(model);
		new Instructions(frame);
	}
	
}
