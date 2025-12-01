// DoExample.java
// Coded by: Aidan Storey on 05.05.17
import java.util.*;

public class DoExample
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		Random g = new Random();

		int number = g.nextInt(100) + 1;
		int guess;

		do
		{
			System.out.print ("Guess: ");
			guess = s.nextInt();
		}
		while (guess != number);
		
		s.close();
	}
} 