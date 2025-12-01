// RandomPassword.java
// Coded by: Aidan Storey on 05.17.17

import java.util.*;

public class RandomPassword
{
	public static void main(String[] args)
	{
		Random g = new Random();
		Scanner s = new Scanner (System.in);
		int count = 0;
		
		System.out.print("Your random password is: ");
		
		while (count < 8)
		{
			int ascii = g.nextInt(256); 
			
			if ((ascii >= 48 && ascii <= 57) || (ascii >= 65 && ascii <= 90) || (ascii >= 97 && ascii <= 122))
				{
					char c =  ((char)ascii);;
					count++;
					System.out.print (c);
				}
		}
		
		s.close();
		
	}
}