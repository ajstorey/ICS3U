// NumberFormat.java
// Coded by: Aidan Storey on 02.16.17

import java.text.*;

public class SphereVolume
{
	public static void main(String[] args)
	{
		DecimalFormat onePlace = new DecimalFormat (".0");
		
		double x = ((4)*(Math.PI)*(Math.pow(5.28917, 3)/3));
				
		System.out.println("The volume of a sphere, with");
		System.out.println("radius = 5.28917cm,");
		System.out.println("is " + (onePlace.format(x) + " cm cubed."));
	}
	
}
