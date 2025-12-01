// HockeyPlayOffs.java
// Coded by: Aidan Storey on 03.31.17

import java.util.*;

public class HockeyPlayOffs
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print ("Team 1: ");
		String team1;
		team1 = s.next();
		
		System.out.println ("Score 1: ");
		int score1;
		score1 = s.nextInt();
		
		System.out.println ("Team 2: ");
		String team2;
		team2 = s.next();
		
		System.out.println ("Score 2: ");
		int score2;
		score2 = s.nextInt();
		
		if (score1 > score2)
			System.out.println ("Congratulations to the " + team1 + " who won the game by " + (score1-score2) + " point(s).");
		else
			System.out.println ("Congratulations to the " + team2 + " who won the game by " + (score2-score1) + " point(s).");
		
		s.close();
	}
}
