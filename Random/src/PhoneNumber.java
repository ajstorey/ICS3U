// PhoneNumber.java
// Coded by: Aidan Storey on 05.17.17

import java.text.DecimalFormat;
import java.util.*;

public class PhoneNumber
{
	public static void main(String[] args)
	{
		//   i) the area code must be between 075 and 225, 
		//  ii) the nexr three digits must not be higher than 575, and 
		// iii) none of the last four digits can be a 7 or an 8. 
		
		DecimalFormat threePlaces = new DecimalFormat ("000");
		
		Random g = new Random();
		
		int first, second = 0;
		
		int ONE = 0;
		int TWO = 0;
		int THREE = 0;
		int FOUR = 0;
		
		first = g.nextInt(150) + 75;
		second = g.nextInt(576) + 1;
		
		int num1 = g.nextInt(8) + 1;
		int num2 = g.nextInt(8) + 1;
		int num3 = g.nextInt(8) + 1;
		int num4 = g.nextInt(8) + 1;
		
 		switch (num1)
		 {
			 case 1: ONE = 1; break;
			 case 2: ONE = 2; break;
			 case 3: ONE = 3; break;
			 case 4: ONE = 4; break;
			 case 5: ONE = 5; break;
			 case 6: ONE = 6; break;
			 case 7: ONE = 9; break;
			 case 8: ONE = 0; break;
			 
			 default: System.out.println ("Error."); break;
		 }
 		
 		switch (num2)
		 {
			 case 1: TWO = 1; break;
			 case 2: TWO = 2; break;
			 case 3: TWO = 3; break;
			 case 4: TWO = 4; break;
			 case 5: TWO = 5; break;
			 case 6: TWO = 6; break;
			 case 7: TWO = 9; break;
			 case 8: TWO = 0; break;
			 
			 default: System.out.println ("Error."); break;
		 }
 		
 		switch (num3)
		 {
			 case 1: THREE = 1; break;
			 case 2: THREE = 2; break;
			 case 3: THREE = 3; break;
			 case 4: THREE = 4; break;
			 case 5: THREE = 5; break;
			 case 6: THREE = 6; break;
			 case 7: THREE = 9; break;
			 case 8: THREE = 0; break;
			 
			 default: System.out.println ("Error."); break;
		 }
 		
 		switch (num4)
		 {
			 case 1: FOUR = 1; break;
			 case 2: FOUR = 2; break;
			 case 3: FOUR = 3; break;
			 case 4: FOUR = 4; break;
			 case 5: FOUR = 5; break;
			 case 6: FOUR = 6; break;
			 case 7: FOUR = 9; break;
			 case 8: FOUR = 0; break;
			 
			 default: System.out.println ("Error."); break;
		 }
 		
		String third = "" + ONE + TWO + THREE + FOUR;
		System.out.println ("A random phone number is (" + threePlaces.format(first) + ")" + " " + threePlaces.format(second) + "-" + third + ".");
		
	}
}
