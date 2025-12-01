// TimeToSeconds.java
// Coded by: Aidan Storey on 03.07.17

import java.util.*;
import java.text.DecimalFormat;

public class TimeToSeconds
{
	public static void main(String[] args)
	{
		DecimalFormat zeroPlaces = new DecimalFormat ("0");
		
		Scanner s = new Scanner (System.in);
		double h, m, sec, d;
		
		System.out.println("Enter the duration (h m s): ");
		
		h = s.nextDouble();
		
		m = s.nextDouble();
		
		sec = s.nextDouble();
		
		d = (sec + (60*m) + (3600*h));
		
		System.out.println("The distance is equal to " + (zeroPlaces.format(d)) + " seconds."); 
		
		 s.close(); 
	}
}
