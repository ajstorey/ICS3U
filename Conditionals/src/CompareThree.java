// CompareThree.java
// Coded by: Aidan Storey on 04.03.17

import java.util.Scanner;

public class CompareThree
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		
		System.out.print ("Enter three integers, separated by a space: ");
		
		int num1;
		num1 = s.nextInt();
		
		int num2;
		num2 = s.nextInt();
		
		int num3;
		num3 = s.nextInt();
		
		if (num1 >= num2 && num2 >= num3)
			System.out.println("In ascending order, they are: " + num3 + " " + num2 + " " + num1);
		
		else if (num2 >= num1 && num1 >= num3)
			System.out.println("In ascending order, they are: " + num3 + " " + num1 + " " + num2);
		
		else if (num3 >= num1 && num1 >= num2)
			System.out.println("In ascending order, they are: " + num2 + " " + num1 + " " + num3);
		
		else if (num3 >= num2 && num2 >= num1)
			System.out.println("In ascending order, they are: " + num1 + " " + num2 + " " + num3);
		
		else if (num2 >= num3 && num3 >= num1)
			System.out.println("In ascending order, they are: " + num1 + " " + num3 + " " + num2);
		
		else if (num1 >= num3 && num3 >= num2)
			System.out.println("In ascending order, they are: " + num2 + " " + num3 + " " + num1);
		
		s.close();

	}
}
