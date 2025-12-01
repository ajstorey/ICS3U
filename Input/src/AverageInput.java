// Average Input.java
// Coded by: Aidan Storey on 03.06.17

import java.util.*;

public class AverageInput
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		int a, b, c;
		
		System.out.println("Enter three integers, separated by a space: ");
		
		a = s.nextInt();
		b = s.nextInt();
		c = s.nextInt();
		
		System.out.println("Their average is " + ((a+b+c)/3) + "."); 
		
		 s.close(); 
	}
}
