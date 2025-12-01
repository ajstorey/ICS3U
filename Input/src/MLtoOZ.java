// MLtoOZ.java
// Coded by: Aidan Storey on 03.06.17

import java.util.*;

public class MLtoOZ
{

	public static void main(String[] args)
	{
		// 1 millilitre = 0.0338140227 US fluid ounces
		Scanner s = new Scanner (System.in);
		double ml, oz;
		
		System.out.println("mL -> oz Converter v1.0");
		System.out.println("-----------------------\n");
		
		System.out.println ("Enter the number of millilitres: ");
		ml = s.nextDouble();
		
		oz = ml * 0.0338140227;
		
		System.out.print("That's the same as " + oz + "US fluid ounces.");
		
		 s.close(); 
	}
}
