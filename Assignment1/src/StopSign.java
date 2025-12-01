// StopSign.java
// Coded by: Aidan Storey on 03.01.17

// Calculates the area of a stop sign with length 20 cm.

import java.text.DecimalFormat;

public class StopSign
{
	public static void main(String[] args)
	{
		DecimalFormat onePlace = new DecimalFormat ("0.0");
		
		int a = 20;
		
		double area = 2*(1+Math.sqrt(2))*Math.pow(a, 2);
		
		System.out.println("The surface area of the stop sign is " + onePlace.format(area) + " cm squared.");

	}
}
