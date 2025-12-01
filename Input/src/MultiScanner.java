// MultiScanner.java
// Coded by: Aidan Storey on 03.06.17

import java.util.*;

public class MultiScanner
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		int a, b, c;
		
		System.out.print("Enter 3 integers, each separated by a space: ");
		a = s.nextInt();
		b = s.nextInt();
		c = s.nextInt();
		
		System.out.println("You entered the numbers " + a + " " + b + " " + c + ".");
		
		 s.close(); 
	}
}
