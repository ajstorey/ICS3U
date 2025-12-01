// SumOfAllEvens.java
// Coded by: Aidan Storey on 04.27.17

import java.util.*; 

public class SumOfAllEvens
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		 int numTimes = 3;
		 int num;
		 int sum = 0;
		 
		 for (int i = 0; i < numTimes; i++)
			{
		
			 System.out.print ("" + "[" + (i + 1) + "]" + " Enter an integer value: ");
			 num = s.nextInt();
		 
			if (num < 2)
				{
				System.out.println("Error, please enter an integer greater than 2.");
				System.out.println("");
				}
				
			else if (num >= 2)
			{
				for (int j = 2; j <= num; j = j + 2)
					{
					sum = j + sum;
				
					}
				
				System.out.println ("The sum of all evens from 2 to " + num + " is " + sum + ".");
				System.out.println ("");
		
				sum = 0;
				
			}
			}
		 	
		 	System.out.println ("Thank you for using this program!"); 
		 
		 s.close();
	}
}
