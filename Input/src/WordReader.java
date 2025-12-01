// WordReader.java
// Coded by: Aidan Storey on 03.06.17

import java.util.*;

public class WordReader
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		String words;
		
		System.out.println("Enter a few words (with spaces!): ");
		words = s.nextLine();
		
		System.out.println("You entered: " + words + "."); 
		
		s.close(); 
	}
}
