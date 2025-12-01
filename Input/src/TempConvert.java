// Operations.java
// Coded by: Aidan Storey on 03.07.17

import java.util.*;
import java.text.DecimalFormat;

public class TempConvert
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat (".00");
		
		Scanner s = new Scanner (System.in);
		double a, b;
		
		System.out.println("Enter the temperature in Fahrenheit: ");
		
		a = s.nextDouble();
		
		b = 5*(a - 32)/9;
		
		System.out.println("The temperature is equal to " + (twoPlaces.format(b)) + " Degrees Celsius."); 
		
		 s.close(); 
	}
}
