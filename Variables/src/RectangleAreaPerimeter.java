// Rectangle.java
// Coded by: Aidan Storey on 02.22.17

import java.text.*;

public class RectangleAreaPerimeter
{
	public static void main(String[] args)
	{
		DecimalFormat fourPlaces = new DecimalFormat (".0000");
		DecimalFormat onePlace = new DecimalFormat (".0");
		
		double length, width, perimeter, area;
		
		length = 10.81;
		width = 16.49;
		perimeter = 2*length + 2 * width;
		area = length * width;
				
		System.out.println("Length is 10.81 cm, Width is 16.49 cm.");
		System.out.println("Area is " + (fourPlaces.format(area) + "cm squared."));
		System.out.println("Perimeter is " + (onePlace.format(perimeter) + " cm."));
		
	}

}
