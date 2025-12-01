// Roots.java
// Coded by: Aidan Storey on 04.18.17
// Decides nature of roots for a quadratic

import java.util.*;

public class Roots
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		
		System.out.print ("Enter a, b, and c (each separated by a space): ");
		
		int a, b, c;
		
		a = s.nextInt();
		b = s.nextInt();
		c = s.nextInt();
		
		if (a == 0)
			System.out.println("There are no real roots.");
		
		else if (((Math.pow(b, 2)) - 4 * a * c) > 0)
			System.out.println("There are two roots.");
		
		else if (((Math.pow(b, 2)) - 4 * a * c) == 0)
			System.out.println("There is one root.");
		
		else if (((Math.pow(b, 2)) - 4 * a * c) < 0)
			System.out.println("There are no real roots.");
	
		else
			System.out.println("Error.");
		
		s.close();
	}
}
