// Operations.java
// Coded by: Aidan Storey on 03.07.17

import java.util.*;

public class Operations1
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		double a, b;
		
		System.out.println("Enter two decimal numbers, each separated by a space: ");
		
		a = s.nextDouble();
		b = s.nextDouble();
		
		System.out.println("Their sum is " + (a+b) + "."); 
		System.out.println("Their difference is " + (a-b) + "."); 
		System.out.println("Their product is " + (a*b) + "."); 
		
		 s.close(); 
	}
}
