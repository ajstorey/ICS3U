// AlphaNumeric.java
// Coded by: Aidan Storey on 04.03.17

import java.util.Scanner;

public class AlphaNumeric
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print ("Enter a letter: ");
		
		String a;
		a = s.next();
		
		int ascii = a.charAt(0);
		System.out.println(ascii);
		
		if ((ascii >= 48 && ascii <= 57) || (ascii >= 65 && ascii <= 90) || (ascii >= 97 && ascii <= 122))
			System.out.println("This is an alpha numeric number.");
		else
			System.out.println("This is not an alpha numeric number.");
		
		s.close();
	}
}