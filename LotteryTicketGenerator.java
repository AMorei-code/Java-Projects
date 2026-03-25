/*
	 * Name: Arctos Morei
	 * Class: CS 1150 (Tues/Thurs)
	 * Due: Feb 26, 2026
	 * Description: Assignment #5
	 * This program generates 1 - 15 lottery tickets and gives each of them
	 * a winning number, then generates 3 random numbers to run against the 
	 * winning number to determine if the ticket is a winner or loser. 
	 */

	import java.util.Scanner;


	public class LotteryTicketGenerator {

		public static void main(String[] args) {

			
			// Part 1 - Get user input for ticket #'s
			
			System.out.println();
			System.out.println("Happy Go Lucky Scratch Ticket Game");
			System.out.println();
			System.out.print("How many tickets would you like (1 to 15)? : ");
			
			Scanner input = new Scanner(System.in);
			
			int numOfTickets = input.nextInt();
			
			// Validate that the user chose a valid number, and if not, continue prompting until they do
			
			while (numOfTickets > 15 || numOfTickets < 1) {
				System.out.println();
				System.out.println(numOfTickets + " is not a valid number of tickets. Please re-enter.");
				System.out.println();
				System.out.print("How many tickets would you like (1 to 15)? : ");
				numOfTickets = input.nextInt();
			} // while loop
			
			
			// Part 2 - Generate a winning number and 3 scratch numbers
			
			System.out.println();
			System.out.println();
			System.out.println("Generating Scractch Tickets...and the results are!");
			System.out.println();
			System.out.println();
			System.out.printf("%s\t%s\t\t%s\t\t%s\n","Ticket","    Outcome","Winning #", "Scratch Ticket Numbers");
			System.out.println();
			System.out.println("-----------------------------------------------------");
			System.out.println();
			
			int numOfWinners = 0;
			
			// Generate numbers
			for (int i = 1; i <= numOfTickets; i++) {
				
				int winningNumber = (int)(1 + Math.random() * 30);
				int scratchNum1 = (int)(1 + Math.random() * 30);
				int scratchNum2 = (int)(1 + Math.random() * 30);
				int scratchNum3 = (int)(1 + Math.random() * 30);
				
				System.out.printf("%s\t", i);
				System.out.print("    ");
				
				// Determine if this ticket is a winner
				
				if (scratchNum1 == winningNumber || scratchNum2 == winningNumber || scratchNum3 == winningNumber) {
					numOfWinners++;
					System.out.print("Winner");
				} // if
				
				else {
					System.out.print("Loser");
				} // else

				// Print out results
				System.out.printf("\t\t%s\t\t\t%s\t%s\t%s\n", winningNumber, scratchNum1, scratchNum2, scratchNum3 );
				System.out.println();

				
			} // for loop
			
			
			// Part 3 - Statistics
			
			// Calculate the probability of winning based on the results of the above
			double winningProbability = ((double)numOfWinners / (double)numOfTickets) * 100; 
					
			// Display results
			System.out.println();
			System.out.println();
			System.out.println("Number of scratch tickets: " + numOfTickets);
			System.out.println();
			System.out.println("Number of winning tickets: " + numOfWinners);
			System.out.println();
			System.out.print("Probability of winning: ");
			System.out.printf("%.5f", winningProbability);
			System.out.println("%");
			
			
		} // Main

	} // LotteryTicketGenerator Class


