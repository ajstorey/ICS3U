// IPConverter.java
// Coded by: Aidan Storey on 04.18.17
// Converts IP address to decimal format

import java.text.DecimalFormat;
import java.util.*;

public class IPConverter
{
	public static void main(String[] args)
	{
		DecimalFormat allPlaces = new DecimalFormat ("0");
		
		Scanner s = new Scanner(System.in);
		
		System.out.print ("Enter IP address to convert (separate entries with a space): ");
		
		int a, b, c, d;
		
		a = s.nextInt();
		b = s.nextInt();
		c = s.nextInt();
		d = s.nextInt();
		
		double conversion = ((Math.pow(2, 24))*a) + ((Math.pow(2, 16)*b) + ((Math.pow(2, 8)*c)+d));
		
		System.out.print ("Browse to http://" + allPlaces.format(conversion)  + " and have fun!");
		
		s.close();
	}
}
