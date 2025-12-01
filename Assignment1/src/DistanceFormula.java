// TempConvert.java
// Coded by: Aidan Storey on 03.01.17

//  (-15, -8) and (33, 47)

import java.text.DecimalFormat;

public class DistanceFormula
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat (".00");
		
		int x1 = -15;
		int x2 = 33;
		int y1 = -8;
		int y2 = 47;
		
		double d = ((Math.sqrt((Math.pow((x2-x1), 2)) + (Math.pow((y2-y1),2)))));
				
		System.out.println("The distance between (-15, -8) and (33, 47) is " + twoPlaces.format(d) + " units.");

	}
}
