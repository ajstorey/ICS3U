// Sentinel2.java
// Coded by: Aidan Storey on 05.08.17

import java.util.*;

public class Sentinel2
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		String phrase = "", exitWord = "exit";

		while (true == true)
		{
			System.out.print("Enter a phrase (type 'exit' to quit): ");
			phrase = s.nextLine();

			if (phrase.equals(exitWord))
				break;

			System.out.print("That phrase has " + phrase.length());
			System.out.println(" characters in it.\n");

		}

		s.close();

	}
}