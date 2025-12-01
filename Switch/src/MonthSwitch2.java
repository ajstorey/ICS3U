// MonthSwitch.java
// Coded by: Aidan Storey on 04.06.17

import java.util.*; 

public class MonthSwitch2
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		 int month = 0, year = 0, numDays = 0;

		 System.out.print ("Enter the month #: ");
		 month = s.nextInt();

		 System.out.print ("Enter the year: ");
		 year = s.nextInt();

		 switch (month) {
		 case 1:
		 case 3:
		 case 5:
		 case 7:
		 case 8:
		 case 10:
		 case 12:
		 numDays = 31;
		 break;
		 case 4:
		 case 6:
		 case 9:
		 case 11:
		 numDays = 30;
		 break;
		 case 2:
		 if ( ((year % 4 == 0) && !(year % 100 == 0)) || (year % 400 == 0) )
		 numDays = 29;
		 else
		 numDays = 28;
		 break;
		 default:
		 System.out.println("Invalid month.");
		 break;
		 }
		 System.out.println("\nNumber of Days = " + numDays); 
		 
		 s.close();
	}
}
