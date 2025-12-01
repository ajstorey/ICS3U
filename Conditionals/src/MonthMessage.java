// MonthMessage.java
// Coded by: Aidan Storey on 03.28.17

import java.util.*;

public class MonthMessage
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 String month;

		 System.out.print ("Enter a month: ");
		 month = s.next();
		 
		 month = month.toLowerCase(); 
		 
		 if (month.equals("may"))
			 System.out.println("Don't forget mother's day.");
		 else if (month.equals("june"))
			 System.out.println ("School is out!"); 
		 else 
			 System.out.println ("Sorry, no message available"); 
		 
		 s.close();
	}
}
