// RandomDemo.java
// Coded by: Aidan Storey on 03.21.17

import java.util.*;

public class RandomDemo
{
	public static void main(String[] args)
	{
		Random g = new Random(); 		// create a new PRNG
										// (pseudo random number generator)

		int a, b, c; 					// declare variables

		a = g.nextInt (6); 				// ask generator for next integer between 0 and 5
		b = g.nextInt (10);				// ask generator for next integer between 0 and 9

		c = g.nextInt (10) + 1; 		// ask generator for next integer between 0 and 9
		 								// but add 1 to it so the range is between 1 and 10

		 System.out.println ("A random number between 0 and 5: \t" + a);
		 System.out.println ("A random number between 0 and 9: \t" + b);
		 System.out.println ("A random number between 1 and 10: \t" + c); 
		 	 
	}
}
