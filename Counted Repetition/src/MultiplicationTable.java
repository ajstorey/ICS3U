// MultiplicationTable.java
// Coded by: Aidan Storey on 04.28.17

import java.util.*;

public class MultiplicationTable
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print ("Please enter a number between 1 and 12: ");
		int n = s.nextInt();
		int x = 0;
		
		if ((n < 1) || (n > 12))
			System.out.println ("Error, please enter a number between 1 and 12.");
					
		else
		{
			for (int j = 0; j < n; j++)
			{
				System.out.println("");
				
				x = x + 1;
				
				for (int i = 0; i < n; i++)
				{
					System.out.print ("" + ((i+1)*x) + "\t");
				}
			}
		}
		
		s.close();
	}
}
