// HyperCubeSliceSurfaceArea.java
// Coded by: Aidan Storey on 02.21.17

import java.text.*;

public class YouMustBeNuts
{
	public static void main(String[] args)
	{
		DecimalFormat onePlaces = new DecimalFormat ("0.0");
		
		double x = (((3)*(Math.sqrt(3)))/2*(Math.pow(0.65, 2))*(0.35)-((Math.PI)*(Math.pow(0.4, 2)*(0.35))));
		
		System.out.println("The volume of a hexagonal nut, with");
		System.out.println("edges of length = 0.65 cm, height = 0.35 cm and internal bore radius = 0.4 cm");
		System.out.println("is " + (onePlaces.format(x) + " cm cubed."));
	}
	
}
