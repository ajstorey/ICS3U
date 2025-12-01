// Lotto649.java
// Coded by: Aidan Storey on 03.21.17

import java.util.*;

public class Lotto649
{
	public static void main(String[] args)
	{
		Random g = new Random();
		
		int a, b, c, d, e, f;
		
		a = g.nextInt(49)+1;
		b = g.nextInt(49)+1;
		c = g.nextInt(49)+1;
		d = g.nextInt(49)+1;
		e = g.nextInt(49)+1;
		f = g.nextInt(49)+1;
		
		System.out.println ("Quick Pick for Lotto 6/49");
		System.out.println ("-------------------------");
		System.out.println ("" + a + "  " + b + "  " + c + "  " + d + "  " + e + "  " + f);

	}
}
