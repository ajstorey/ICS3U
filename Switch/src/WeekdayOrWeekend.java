// WeekdayOrWeekend.java
//Coded by: Aidan Storey on 04.06.17

import java.util.Scanner;

public class WeekdayOrWeekend
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		int day = 0;

		 System.out.print ("Enter a day: ");
		 day = s.nextInt();
		 
		 switch (day)
		 {
		 case 1: System.out.println ("This is a weekend day."); break;
		 case 2: System.out.println ("This is a week day."); break;
		 case 3: System.out.println ("This is a week day."); break;
		 case 4: System.out.println ("This is a week day."); break;
		 case 5: System.out.println ("This is a week day."); break;
		 case 6: System.out.println ("This is a week day."); break;
		 case 7: System.out.println ("This is a weekend day."); break;
		 default: System.out.println ("Error."); break;
		 }
		 s.close();
	}
}
