// ProperLotto649.java
// Coded by: Aidan Storey on 05.17.17

import java.util.*;

public class TestLotto
{
	public static void main(String[] args)
	{
		System.out.println ("Quick Pick for Lotto 6/49");
		System.out.println ("-------------------------");
			
		 ArrayList<Integer> list = new ArrayList<Integer>();
		 
	        for (int i=0; i<49; i++) 
	        {
	            list.add(new Integer(i));
	        }
	        
	        Collections.shuffle(list);
	        
	        for (int i=0; i<6; i++) 
	        {
	            System.out.print(list.get(i));
	            System.out.print("  ");
	        }
	        
	}
}