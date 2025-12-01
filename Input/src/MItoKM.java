// MItoKM.java
// Coded by: Aidan Storey on 03.07.17

import java.util.*;
import java.text.DecimalFormat;

public class MItoKM
{
	public static void main(String[] args)
	{
		DecimalFormat fivePlaces = new DecimalFormat (".00000");
		
		Scanner s = new Scanner (System.in);
		double a, b;
		
		System.out.println("Enter the distance in miles: ");
		
		a = s.nextDouble();
		
		b = a*1.609344 ;
		
		System.out.println("The distance is equal to " + (fivePlaces.format(b)) + " kilometres."); 
		
		 s.close(); 
	}
}
