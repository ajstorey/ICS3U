// BreakItDown.java
// Coded by: Aidan Storey on 04.28.17

import java.util.*;

public class BreakItDown
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print ("Enter a string: ");
		String word = s.nextLine();
		
		int x = word.length();
		
		for (int i = 0; i < x; i++)
		{
			System.out.println (word.charAt(i));
		}
		
		System.out.println ("");
		
		System.out.print ("The string has " + word.length());
		
		System.out.println (" characters.");
		
		s.close();
	}
}
