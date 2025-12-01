// NestedChoiceA.java
// Coded by: Aidan Storey on 03.27.17

import java.util.*; 

public class NestedChoiceA
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 int num = 0;

		 System.out.print ("Enter a number: ");
		 num = s.nextInt();

		 if (num < 100)
		 {
		 if (num > 50)
			 System.out.println ("Number is between 51 and 99 inclusive."); 
		 }
		 
		 s.close();
	}
}
