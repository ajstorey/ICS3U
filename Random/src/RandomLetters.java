// RandomLaters.java
// Coded by: Aidan Storey on 05.17.17

import java.util.*;

public class RandomLetters
{
	public static void main(String[] args)
	{
		Random g = new Random();
		Scanner s = new Scanner (System.in);
		
		System.out.print ("How many random letters do you want? ");
		
		int a = s.nextInt(); 
		
		char b;
		
		System.out.print ("> ");
		
		for (int i = 0; i < a; i++)
		{
			b = (char) ((char) g.nextInt(26) + (char) 65); 
			System.out.print (b);
		}
		
		s.close();
	}
}
