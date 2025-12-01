// Money.java
// Coded by: Aidan Storey on 04.13/18.17
// Converts CAD to an amount in AZN, GBP or ZWD (values from http://www.xe.com/ at given times)

import java.text.DecimalFormat;
import java.util.Scanner;

public class Money
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat ("0.00");
		
		Scanner s = new Scanner(System.in);
		
		System.out.print ("Enter dollar amount: ");
		
		double d;
		d = s.nextDouble();
		
		double AZN = (d*1.25196);
		double GBP = (d*0.582654);
		double ZWD = (d*270.367);
		
		System.out.print ("Convert to (A)zerbaijani, (B)ritish, or (Z)imbabwean? ");
		
		String a; 
		
		a = s.next();
		a = a.toLowerCase();
		
		int ascii = a.charAt(0);
	
		if (ascii == 97)
			System.out.println ("The value in AZN is $" + twoPlaces.format(AZN) + " as of 13:42 local time on April 18th, 2017.");
		else if (ascii == 98)
			System.out.println ("The value in GBP is $" + twoPlaces.format(GBP) + " as of 13:58 local time on April 18th, 2017.");
		else if (ascii == 122)
			System.out.println ("The value in GBP is $" + twoPlaces.format(ZWD) + " as of 13:51 local time on April 18th, 2017.");
		else
			System.out.println ("Error.");
		
		s.close();	
		
	}
}
