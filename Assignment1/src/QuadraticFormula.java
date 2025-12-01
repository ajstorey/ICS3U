// QuadraticFormula.java
// Coded by: Aidan Storey on 03.01.17

// a = -3, b = -2, c = 4

// Solves the quadratic equation -3x^2 - 2x + 4 using the quadratic formula.

import java.text.DecimalFormat;

public class QuadraticFormula
{
	public static void main(String[] args)
	{
		DecimalFormat fourPlaces = new DecimalFormat ("0.0000");
		
		int a = -3;
		int b = -2;
		int c = 4;
		
		double x1 = ((-b) + (Math.sqrt((Math.pow(b, 2))- (4*a*c))))/(2*a);
		double x2 = ((-b) - (Math.sqrt((Math.pow(b, 2))- (4*a*c))))/(2*a);
		
		System.out.println("The two solutions for x, are " + fourPlaces.format(x1) + " and " + fourPlaces.format(x2) + ".");

	}
}
