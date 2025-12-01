// PI_Mystery_1.java
// Coded by: Aidan Storey on 02.24.17

import java.text.DecimalFormat;

public class PI_Mystery_1
{
	public static void main(String[] args)
	{
		DecimalFormat fivePlaces = new DecimalFormat (".00000");
		
		double x;
		x = (1 + 1/Math.PI);
		
		double y;
		y = (Math.PI + 1);
		
		double ANS = (Math.pow(x, y));
		
		System.out.println("(1 + 1/PI) ^ (PI + 1) is approximately equal to " + fivePlaces.format(ANS) + ".");
		
	}
	
}
