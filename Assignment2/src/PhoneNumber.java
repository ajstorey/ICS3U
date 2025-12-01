// PhoneNumber.java
// Coded by: Aidan Storey on 05.17.17
// Generates a random phone number for given parameters

import java.text.DecimalFormat;
import java.util.*;

public class PhoneNumber
{
	public static void main(String[] args)
	{
		DecimalFormat fourPlaces = new DecimalFormat ("0000");
		
		Random g = new Random();
		
		int first = 0;
		int second = 0;
		int third = g.nextInt(10000);
		
		int num1 = g.nextInt(4)+1;
		int num2 = g.nextInt(3)+1;
		int num3 = g.nextInt(3)+1;
		int num4 = g.nextInt(54)+555;
		int num5 = g.nextInt(27)+771;
		
		
		switch (num1)
		 {
			 case 1: first = 905; break;
			 case 2: first = 289; break;
			 case 3: first = 416; break;
			 case 4: first = 519; break;
			 default: System.out.println ("Error."); break;
		 }
		
		
		if (first == 905)
		
			switch (num2)
			 {
				 case 1: second = 354; break;
				 case 2: second = 732; break;
				 case 3: second = 788; break;
				 default: System.out.println ("Error."); break;
			 }
		
		else if (first == 289)
			
			switch (num3)
			 {
				 case 1: second = 213; break;
				 case 2: second = 218; break;
				 case 3: second = 224; break;
				 default: System.out.println ("Error."); break;
			 }
		
		else if (first == 416)
			
			second = num4;
		
		else if (first == 519)
			
		 {
			if (num5 == 771)
				second = 746;
			else
				second = num5;
		 }
			
		else
			
			System.out.println ("Error.");
	
		
		System.out.println ("A random phone number is (" + first + ")" + " " + second + "-" + fourPlaces.format(third) + ".");
		
	}
}
