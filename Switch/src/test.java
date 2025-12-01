import java.util.Random;
import java.util.Scanner;

public class test
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner (System.in);
		Random g = new Random();
		
		String test;
		double a = g.nextDouble();
		test= s.nextLine();
		System.out.println(test + " " + a);
		
		s.close();
	}
}
