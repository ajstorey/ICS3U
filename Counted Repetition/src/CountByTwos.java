// CountByTwos.java
// Coded by: Aidan Storey on 04.26.17

public class CountByTwos
{
	public static void main(String[] args)
	{
		//UP
		final int MAX = 50;
		
		for (int i = 0; i <= MAX; i = i + 2)
			System.out.print (i + " ");
		
		
		System.out.println ("");
		
		
		//DOWN
		final int MIN = 0;
		
		for (int i = 50; i >= MIN; i = i - 2)
			System.out.print (i + " ");

	}
}
