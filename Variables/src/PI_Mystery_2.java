// PI_Mystery_2.java
// Coded by: Aidan Storey on 02.24.17

public class PI_Mystery_2
{
	public static void main(String[] args)
	{
		double pi4, pi10;
		
		double a, b, c, d, e, f, g, h, i ,j;
		
		a = (1/Math.pow(1, 2));
		b = (1/Math.pow(2, 2));
		c = (1/Math.pow(3, 2));		
		d = (1/Math.pow(4, 2));
		
		e = (1/Math.pow(5, 2));
		f = (1/Math.pow(6, 2));
		g = (1/Math.pow(7, 2));
		h = (1/Math.pow(8, 2));
		i = (1/Math.pow(9, 2));
		j = (1/Math.pow(10, 2));
		
		pi4 = (Math.sqrt(6*(a+b+c+d)));
		
		pi10 = (Math.sqrt(6*(a+b+c+d+e+f+g+h+i+j)));
		
		System.out.println("Using only 4 terms in the formula says PI is equal to " + pi4 + ".");
		System.out.println("Using only 10 terms in the formula says PI is equal to " + pi10 + ".");
	}
	
}
