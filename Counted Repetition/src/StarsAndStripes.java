// MultiplicationTable.java
// Coded by: Aidan Storey on 05.01.17

import java.util.*;

public class StarsAndStripes
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print ("How many rows?: ");
		int rows = s.nextInt();
		
		if (rows >= 1)
		{
			for (int j = 0; j < rows; j++)
			{
				System.out.println("");
				
				for (int i = 0; i < j*2+1; i++)
				{
					System.out.print ("*");
				}
				
				System.out.print ("-");
			
				for (int l = rows*2; l > j*2+1; l--)
				{
					System.out.print ("*");
				}
			}
			
		}
		
		else
			
			System.out.println("Error. Enter a row number one or greater.");
			
		s.close();
	}
}
