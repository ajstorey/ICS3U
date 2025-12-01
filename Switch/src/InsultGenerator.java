// InsultGenerator.java
// Coded by: Aidan Storey on 04.06.17

import java.util.*; 

public class InsultGenerator
{
	public static void main(String[] args)
	{
		Random n = new Random();
		
		int a;
		
		a = n.nextInt(5)+1;
		
		System.out.println("Random Shakespearean Insult Generator v1.0");
		System.out.println("==========================================");
		
		switch (a)
		 {
		 case 1: System.out.println ("Thine face is not worth sunburning."); break;
		 case 2: System.out.println ("I am sick when I do look on thee."); break;
		 case 3: System.out.println ("Thou art as fat as butter."); break;
		 case 4: System.out.println ("Your brain is as dry as the remainder biscuit after voyage."); break;
		 case 5: System.out.println ("Thou jarring unwash'd apple-john!"); break;
		 default: System.out.println ("Error."); break;
		 }
	}
}
