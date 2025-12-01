// ComplexDecision.java
// Coded by: Aidan Storey on 03.27.17

import java.util.*; 

public class ComplexDecision
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 int num = 0;

		 System.out.print ("Please enter a number: ");
		 num = s.nextInt();

		 if (num < 0)
		 System.out.println ("You entered a negative number.");
		 else if (num == 3)
		 System.out.println ("You picked the magic number!");
		 else if (num > 5)
		 System.out.println ("You entered a number > 5.");
		 else
		 System.out.println ("You entered a 0, 1, 2, 4, or 5.");
		 
		 s.close();
	}
}
