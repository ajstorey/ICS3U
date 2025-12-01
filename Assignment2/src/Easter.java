// Easter.java
// Coded by: Aidan Storey on 04.24.17
// Determines date of Easter for a given Gregorian year

// from https://en.wikipedia.org/wiki/Computus
// as Anonymous Gregorian Algorithm

import java.util.*;

public class Easter
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.print ("What year would you like to perform the calculation for?: ");
		int year;
		year = s.nextInt();
		
		int a = year % 19;
		int b = Math.floorDiv(year, 100);
		int c = year % 100;
		int d = Math.floorDiv(b, 4);
		int e = b % 4;
		int f = Math.floorDiv((b+8), 25);
		int g = Math.floorDiv((b-f+1), 3);
		int h = (19*a + b - d - g + 15) % 30;
		int i = Math.floorDiv(c, 4);
		int k = c % 4;
		int l = (32 + 2*e + 2*i - h - k) % 7;
		int m = Math.floorDiv((a + 11 * h + 22 * l), 451);
		
		int month = Math.floorDiv((h + l - 7 * m + 114), 31);
		int day = ((h + l - 7*m + 114) % 31) + 1;
		
		// Gregorian calendar started in October 1582, wouldn't have had a Gregorian Easter in 1582
		
		if (year < 1583)	
			 System.out.println ("Not on Gregorian Calendar.");
		
		else if (month == 3)
			 System.out.println ("Easter is on March " + day + " during " + year + ".");
		
		else if (month == 4)
			 System.out.println ("Easter is on April " + day + " during " + year + ".");
		
		else 
			 System.out.println ("Error.");
		
		 s.close();
	}
}
