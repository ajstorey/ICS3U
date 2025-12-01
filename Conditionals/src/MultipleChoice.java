// MultipleChoice.java
// Coded by: Aidan Storey on 03.27.17

import java.util.*; 

public class MultipleChoice
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 int num = 0;

		 System.out.print ("Please enter a number: ");
		 num = s.nextInt();

		 if ((num >= 90) && (num <= 100)) 
			 System.out.println ("Between 90 and 100");
		 
		 else if ((num >= 80) && (num < 90))
			 System.out.println ("Between 80 and 89");
		 
		 else if ((num >= 70) && (num < 80))
			 System.out.println ("Between 70 and 79");
		 
		 else if ((num == 50) || (num == 60))
			 System.out.println ("50 or 60");
		 
		 else if ((num >= 20) && (num <= 30) || (num == 33))
			 System.out.println ("Between 20 and 30, or equal to 33");
		 
		 else
			 System.out.println ("Outside of ranges/tests set above."); 
		 
		 s.close();
	}
}
