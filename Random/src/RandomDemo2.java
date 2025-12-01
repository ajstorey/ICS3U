// RandomDemo2.java
// Coded by: Aidan Storey on 03.21.17

import java.util.*;

public class RandomDemo2
{
	public static void main(String[] args)
	{
		Random g = new Random(); 		// create a new PRNG

		 int a = g.nextInt(20) - 10;
		 float b = g.nextFloat();

		 float c = g.nextFloat() * 6;
		 int d = (int) c + 1; 			// 'd' is based on the answer for 'c'

		 System.out.println ("A random number between -10 and 9: \t\t" + a);
		 System.out.println ("A random number between 0.0 and 1.0: \t\t" + b);
		 System.out.println ("A random number between 0.0 and 5.999999: \t" + c);
		 System.out.println ("A random number between 1 and 6: \t\t" + d);
	}
}
