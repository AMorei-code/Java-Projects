/*
 * Name: Arctos Morei
 * Class: CS 1150 (Tues/Thurs)
 * Due: Feb 5, 2026
 * Description: Assignment #2
 * This program takes the information about two cars on a road trip
 * and calculates the cost of fuel and rental for each one, displays them,
 * and also provides an output of the difference between the two.
 */

import java.util.Scanner;

public class RoadtripRentalCarCostCalculator {
	

	public static void main(String[] args) {
		
		
		System.out.println("Road Trip Information:");
		System.out.println();
		System.out.println("-------------------------");
		System.out.println();
		
		// Part 1: Getting information about the road trip
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter roadtrip driving distance: ");
		int distance = input.nextInt();
		
		System.out.print("Enter number of days for road trip: ");
		int numDays = input.nextInt();
		
		
		//Part 2: Getting information about the first car 
		
		System.out.println("Rental Car #1 Information:");
		System.out.println();
		System.out.println("-------------------------");
		System.out.println();
		
		System.out.print("Enter name of 1st rental car: ");
		String rentalCar1 = input.next();
		System.out.println();
		
		System.out.print("Enter rental cost per day: ");
		double firstCarDailyRate = input.nextDouble();
		System.out.println();
		
		System.out.print("Enter miles per gallon: ");
		double firstCarMpg = input.nextDouble();
		System.out.println();
		System.out.println();
		
		
			// Calculate costs for first car
		
		
		final double pricePerGallon = 3.20;
		
		double firstCarFuelCost = (distance / firstCarMpg) * pricePerGallon;
		double firstCarRentalCost = firstCarDailyRate * numDays;
		double firstCarTotalCost = firstCarFuelCost + firstCarRentalCost;
		
		
		//Part 3: Getting information about the second car
		
		System.out.println("Rental Car #2 Information:");
		System.out.println();
		System.out.println("-------------------------");
		System.out.println();
		
		System.out.print("Enter name of 2nd rental car: ");
		String rentalCar2 = input.next();
		System.out.println();
		
		System.out.print("Enter rental cost per day: ");
		double secondCarDailyRate = input.nextDouble();
		System.out.println();
		
		System.out.print("Enter miles per gallon: ");
		double secondCarMpg = input.nextDouble();
		System.out.println();
		System.out.println();

		
		input.close();
		
			// Calculate costs for second car
		
		double secondCarFuelCost = (distance / secondCarMpg) * pricePerGallon;
		double secondCarRentalCost = secondCarDailyRate * numDays;
		double secondCarTotalCost = secondCarFuelCost + secondCarRentalCost;
		
		
		//Part 4: Display results in a nicely formatted table
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println("*******************************************");
		System.out.println();
		System.out.println("        Road Trip Rental Car Cost");
		System.out.println();
		System.out.println("*******************************************");
		System.out.println();
		System.out.println();
		System.out.println("        Number of Miles = " + distance);
		System.out.println();
		System.out.println("        Number of Days = " + numDays);
		System.out.println();
		System.out.println("*******************************************");
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.printf("%s", "Rental Car");
		System.out.print("   ");
		System.out.printf("\t%s\t%s\t%s\t%s\n","MPG","Fuel Cost","Rental Cost","Total");
		System.out.println();
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println();
		System.out.printf("%s", rentalCar1);
		System.out.printf("\t\t%6.2f\t\t%6.2f\t\t%6.2f\t\t%6.2f\n",firstCarMpg, firstCarFuelCost, firstCarRentalCost, firstCarTotalCost);
		System.out.printf("%s", rentalCar2);
		System.out.printf("\t\t%6.2f\t\t%6.2f\t\t%6.2f\t\t%6.2f\n",secondCarMpg, secondCarFuelCost, secondCarRentalCost, secondCarTotalCost);
		System.out.println();
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println("---------------------------------------------------------------------------------");
		System.out.println();
		System.out.printf("%s", "Difference:");
		System.out.printf("\t\t%6.2f\t\t%6.2f\t\t%6.2f\t\t%6.2f\n",firstCarMpg, firstCarFuelCost, firstCarRentalCost, firstCarTotalCost);

		

		
		
		
		
		

		
	} // main

}// RoadtripRentalCarCostCalculator
