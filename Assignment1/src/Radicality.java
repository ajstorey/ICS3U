// Radicality.java
// Coded by: Aidan Storey on 03.01.17

// Does a radical calculation.

import java.text.DecimalFormat;

public class Radicality
{
	public static void main(String[] args)
	{
		
	DecimalFormat fivePlaces = new DecimalFormat ("0.00000");
		
	double PI = (768)*(Math.sqrt(2-Math.sqrt(2+Math.sqrt(2+Math.sqrt(2+Math.sqrt(2+Math.sqrt(2+Math.sqrt(2+Math.sqrt(2+Math.sqrt(2+1))))))))));

	System.out.println("The result of the calculation is " + fivePlaces.format(PI) + ".");
	
	}
}
