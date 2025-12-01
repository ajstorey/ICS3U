import java.util.*;

public class Test
{
	
		public static void main (String[] args)
		 {
			 Scanner s = new Scanner (System.in);
			 String a, b;
			
			 System.out.print ("Word A: ");
			 a = s.next();
			 
			 System.out.print ("Word B: ");
			 b = s.next();
			
			 if (a.equals(b))
				 System.out.println ("A and B are the same word.");
			 
			 s.close();
			 }
		}