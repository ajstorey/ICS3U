// NorthernHemisphere.java
// Coded by: Aidan Storey on 02.28.17

// Calculates the volume of the Earth's Northern Hemisphere using its average radius.

import java.text.*;

public class NorthernHemisphere
{
	public static void main(String[] args)
	{
		DecimalFormat format = new DecimalFormat (".00");
				
		double a = 4;
		double b = 3;
		double x = (a/b)*(Math.PI)*(Math.pow(6371,3))/2;
		
		System.out.println ("The volume of earth's Northern Hemisphere is " + format.format(x) + " km cubed");

	}
}
