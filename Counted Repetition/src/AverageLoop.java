// AverageLoop.java
// Coded by: Aidan Storey on 04.26.17

import java.util.*;

public class AverageLoop
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		int numTimes = 3, total = 0;
		double avg = 0.0;
		
		for (int i = 0; i < numTimes; i++)
		{
			System.out.print ("Please enter an integer: ");
			total = total + s.nextInt();
		}
		
		avg = (double)total / numTimes;
		System.out.println ("\nTheir average is " + avg);
		
		s.close();
	}
}