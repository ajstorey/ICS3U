// AreaCode.java
// Coded by: Aidan Storey on 03.21.17

import java.util.*;

public class AreaCode
{
	public static void main(String[] args)
	{
		Random g = new Random();
		
		int a, b, c;
		
		a = g.nextInt(10);
		b = g.nextInt(10);
		c = g.nextInt(10);
		
		System.out.println ("A random are code is: " + a + b + c);
	}
}
