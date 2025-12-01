// FirstAndLast.java
// Coded by: Aidan Storey on 05.17.17

import java.text.DecimalFormat;
import java.util.*;

public class Operations
{
	public static void main(String[] args)
	{
		DecimalFormat fourPlaces = new DecimalFormat ("0.0000");
		
		Scanner s = new Scanner (System.in);
		
		System.out.print("Enter an angle in degrees: ");
		
		int degrees = s.nextInt();
		
		double rad = Math.toRadians(degrees);
		
		System.out.println(rad);
		
		double sin = Math.sin(rad);
		double cos = Math.cos(rad);
		double tan = Math.tan(rad);
		
		System.out.println("sin (" + degrees + ") = " + fourPlaces.format(sin) + ".");
			
		
		System.out.println("cos (" + degrees + ") = " + fourPlaces.format(cos) + ".");
	
	
		System.out.println("tan (" + degrees + ") = " + fourPlaces.format(tan) + ".");
		
		s.close();
		
	}
}
