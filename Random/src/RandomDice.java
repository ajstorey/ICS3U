// RandomDice.java
// Coded by: Aidan Storey on 03.21.17

import java.util.*;

public class RandomDice
{
	public static void main(String[] args)
	{
		Random g = new Random();
		
		int a, b, c;
		
		a = g.nextInt(6)+1;
		b = g.nextInt(6)+1;
		c = a+b;
		
		System.out.println ("Die #1: You rolled a " + a + ".");
		System.out.println ("Die #2: You rolled a " + b + ".");
		System.out.println ("In total, you rolled a " + c + ".");
	}
}
