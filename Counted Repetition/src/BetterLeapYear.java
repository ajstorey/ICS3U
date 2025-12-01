// BetterLeapYear.java
// Coded by: Aidan Storey on 04.27.17

import java.util.*; 

public class BetterLeapYear
{
	public static void main(String[] args)
	{
	
		Scanner s = new Scanner (System.in);
		
		 int numTimes = 3;
		 int num;
		 
		 for (int i = 0; i < numTimes; i++)
			{
		
		 System.out.print ("" + "[" + (i + 1) + "]" + " Enter a year: ");
		 num = s.nextInt();
		 
		 boolean isLeapYear = ((num % 4 == 0) && (num % 100 != 0) || (num % 400 == 0));
		 
		 if (num < 1582) 
		 	{ 
			 System.out.println("Not on Gregorian Calendar.");
		 	 System.out.println("");
		 	}
		 
		 else if (isLeapYear) 
		 	{ 
			 System.out.println ("" + num + " is a leap year.");
		 	 System.out.println("");
		 	}
	
		 else 
		 {
			 System.out.println ("" + num + " is not a leap year.");
		 	 System.out.println("");
		 }
		 
			}
		 
		 	System.out.println ("Thank you for using this program!"); 
		 
		 	
		 s.close();
	}
}
