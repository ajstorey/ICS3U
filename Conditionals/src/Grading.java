// Grading.java
// Coded by: Aidan Storey on 03.28.17

import java.util.*;

public class Grading
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 int grade;

		 System.out.print ("Enter your grade in Gr. 11 Chemistry: ");
		 grade = s.nextInt();
		 
		 if (grade>100)
			System.out.println("Impossible grade.");
		 else if (grade < 0)
			 System.out.println("Impossible grade.");
		 else if (grade > 89)
			 System.out.println("A+");
		 else if (grade > 79)
			 System.out.println("A");
		 else if (grade > 69)
			 System.out.println("B");
		 else if (grade > 59)
		 	System.out.println("C");
		 else if (grade > 49)
		 	System.out.println("D");
		 else
			 System.out.println("F");

		 s.close();
	}
}
