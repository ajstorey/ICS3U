// SimpleScanner.java
// Coded by: Aidan Storey on 03.06.17

import java.util.*;

public class SimpleScanner
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		int num;
		
		System.out.print("Enter an integer: ");
		num = s.nextInt();
		
		System.out.println("You entered the number " + num + ".");
		
		 s.close(); 
	}
}
