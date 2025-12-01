// Easter.java
// Coded by: Aidan Storey on 04.13.17
// Calculates the opening angle of a cone for given radius and height

import java.text.DecimalFormat;
import java.util.Scanner;

public class ConeAngle
{
	public static void main(String[] args)
	{
		DecimalFormat twoPlaces = new DecimalFormat ("0.00");
		
		Scanner s = new Scanner(System.in);
		
		System.out.print ("What is the height of the cone? ");
		double h;
		h = s.nextDouble();
		
		System.out.print ("What is the radius of the cone? ");
		double r;
		r = s.nextDouble();
		
		double theta = 2*Math.atan2(r, h);
		
		double degrees = (theta*180)/(Math.PI);
		
		System.out.println ("The opening angle of the cone is " + twoPlaces.format(degrees) + " degrees.");
		
		s.close();
	}
}
