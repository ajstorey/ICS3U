// FirstAndLast.java
// Coded by: Aidan Storey on 05.17.17

import java.util.*;

public class FirstAndLast
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		String word;
		
		System.out.print("Enter a single word: ");
		word = s.next();
		
		String firstLetter;
		String lastLetter = "";
		
		firstLetter = Character.toString(word.charAt(0));
		lastLetter =  Character.toString(word.charAt(word.length()-1));
		
		System.out.println("The word is " + word.length() + " letters long.");
		
		System.out.println("The first letter is '" + firstLetter + "'.");
		
		System.out.println("The last letter is '" + lastLetter + "'.");
		
		s.close ();
	}
}
