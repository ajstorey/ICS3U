// SpecialCashRegister.java
//Coded by: Aidan Storey on 04.06.17

import java.text.DecimalFormat;
import java.util.Scanner;

public class SpecialCashRegister
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat ("0.00");
		
		Scanner s = new Scanner (System.in);
		int code;
		Double price;
		
		System.out.println ("Special Cash Register v1.0");
		System.out.println ("==========================");
		
		System.out.print ("Enter the item price: ");
		price = s.nextDouble();
		
		System.out.print ("Enter a code: ");
		code = s.nextInt();
		
		System.out.println ("");
		
		double discount1a = (price*0.10);
		double discount1b = (price - discount1a);
		double discount2a = (price*0.50);
		double discount2b = (price - discount2a);
		double discount3a = ((price*0.15) + 10);
		double discount3b;
		
		if (price<=10/0.85)
			discount3a = price;
			discount3b = 0;
		if (price>10/0.85)
			discount3b = (price-discount3a);
		
		switch (code)
		 {
			 case 1: System.out.println ("The discount at 10% is $" + twoPlaces.format(discount1a) + ".");
			 		 System.out.println ("The discounted price is $" + twoPlaces.format(discount1b) + "."); break;
			 case 2: System.out.println ("The discount at 50% is $" + twoPlaces.format(discount2a) + "."); 
			 		 System.out.println ("The discounted price is $" + twoPlaces.format (discount2b) + "."); break;
			 case 3: System.out.println ("The discount at 15% plus an extra $10 saving is $" + twoPlaces.format(discount3a) + ".");
		 		 	 System.out.println ("The disconted price is $" + twoPlaces.format(discount3b) + "."); break;
			 default: System.out.println ("Error, not a real code. Try numbers 1-3."); break;
		 }
		
		 s.close();
	}
}
