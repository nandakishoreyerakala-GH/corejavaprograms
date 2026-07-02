package com.firstprojectnk;

public class Cricketplayer {
	 static String S="India";
	 static String S2="South Africa";
	 
	 int Runs;
	 String Playername;

	public static void main(String[] args) {
		System.out.println("Players of Cricket Team");
		
		Cricketplayer p1 = new Cricketplayer();
			p1.Runs = 8000;
			p1.Playername = "Virat";
			System.out.println("--------------player No-1---------------");
			System.out.println("Name of the Player:" + p1.Playername);
			System.out.println("No.of Runs:" + p1.Runs);
			System.out.println("Player's Country:"+ S);
			
		Cricketplayer p2 = new Cricketplayer();
			p2.Runs = 7500;
			p2.Playername = "MSD";
			System.out.println("-----------------player No-2--------------");
			System.out.println("Name of the Player:" + p2.Playername);
			System.out.println("No.of Runs:" + p2.Runs);
			System.out.println("Player's Country:"+ S);
			
		Cricketplayer p3 = new Cricketplayer();
			p3.Runs = 8900;
			p3.Playername = "Randda";
			System.out.println("-----------------player No-3--------------");
			System.out.println("Name of the Player:" + p3.Playername);
			System.out.println("No.of Runs:" + p3.Runs);
			System.out.println("Player's Country:"+ S2);
	}
	{
		
	}
}
