// ProperLotto649.java
// Coded by: Aidan Storey on 05.17.17

import java.util.*;

public class ProperLotto649_Master
{
	public static void main(String[] args)
	{
		Random g = new Random();
		
		int a, b, c, d, e, f, count, masterCount;
		
		boolean play;
		
		masterCount = 0;		
		a = 0;
		b = 0;
		c = 0;
		d = 0;
		e = 0;
		f = 0;
		count = 100;
		
		long startTime = System.nanoTime();
		while (count > 1)
		{
		
			a = 0;
			b = 0;
			c = 0;
			d = 0;
			e = 0;
			f = 0;
			
			count = 0;
			play = true;
			masterCount++;
			
			while (play == true)
			{
				a = g.nextInt(49) + 1;
				b = g.nextInt(49) + 1;
				c = g.nextInt(49) + 1;
				d = g.nextInt(49) + 1;
				e = g.nextInt(49) + 1;
				f = g.nextInt(49) + 1;
				
				count++;
				
				if ((a!=b) && (a!=c) && (a!=d) && (a!=e) && (a!=f) && (b!=c) && (b!=d) && (b!=e) && (b!=f) && (c!=d) 
						&& (c!=e) && (c!=f) && (d!=e) && (d!=f) && (e!=f) && (a<b) && (b<c) && (c<d) && (d<e) && (e<f))
				{
					play = false;
				}
			}
			
			
			// guess?
			//System.out.println ("\nIt took " + count + " iteration(s).");
		}
		
		long endTime = System.nanoTime();
		long duration = (endTime - startTime);
		
		System.out.println ("Took " + duration / 1000000 + " ms.\n");
		
		System.out.println ("Quick Pick for Lotto 6/49");
		System.out.println ("-------------------------");
		System.out.println ("" + a + "  " + b + "  " + c + "  " + d + "  " + e + "  " + f);
		
		System.out.println("\nIt took " + masterCount + " iteration(s).");
	}        
}

