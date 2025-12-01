// Average.java
// Coded by: Aidan Storey on 03.01.17

// -2.1, -3.2, -4.3, 0, 0, 8.5, 7.6, 1, 1, 6.7, -8.

// Calculates the average off 11 numbers using variables.

import java.text.*;

public class Average
{
	public static void main(String[] args)
	{
		DecimalFormat onePlace = new DecimalFormat ("0.0");
		
		double a = -2.1;
		
		double b = -3.2;
		
		double c = -4.3;
		
		double d = 0;
		
		double e = 0;
		
		double f = 8.5;
		
		double g = 7.6;
		
		double h = 1;
		
		double i = 1;
		
		double j = 6.7;
		
		double k = -8;
		
		double AVG = (a + b + c + d + e + f + g + h + i +j + k)/11;
				
		System.out.println("The average of the list is " + onePlace.format(AVG) + ".");
		
	}
}
