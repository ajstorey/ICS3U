// SimpleDecision.java
// Coded by: Aidan Storey on 03.27.17

import java.util.*; 

public class SimpleDecision
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 int num = 0;

		 System.out.print ("Please enter a number: ");
		 num = s.nextInt();

		 if (num < 0)
		 System.out.println ("You entered a negative number.");
		 else
		 System.out.println ("You entered a positive number."); 
		 
		 s.close();
	}
}
