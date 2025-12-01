// IncomeTax.java
// Coded by: Aidan Storey on 03.28/29.17

import java.text.DecimalFormat;
import java.util.*;

public class IncomeTax
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		DecimalFormat twoPlaces = new DecimalFormat (".00");
		
		String name;
		
		 double income;
		
		System.out.print ("Enter your name: ");
		 	name = s.next();
		 
		System.out.print ("Enter your taxable income: ");
		 	income = s.nextDouble();
		 
		 double tax1 = income * 0.15;
		 double tax2 = ((42707 * 0.15) + ((income - 42707) * 0.22));
		 double tax3 = ((42707 * 0.15) + (42707 * 0.22) + ((income - 85414) * 0.26));
		 double tax4 = ((42707 * 0.15) + (42707 * 0.22) + (46992 * 0.26) + ((income - 132406) * 0.29));
		 
		 if (income < 0)
			 System.out.println ("You have negative income.");
		 else if (income <= 42707)
			 System.out.println ("" + name + ", you must pay $" + twoPlaces.format(tax1) + " in income taxes.");
		 else if (income <= 85414)
			 System.out.println ("" + name + ", you must pay $" + twoPlaces.format(tax2) + " in income taxes.");
		 else if (income <= 132406)
			 System.out.println ("" + name + ", you must pay $" + twoPlaces.format(tax3) + " in income taxes.");
		 else if (income > 132406)
		 	 System.out.println ("" + name + ", you must pay $" + twoPlaces.format(tax4) + " in income taxes.");
		 else
			 System.out.println("Error.");
		 
		 s.close();
	}
}