// Product.java
// Coded by: Aidan Storey on 05.09.17

import java.text.DecimalFormat;
import java.util.*;

public class Product
{
	public static void main(String[] args)
	{
		DecimalFormat format = new DecimalFormat (".00");
		
		Scanner s = new Scanner (System.in);
		double input = 0;
		double product = 1;
		
		System.out.println ("-- Product v1.0 -- ");
		System.out.println ("");
		
		while (input !=  11001001 )
		{
			System.out.print ("Enter a number: ");
			input = s.nextDouble();
			
			if (input != 11001001)
			{
				product = input * product;
			
				System.out.println ("Product = " + format.format(product));
				System.out.println ("");
			}
		}
		
		System.out.println ("");
		System.out.println ("Thank you for using this program.");
		
		s.close();
	 }
	
	} 
