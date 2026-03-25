/*
 * Name: Arctos Morei
 * Class: CS 1150 (Tues/Thurs)
 * Due: March 5, 2026
 * Description: Assignment #6
 * This program simulates a bike rental station. You can rent one for 1, 2, or 6 hours.
 * There can only be a max of 9 bikes at the station, and you can only rent up to 4 at a time.
 * There is also a shutdown mode that displays total bikes rented and amount of sales earned.
 */

import java.util.Scanner;

public class BikeRentalKiosk {
	
	

	public static void main(String[] args) {

		
		// SECTION 1: BEGINNING
		
		// initialize scanner
		Scanner input = new Scanner(System.in);
		
		// set variables for tracking available bikes, total rentals, and total sales
		int availableBikes = 9;
		int totalRentals = 0;
		double totalSales = 0.00;
		
		// set a sentinel variable to determine when the bike rental station is open
		boolean stationInService = true;
		
		
		// while the station is open --
		while (stationInService) {
		
			// set constants for prices
			final double ONE_HOUR_PRICE = 1.50;
			final double TWO_HOUR_PRICE = 2.50;
			final double SIX_HOUR_PRICE = 4.00;
			final int MAX_BIKES = 9;
			
			// print out intro and options
			System.out.println();
			System.out.println("***********************************************************");
			System.out.println("Welcome to UCCS Bike Share");
			System.out.println(availableBikes + " bikes are available.");
			System.out.println("***********************************************************");
			System.out.println();
			System.out.printf("%s\t%s\n","Rental Options","Fee");
			System.out.println("------------------------------------------------------------");
			System.out.printf("%s\t%.2f\n", "1) 1-Hour Pass", ONE_HOUR_PRICE);
			System.out.printf("%s\t%.2f\n", "1) 2-Hour Pass", TWO_HOUR_PRICE);
			System.out.printf("%s\t%.2f\n", "1) 6-Hour Pass", SIX_HOUR_PRICE);
			System.out.println("4) Return Bike");
			System.out.println("------------------------------------------------------------");
			System.out.println();
			System.out.print("Select rental option 1, 2, 3, or 4: ");
			
			// get user input
			int userSelection = input.nextInt();	
			
			
		  // SECTION 2: PROCESS RENTAL SELECTION
			
			// error handling for invalid entries
			while (userSelection != 999 && (userSelection < 1 || userSelection > 4)) {
				
				System.out.print("Invalid entry. Enter 1, 2, 3, or 4: ");
				userSelection = input.nextInt();
				
			} // while
			
			// set some variables to make calculations later easier
			int hours = userSelection;
			double cost = 1;
			
			// switch statement to set price depending on hours chosen
			switch(userSelection) {
			case 1: hours = 1; cost = ONE_HOUR_PRICE; break;
			case 2: hours = 2; cost = TWO_HOUR_PRICE; break;
			case 3: hours = 6; cost = SIX_HOUR_PRICE; break;
			case 999: break;
			
			} // switch
			
			// what happens when the user chooses to rent for 1, 2, or 6 hours
			if(userSelection == 1 || userSelection == 2 || userSelection ==3) {
				
				// ask and get how many bikes the user wants to rent out
				System.out.print("How many bikes do you want to rent? The limit is 4: ");
				int numUserBikes = input.nextInt(); 
				
				// error handling for user entering an invalid number
				while (numUserBikes < 1 || numUserBikes > 4) {
					
					System.out.print("Invalid entry. Enter a number between 1 and 5: ");
					numUserBikes = input.nextInt(); 
					
				} // while
				
		  // SECTION 3: CALCULATIONS
				
				// if the number of bikes don't exceed the number available
				if (numUserBikes <= availableBikes) {
					
					// update how many are available, and add up how many bikes were rented and how much $ was made
					availableBikes = availableBikes - numUserBikes;
					totalRentals = totalRentals + numUserBikes;
					totalSales = totalSales + (cost * numUserBikes);
					
					// print out a receipt 
					System.out.println();
					System.out.println("-----------------------------");
					System.out.println("-----------Receipt-----------");
					System.out.println("-----------------------------");
					System.out.println();
					System.out.printf( hours + "-hour rental for " + numUserBikes + " bikes");
					System.out.println();
					System.out.println();
					
					// generate unlock codes for each bike rented
					for (int i = 1; i <= numUserBikes; i++) {
						
						int unlockCode = (int)(10000 + Math.random() * 89999);
						int bikeNum = i;
						System.out.println("Unlock code for bike # " + bikeNum + ": " + unlockCode);
						bikeNum++;
						
					} // for
					
					// calculate and display rental cost
					System.out.println();
					System.out.printf("%s%.2f\n", "Rental Cost: $", (cost * numUserBikes));
					System.out.println();
					System.out.println("Thank you for your business!");
					System.out.println("-----------------------------");
					System.out.println();
					
				} // if
				
				
				// if the user tries to rent out more bikes than are available --
				else {
					
					System.out.println();
					System.out.println("There are only " + availableBikes + " bikes available. ");
					System.out.print("Request cannot be fulfilled. Please use another station.");
					System.out.println();
					System.out.println();
					
					// close the station
					stationInService = false;
					
				} // else
			} // if
			
		  // SECTION 4: BIKE RETURNS
			
			// if the user chooses to return a bike
			else if (userSelection == 4) {
				
				// as long as returning a bike won't exceed the maximum of 9, return one.
				if (availableBikes < MAX_BIKES) {
					availableBikes++;
				System.out.println("Bike was successfully returned. ");
				System.out.println();
				
				} // if
				
				// error handling for when a user tries to return a bike to a full station
				else {
					System.out.println("Station is full, please use a different station.");
					System.out.println();
					stationInService = false;
					
				} // else
			} // else
			
		  // SECTION 5: EXITING CUSTOMER MODE, ENTERING SHUTDOWN MODE
			
			// when a user enters 999 
			if (userSelection == 999) {
				
				System.out.println("UCCS Bike Station at Main Hall was successfully shut down.");
				System.out.println();
				
				// display the total rentals and sales earned
				System.out.println("Total Bikes Rented = " + totalRentals);
				System.out.printf("%s%.2f\n", "Total Sales = $", totalSales);
				System.out.println();
				
				// then shut down the station
				stationInService = false;
				
			} // if

		} // while 

	} // Main

} // BikeRentalKiosk Class 
