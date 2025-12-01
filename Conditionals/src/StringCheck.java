// StringCheck.java
// Coded by: Aidan Storey on 03.27.17

import java.util.*; 

public class StringCheck
{
	public static void main(String[] args)
	{
		 Scanner s = new Scanner (System.in);
		 String word = "";

		 System.out.print ("Please enter a word: ");
		 word = s.next();

		 word = word.toLowerCase();

		 if (word.equals("starter"))
			 System.out.println ("You ordered a starter.");
		 else if (word.equals("entree") || word.equals("main"))
			 System.out.println ("You ordered an entree."); 
		 
		 s.close();
	}
}
