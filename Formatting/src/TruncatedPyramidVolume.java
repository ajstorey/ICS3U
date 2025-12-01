// Truncated PyramidVolume.java
// Coded by: Aidan Storey on 02.16.17

import java.text.*;

public class TruncatedPyramidVolume
{
	public static void main(String[] args)
	{
		DecimalFormat threePlaces = new DecimalFormat (".000");
		
		double x = (((Math.pow(2, 2) + (2*4) + (Math.pow(4, 2)))*6)/3);
		
		System.out.println("The volume of a Truncated Pyramid, with");
		System.out.println("lower base = 4 m, upper base = 2m, and height = 6m,");
		System.out.println("is " + (threePlaces.format(x) + " m cubed."));
	}
	
}
