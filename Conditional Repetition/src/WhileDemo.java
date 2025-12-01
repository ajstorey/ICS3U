// WhileDemo.java
// Coded by: Victor Wu on May 12, 2009

import java.util.*;

public class WhileDemo
{
	public static void main(String[] args)
 {
		Scanner s = new Scanner (System.in);
		String input = "";

		while (input.equals("quit") == false)
		{
			System.out.print ("Enter any number of characters: ");
			input = s.nextLine();
	
			System.out.println ("You typed " + input + ".\n");
		}
		
		System.out.println ("Thank you for using this program.");
		
		s.close();
	 }
	
	} 
