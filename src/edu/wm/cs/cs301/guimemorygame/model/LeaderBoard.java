package edu.wm.cs.cs301.guimemorygame.model;

import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.BufferedWriter;
import java.io.FileWriter;

public class LeaderBoard{
	
	File lb = new File("./resources/LeaderBoard.txt");
	
	public LeaderBoard() throws FileNotFoundException, IOException{}
	
	public String[][] readFile(){
		String str;
		String[][] readBoard = new String [3][2];
		String[] arr = new String[3];
		try {
			Scanner fileReader = new Scanner(lb);
			for(int i = 0; i < 3 ; i++) {
				str = fileReader.nextLine();
				arr[i] = str;
				}
			
			for(int j = 0; j < 3; j++) {
				String[] split_arr = arr[j].split(",");
				readBoard[j] = split_arr;
				}
			fileReader.close();
			}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		return readBoard;}
		
	
	public void WriteFile(int turn, int difficulty, String name) {
			String str;
			String[][] readBoard = new String [3][2];
			String[] arr = new String[3];
			int diff;
			
			try {
				Scanner fileReader = new Scanner(lb);
				for(int i = 0; i < 3 ; i++) {
					str = fileReader.nextLine();
					arr[i] = str;
					}
	
				for(int j = 0; j < 3; j++) {
					String[] split_arr = arr[j].split(",");
					readBoard[j] = split_arr;
					}
				
				fileReader.close();
				
				if (difficulty == 0) {
					diff = 0;
					}
				else if (difficulty == 1) {
					diff = 1;
					}
				else {
					diff = 2;
					}
				
				readBoard[diff][0] = name; 
				readBoard[diff][1] = Integer.toString(turn);
				
				String newContent = readBoard[0][0] + "," + readBoard[0][1] + "\n" + 
						readBoard[1][0] + "," + readBoard[1][1] + "\n" +
						readBoard[2][0] + "," + readBoard[2][1] + "\n\n Key: Row 1 = easy, Row 2 = med, Row 3 = hard.";
				
				BufferedWriter writer = new BufferedWriter(new FileWriter(lb));
				
				writer.write(newContent);
				
				writer.close();
				
				}
			
			catch(IOException e) {
				e.printStackTrace();
			}
	
		}}
	
