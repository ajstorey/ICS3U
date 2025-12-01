// GuessingGame.java
// Coded by: Aidan Storey on 05.08/09.17

import java.util.*;

public class GuessingGame
{
	public static void main(String[] args)
	{
		Scanner s = new Scanner(System.in);
		Random g = new Random();

		@SuppressWarnings("unused")
		String x;

		int n = 0;
		int guess = -1;
		int count = 0;
		int maxguess = 0;
		int best = 0;
		int worst = 0;

		boolean playing = true;
		boolean gak = true;

		System.out.println("-- Number Guess v1.0 - v1.5 -- ");

		while (playing)
		{
			System.out.println("");
			System.out.println("Difficulty Select");
			System.out.println("=========================");
			System.out.print("1) Easy 2) Medium 3) Hard\t\t" + ": ");

			int difficulty = 0;
	
	
			while (difficulty != 1 && difficulty != 2 && difficulty != 3)
			{
				try
				{
					difficulty = s.nextInt();
					
					if (difficulty == 1)
					{
						n = 100;
						maxguess = 5;
					}
					
					else if (difficulty == 2)
					{
						n = 1000;
						maxguess = 10;
					}
					
					else if (difficulty == 3)
					{
						n = 10000;
						maxguess = 20;
					}
	
					else
					
					System.out.print("Please enter 1, 2 or 3\t\t\t: ");
				}
				
				catch (Exception e)
				{
					System.out.print("");
					System.out.print("Please enter 1, 2 or 3\t\t\t: ");
					
					difficulty = -1;
					x = s.nextLine();
					
				}
				
			}

			System.out.println("");

			System.out.print("I'm feeling lucky? (y/n)\t\t: ");

			String lucky = "";

			lucky = s.next();

			if (lucky.equals("y"))
				maxguess = 1;
			else
			{
				System.out.println("");
				System.out.print("Turn on max guess mode? (y/n)\t\t: ");
				String ans = "";

				ans = s.next();

				if (ans.equals("n"))
					gak = false;
			}

			int number = g.nextInt(n) + 1;

			if (best == 0 && worst == 0)
			{
				System.out.println("");
				System.out.println("Best Score\t\t: " + "null");
				System.out.println("Worst Score\t\t: " + "null");
			}

			else

			{
				System.out.println("");
				System.out.println("Best Score\t\t: " + best);
				System.out.println("Worst Score\t\t: " + worst);
			}

			System.out.println("");
			System.out.println("Random number between 1 and " + n + " selected." + " ");
			System.out.println(number);
			System.out.println("");

			while (guess != number && count < maxguess && gak == true)
			{
				System.out.print("Guess: ");
				count++;

				try
				{
					guess = s.nextInt();
					
					if ((Math.abs(number - guess) >= 1) && (Math.abs(number - guess) <= 5) && (difficulty == 1))
					{
						System.out.println("So Close");
						System.out.println("");
					}
				
				else if ((Math.abs(number - guess) >= 6) && (Math.abs(number - guess) <= 10) && (difficulty == 1))
				{
					System.out.println("Getting Closer");
					System.out.println("");
				}
				
				if ((Math.abs(number - guess) >= 60) && (Math.abs(number - guess) <= 100) && (difficulty == 2))
				{
					System.out.println("Getting Closer");
					System.out.println("");
				}
				else if ((Math.abs(number - guess) >= 10) && (Math.abs(number - guess) <= 50) && (difficulty == 2))
				{
					System.out.println("So close!");
					System.out.println("");
				}
				
				if ((Math.abs(number - guess) >= 600) && (Math.abs(number - guess) <= 1000 ) && (difficulty == 3))
				{
					System.out.println("Getting Closer");
					System.out.println("");
				}
				else if ((Math.abs(number - guess) >= 100) && (Math.abs(number - guess) <= 500) && (difficulty == 3))
				{
					System.out.println("So close!");
					System.out.println("");
				}
					
					if (guess > number)
					{
						System.out.println("Too high!");
						System.out.println("");
					}

					else if (guess < number)
					{
						System.out.println("Too low!");
						System.out.println("");
					}
				}

				catch (Exception e)
				{
					System.out.println("Invalid!");
					System.out.println("");

					guess = -1;
					x = s.nextLine();
				}
			}

			while (guess != number && gak == false)
			{
				System.out.print("Guess: ");
				count++;

				try
				{
					guess = s.nextInt();

					if ((Math.abs(number - guess) >= 1) && (Math.abs(number - guess) <= 5) && (difficulty == 1))
						{
							System.out.println("So Close");
							System.out.println("");
						}
					
					else if ((Math.abs(number - guess) >= 6) && (Math.abs(number - guess) <= 10) && (difficulty == 1))
					{
						System.out.println("Getting Closer");
						System.out.println("");
					}
					
					if ((Math.abs(number - guess) >= 60) && (Math.abs(number - guess) <= 100) && (difficulty == 2))
					{
						System.out.println("Getting Closer");
						System.out.println("");
					}
					else if ((Math.abs(number - guess) >= 1) && (Math.abs(number - guess) <= 59) && (difficulty == 2))
					{
						System.out.println("So close!");
						System.out.println("");
					}
					
					if ((Math.abs(number - guess) >= 600) && (Math.abs(number - guess) <= 1000 ) && (difficulty == 3))
					{
						System.out.println("Getting Closer");
						System.out.println("");
					}
					else if ((Math.abs(number - guess) >= 1) && (Math.abs(number - guess) <= 599) && (difficulty == 3))
					{
						System.out.println("So close!");
						System.out.println("");
					}
					
					if (guess > number)
					{
						System.out.println("Too high!");
						System.out.println("");
					}

					else if (guess < number)
					{
						System.out.println("Too low!");
						System.out.println("");
					}
				}

				catch (Exception e)
				{
					System.out.println("Invalid!");
					System.out.println("");
					count--;
					guess = -1;
					x = s.nextLine();
				}
			}

			if (count <= maxguess && gak == true && guess == number)
			{
				System.out.println("Congratulations! You got it!");
				System.out.println("");
				{
					if (count == 1)
						System.out.println("It only took you 1 try.");

					else

						System.out.println("It took you " + count + " tries.");
				}
			}

			else if (count <= maxguess && gak == true)
			{
				System.out.println("You lost!");
				System.out.println("Sorry you have used all your guesses.");
				System.out.println("The random number was " + number + ".");
			}

			else if (gak == false)
			{
				System.out.println("Congratulations! You got it!");
				System.out.println("");
				{
					if (count == 1)
						System.out.println("It only took you 1 try.");

					else
						System.out.println("It took you " + count + " tries.");
				}
			}

			if (best == 0)
			{
				best = count;
			}

			if (worst == 0)
			{
				worst = count;
			}

			if (count < best)
			{
				best = count;
			}

			if (count > worst)
			{
				worst = count;
			}

			System.out.print("Play again? (y/n)\t\t: ");

			String answer = null;
			
			answer = s.next();
				
			playing = answer.equalsIgnoreCase("y");
			count = 0;
			guess = -1;

			number = g.nextInt(n) + 1;

			gak = true;
			
		}

		s.close();

	}
}