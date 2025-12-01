// SecondsToTime.java
// Coded by: Aidan Storey on 03.07.17

import java.text.DecimalFormat;
import java.util.Scanner;

public class SecondsToTime
{
	public static void main(String[] args)
	{
		DecimalFormat zeroPlaces = new DecimalFormat ("0");
		
		Scanner s = new Scanner (System.in);
		double h, m, sec, x, a, b;
		
		System.out.println ("Enter the duration in seconds: ");
		
		x = s.nextDouble();
		
		a = x - (x % 3600);
	
		h = (a / 3600);
		
		b = x - (x % 60);
		
		m = (b / 60)-(60*h);
		
		sec = x - (h*3600)-(m*60);
		
		System.out.println("The distance is equal to " + (zeroPlaces.format(h)) + " hour(s), " + (zeroPlaces.format(m)) + " minute(s), and " + (zeroPlaces.format(sec)) + " second(s)."); 
		
		 s.close(); 
	}
}
