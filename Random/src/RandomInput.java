// RandomInput.java
// Coded by: Aidan Storey on 03.21.17

import java.util.*;

public class RandomInput
{
	public static void main(String[] args)
	{
		Random g = new Random();
		Scanner s = new Scanner (System.in);
		
		int a, b;
		
		System.out.println ("Enter an integer: ");
		
		b = s.nextInt();
		a = g.nextInt(b) + 1;
		
		System.out.println ("Your random number is: " + a);
		
		 s.close(); 
	}
}
