// RandomLaters.java
// Coded by: Aidan Storey on 03.31.17

import java.util.*;

public class EvenOrOdd
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print ("Enter a single integer: ");
		int num;
		num = s.nextInt();
		
		double a = num % 2;
		
		if (num == 0)
			System.out.println (num + " is neither odd or even.");
		else if (a == 0)
			System.out.println (num + "  is even.");
		else
			System.out.println (num + " is odd.");
		
		s.close();
	}
}
