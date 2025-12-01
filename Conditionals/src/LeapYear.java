// LeapYear.java
// Coded by: Aidan Storey on 03.28.17

import java.util.*; 

public class LeapYear
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 int num;

		 System.out.print ("Enter a number: ");
		 num = s.nextInt();
		 
		 boolean isLeapYear = ((num % 4 == 0) && (num % 100 != 0) || (num % 400 == 0));
		 
		 if (num < 1582)
			 System.out.println("Not on Gregorian Calendar.");
		 else if (isLeapYear)
			 System.out.println ("" + num + " is a leap year."); 
		 else 
			 System.out.println ("" + num + " is not a leap year."); 
		 
		 s.close();
	}
}
