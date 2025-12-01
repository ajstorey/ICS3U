//Quadraticizer.java
// Coded by: Aidan Storey on 05.17.17

import java.util.Scanner;

public class Quadraticizer
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print("Enter the values for a, b and c: ");
		
		int a = s.nextInt();
		int b = s.nextInt();
		int c = s.nextInt();
		
		System.out.print("Enter the value for x: ");
		double x = s.nextDouble();
		
		double y = (a*Math.pow(x, 2) + (b*x) + c);
		System.out.print("The value of y is: " + y + ".");
	
		s.close();
	}
}
