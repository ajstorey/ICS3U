// HyperCubeSliceSurface.java
// Coded by: Aidan Storey on 02.21.17

import java.text.*;

public class HyperCubeSliceSurfaceArea
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat (".00");
		
		double x = ((7*7)+(4*4)+4*((4+7)*(1.5))/2);
		
		System.out.println("The surface area of a Hyper Cube Slice, of");
		System.out.println("outside cube dimensions: 7 x 7 x 7 and inside cube dimensios: 3 x 3 x 3,");
		System.out.println("is " + (twoPlaces.format(x) + " cm squared."));
		
		//1.5 cm 
		//98.00cm^3
	}
	
}