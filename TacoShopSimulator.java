/*
 * Name: Arctos Morei
 * Class: CS 1150 (Tues/Thurs)
 * Due: Feb 12, 2026
 * Description: Assignment #3
 * This program generates a receipt for a taco shop based on
 * the choices the user makes for filling type and amount of tacos
 * then displays their cost totals.
 */

import java.util.Scanner;

public class TacoShopSimulator {

	public static void main(String[] args) {
		
		// Declare constants that will be used
		
		final double VEGGIE_TACO_PRICE = 3.19;
		final double CHICKEN_TACO_PRICE = 3.59;
		final double BEEF_TACO_PRICE = 3.99;
		final double CARNITAS_TACO_PRICE = 4.09;
		final double SHRIMP_TACO_PRICE = 4.19;
		final double TAXES = 8.5/100;
		final double DISCOUNT_RATE = 0.10;
		
		
		// Part 1 - Display options
		
		System.out.println();
		System.out.println("Tacos Yum Yum! CS1150 Taco Shop - In A Class All Its Own!");
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.printf("%s\t%s\t\t%s\n","Option","Filling","Price");
		System.out.println();
		System.out.println("---------------------------------");
		System.out.println();
		System.out.printf("%s\t%s\t\t%s\n","1","Veggie","$3.19");
		System.out.println();
		System.out.printf("%s\t%s\t\t%s\n","2","Chicken","$3.59");
		System.out.println();
		System.out.printf("%s\t%s\t\t%s\n","3","Beef","$3.99");
		System.out.println();
		System.out.printf("%s\t%s\t%s\n","4","Carnitas","$4.09");
		System.out.println();
		System.out.printf("%s\t%s\t\t%s\n","5","Shrimp","$4.19");
		System.out.println();
		System.out.println();
		
		// Part 2 - Get User Inputs 
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Select a filling (1, 2, 3, 4, or 5): ");
		int fillingOption = input.nextInt();
		System.out.println();
		
		
		// if statement to determine if user input for fillings is valid
		if (fillingOption >= 1 && fillingOption <= 5) {
			System.out.print("Select number of tacos (from 1 to 10): ");
			int numOfTacos = input.nextInt();
			
		// Part 3 - Calculations & Output
			
			// Set name and cost for user's selection
			double fillingCost = 0;
			String fillingName = "";
			
			switch (fillingOption) {
			case 1: fillingName = "Veggie Tacos"; fillingCost = VEGGIE_TACO_PRICE; break;
			case 2: fillingName = "Chicken Tacos"; fillingCost = CHICKEN_TACO_PRICE; break;
			case 3: fillingName = "Beef Tacos"; fillingCost = BEEF_TACO_PRICE; break;
			case 4: fillingName = "Carnitas Tacos"; fillingCost = CARNITAS_TACO_PRICE; break;
			case 5: fillingName = "Shrimp Tacos"; fillingCost = SHRIMP_TACO_PRICE; break;
			}
			
			// if statement to determine if user input for number of tacos is valid
			if (numOfTacos >= 1 && numOfTacos <= 10) {
				
				// making variables for each monetary field for simplicity
				double tacoCost = fillingCost * numOfTacos;
				double taxCost = tacoCost * TAXES;
				double totalCost = tacoCost + taxCost; 
				
				// Starting the output
				System.out.println();
				System.out.println();
				System.out.println();
				System.out.println("------------------");
				System.out.println();
				System.out.print(numOfTacos + "   " + fillingName + "  $ ");
				System.out.printf("%4.2f\n", tacoCost);
				System.out.println();
				
				// if statement in case user gets more than 5 tacos & gets the 10% off
				if (numOfTacos >= 6) {
					double discount = tacoCost * DISCOUNT_RATE; 
					taxCost = (tacoCost - discount) * TAXES;
					totalCost = tacoCost - discount + taxCost; 
					System.out.print("    Discount  - $");
					System.out.printf("%4.2f\n", discount);
					System.out.println();
				} // if for discount
				
				// output remainder of receipt 
				System.out.print("      Taxes  $ ");
				System.out.printf("%4.2f\n", taxCost);
				System.out.println();
				System.out.println("------------------");
				System.out.println();
				System.out.print("   Total Cost  $ ");
				System.out.printf("%4.2f\n", totalCost);
				System.out.println();
				
				
			} // if for number of tacos
			
			else {
				System.out.println("We cannot make " + numOfTacos + " tacos. Please run the program again. ¡Adiós!");
			} // else error for number of tacos

		} // if for fillings
		
		else {
			System.out.println( fillingOption + " is not a valid menu option. Please run the program again. ¡Adiós!");
		} // else error for fillings
		
	} // Main

} // TacoShopSimulator Class 
