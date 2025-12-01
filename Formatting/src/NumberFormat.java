// NumberFormat.java
// Coded by: Aidan Storey on 02.16.17

import java.text.*;												// needed for text formatting methods

public class NumberFormat
{
	public static void main(String[] args)
	{
		// three decimal places formatter
		DecimalFormat threePlaces = new DecimalFormat (".000");
		
		// two decimal places formatter (used for currency)
		DecimalFormat twoPlaces = new DecimalFormat (".00"); 	// Use # instead of zero to leave off trailing zeros
		
		System.out.println(twoPlaces.format(5.7*6.4));
		
		// declare two variables to hold decimal values
		double k = 4567;
		double j = 35.61092;
				
		System.out.println(threePlaces.format(k));
		System.out.println(threePlaces.format(j));
	}

}
