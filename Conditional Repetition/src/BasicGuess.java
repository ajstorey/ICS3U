// BasicGuess.java
// Coded by: Aidan Storey on 05.05.17

import java.util.*;

public class BasicGuess
{
	public static void main (String[] args)
	{
		Scanner s = new Scanner (System.in);
		Random g = new Random ();			
									
		@SuppressWarnings("unused")
		String x;
		
		int number = g.nextInt(10) + 1;	
		int guess = -1;						
		
		while (guess != number)
		{
			System.out.print ("Guess: ");
			
			try
			{
				guess = s.nextInt();
			}
			catch (Exception e)
			{
				System.out.println ("Invalid!");
				guess = -1;	
				x = s.nextLine();
			}
		}
		
		System.out.println ("Congratulations! You got it!");
		
		s.close();
	}
}