// StringCheck.java
// Coded by: Aidan Storey on 03.27.17

import java.util.*; 

public class PasswordCheck
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 String word = "";

		 System.out.print ("Password: ");
		 word = s.next();

		 if (!word.equals("secret"))
		 System.out.println ("Incorrect.");
		 else
		 System.out.println ("Correct."); 
		
		 s.close(); 
	}
}
