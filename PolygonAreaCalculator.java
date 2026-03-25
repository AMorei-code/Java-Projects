/*
 * Name: Arctos Morei
 * Class: CS 1150 (Tues/Thurs)
 * Due: March 12, 2026
 * Description: Assignment #7
 * This program takes an input from the user on whether they want to
 * calculate the area of a pentagon, hexagon, or polygon.
 * It then calculates the area of the shape and returns the area to the user.
 */


import java.util.Scanner;

public class PolygonAreaCalculator {
	
	// initialize scanner for user input
	Scanner input = new Scanner(System.in);

	
	// main method that calls the other methods 
	// in order to calculate the area of the specified shapes.
	public static void main(String[] args) {
		
		// initialize scanner for user input within Main
		Scanner input = new Scanner(System.in);
		
		// Declare constants 
		final int PENTAGON = 1;
		final int HEXAGON = 2;
		final int POLYGON = 3;
		final int QUIT = 4;
		
		// Initialize side variable
		double side = 0.0;

		// Display Welcome Message
		System.out.println("***********************************");
		System.out.println("Welcome to the Geometry Program");
		System.out.println("***********************************");
		
		// Calling getShape method to get the user's desired shape 
		// or if the user wants to quit
		int shape = getShape(input);
		
		// As long as the user doesn't enter 4, the program will run
		// otherwise, it will display the end message and end the program
		while (shape != QUIT) {
			
			// Prompt user to enter a side length
			System.out.println();
			System.out.print("Enter the length of a side: ");
			side = input.nextDouble();
			System.out.println();
			
			// initializing area variable
			double area; 
			
			// switch statement to determine which shape method to run
			switch (shape) {
			
			// If the user enters 1
			case PENTAGON: area = pentagonArea(side); System.out.printf("%s%.2f\n", "Pentagon Area = ", area); System.out.println(); break;
			
			// If the user enters 2
			case HEXAGON: area = hexagonArea(side); System.out.printf("%s%.2f\n", "Hexagon Area = ", area); System.out.println(); break;
			
			// If the user enters 3
			case POLYGON: 
				// get number of sides in addition to the side length
				System.out.print("Enter the number of sides: "); 
				int numSides = input.nextInt(); 
				System.out.println(); 	
				//calculate area
				area = regularPolygonArea(numSides, side); 
				System.out.printf("%s%.2f\n", "Regular Polygon Area = ", area); 
				System.out.println(); break;
				
			// default case	
			default: break;
			
			} // switch
			
			// re-run the program as long as user hasn't decided to quit
			shape = getShape(input);
			
		} // while loop
		
		// Display goodbye message and end the program
		System.out.println();
		System.out.println("Computing area is fun! Goodbye!");
		
	} // main
	
	
	// Displays a menu and prompts user for which shape to compute area for
	// Validates user input allowing user to reenter option until option is valid
	// Returns valid shape number representing shape to compute area for
	public static int getShape(Scanner input) {
		
		// re-initialize relevant constants
		final int PENTAGON = 1;
		final int QUIT = 4;
		
		// Display menu
		System.out.println();
		System.out.printf("%s\t%s\n", "Option", "Shape");
		System.out.println("-------------------------------");
		System.out.printf("%s\t%s\n", "1", "Pentagon");
		System.out.printf("%s\t%s\n", "2", "Hexagon");
		System.out.printf("%s\t%s\n", "3", "Regular Polygon");
		System.out.printf("%s\t%s\n", "4", "Quit");
		System.out.println();
		
		// Prompt user for input
		System.out.print("Compute area for which shape? Select option 1, 2, 3, or 4 to quit: ");
		
		// stores user's input in a variable
		int shape = input.nextInt();
		
		// Error handling for when user enters an invalid number
		while (shape < PENTAGON || shape > QUIT) {
			
			// Display error
			System.out.println(shape + " is not a valid shape - try again.");
			System.out.println();
			
			// re-prompt user for a shape
			System.out.print("Compute area for which shape? Select option 1, 2, 3, or 4 to quit: ");
			shape = input.nextInt();
			
		} // while
		
		return(shape);
		
		
	} // getShape
	

	// Calculates pentagon with the side length user specified
	// returns the area
	public static double pentagonArea(double side) {
		
		double area = (5 * (Math.pow(side, 2))) / (4 * (Math.tan((Math.PI)/5)));
		
		return (area);
		
	} // pentagonArea
	
	// Calculates hexagon with the side length user specified
	// returns the area
	public static double hexagonArea(double side) {
		
		double area = (6 * (Math.pow(side, 2))) / (4 * (Math.tan((Math.PI)/6)));
		
		return (area);

	} // hexagonArea
	
	// Calculates polygon with the side length and # of sides the user has specified
	// returns the area
	public static double regularPolygonArea(int numSides, double side) {
		
		double area = (numSides * (Math.pow(side, 2))) / (4 * (Math.tan((Math.PI)/numSides)));
		
		return (area);
	
	} // regularPolygonArea
	

	
} // PolygonAreaCalculator Class
	


