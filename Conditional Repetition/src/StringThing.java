// StringThing.java
// Coded by: Aidan Storey on 05.10.17

import java.util.*;

public class StringThing
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		String input = "";
		String total = "";
		
		System.out.println("-- StringThing v1.0 -- ");
		System.out.println("");
		
		while (input.equals("#") == false)
		{
			System.out.print ("Enter one character: ");
			
				input = s.nextLine();
	
			if (input.equals("#") == false)
			{
				total = total + input;
			}
		}
		
		System.out.println ("");
		System.out.println (total);
		System.out.println ("");
		System.out.println ("Thank you for using this program!");
		
		s.close();
	 }
	
} 

