// NumberLists.java
// Coded by: Aidan Storey on 04.26.17

import java.text.DecimalFormat;

public class NumberLists
{
	public static void main(String[] args)
	{
		DecimalFormat allPlaces = new DecimalFormat ("0.#");
	
		final int MAX1 = 10;
		
		for (int i = 0; i <= MAX1; i = i + 1)
			System.out.print (i + " ");
		System.out.println ("");	
		
		
		final int MIN1 = 0;
		
		for (int i = 10; i >= MIN1; i = i - 1)
			System.out.print (i + " ");
		System.out.println ("");	
		
		
		final int MAX2 = 36;
		
		for (int i = 24; i <= MAX2; i = i + 2)
			System.out.print (i + " ");
		System.out.println ("");	
		
		
		final int MIN2 = 141;
		
		for (int i = 151; i >= MIN2; i = i - 2)
			System.out.print (i + " ");
		System.out.println ("");	
		
		
		final int MAX3 = 20;
		
		for (int i = -20; i <= MAX3; i = i + 5)
			System.out.print (i + " ");
		System.out.println ("");
		
		
		final double MIN3 = -6;
		
		for (double i = -1; i >= MIN3; i = i - 0.5)
			System.out.print (allPlaces.format(i) + " ");
		System.out.println ("");	
		
		
		final double MAX4 = 90;
		
		for (int i = 77; i <= MAX4; i = i + 1)
			System.out.print ((char)(i) + " ");
		System.out.println ("");	
		
		
		final double MIN4 = 65;
		
		for (int i = 76; i >= MIN4; i = i + -1)
			System.out.print ((char)(i) + " ");
		System.out.println ("");
		
		
		for (int i = 0; i <= 10; i ++)
		{
			System.out.print ("*" + " ");
		}
		System.out.println ("");
		
		
		for (int i = 0; i <= 7; i ++)
		{
			System.out.print ("# %" + " ");
		}
		
	}
}
