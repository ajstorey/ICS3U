// CylinderSurfaceArea.java
// Coded by: Aidan Storey on 02.16.17

import java.text.*;

public class CylinderSurfaceArea
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat (".00");
		
		double x = ((2)*(Math.PI)*(Math.pow(2.3, 2)) + ((2)*(Math.PI)*(2.3)*(4.5)));
		
		System.out.println("The surface area of a cylinder, with");
		System.out.println("radius = 2.3mm and height = 4.5 mm,");
		System.out.println("is " + (twoPlaces.format(x) + " mm squared."));
		
	}
	
}
