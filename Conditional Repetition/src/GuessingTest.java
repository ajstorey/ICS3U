import java.util.*;

public class GuessingTest
{
	public static void main(String[] args) 
	{
	    Scanner input = new Scanner(System.in);
	    Random rand = new Random();
	    
	    int numtoguesses = rand.nextInt(1000) + 1;
	    int counter = 0;
	    int guess = -1;
	    
	    boolean playing = true;

	    while(playing) 
	    {

	      while (guess != numtoguesses) 
	      {
	        System.out.print ("|" + numtoguesses + "|" + " Guess the right number: ");
	        guess = input.nextInt();
	        counter = counter + 1;

	        if (guess == numtoguesses)
	            System.out.println ("YOU WIN!");
	        else if (guess < numtoguesses)
	            System.out.println ("You're too cold!");
	        else if (guess > numtoguesses)
	            System.out.println ("You're too hot!");
	      }
	    
	    System.out.println ("It took you " + counter + " guess(es) to get it correct"); 
	    
	    System.out.println("Do you wish to play again? Y/N");
	    
	    String answer = input.next();
	    playing = answer.equalsIgnoreCase("y");
	    counter = 0;
	    guess = -1;   
	    numtoguesses = rand.nextInt(1000) + 1; 
	    
	    }
	    input.close();
	} 
}

