// Receipt.java
// Coded by: Aidan Storey on 02.14.17

public class Receipt
{
	public static void main(String[] args)
	{
		System.out.println ("NO FRILLS GROCERY STORE");
		System.out.println ("***********************");
		System.out.println ("\nDate: \tFebruary 14th, 2017");
		System.out.println ("Name: \tAidan Storey");
		System.out.println ("Phone:  (905) 123-4567");
		System.out.println ("\nQTY\tItem\t\tPrice ($)");
		
		for (int i = 0; i < 34; i++)
			System.out.print ("=");
		
		System.out.println ("\n1\tApplesauce\t$3.50");
		System.out.println ("3\tJars of peaches\t$2.00");
		
		for (int i = 0; i < 34; i++)
			System.out.print ("=");
		
		System.out.println ("\n\t\tTOTAL \t$9.50");
		
	}

}
