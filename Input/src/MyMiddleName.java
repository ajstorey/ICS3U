// MyMiddleName.java
// Coded by: Aidan Storey on 05.17.17

import java.util.Scanner;

public class MyMiddleName
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print("Enter your full name: ");
		
		String name = s.nextLine();
	
		String[] split = name.split(" ");
		
		System.out.print("Your middle name is " + split[1] + ".");

		s.close();
	}
}