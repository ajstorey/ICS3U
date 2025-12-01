// TempConvert.java
// Coded by: Aidan Storey on 02.28.17

// Converts a temperature in Celsius to Fahrenheit, and a temperature in Fahrenheit to Celsius.

import java.text.DecimalFormat;

public class TempConvert
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat (".00");
		
		double c = 17.8;
		
		double f = 111.1;
		
		double a = c * 1.8 + 32;
		
		double b = 5*(f - 32)/9;
		
		System.out.println("17.8 degrees Celsius = " + twoPlaces.format(a) + " degrees Fahrenheit.");
		System.out.println("111.1 degrees Fahrenheit = " + twoPlaces.format(b) + " degrees Celsius.");

	}

}
