/*
Exercise 1 — Trip Cost & Fuel Analyzer (Student Starter with TODOs)
Focus: variables, primitive types, operators, input, if/else, formatted output

Compile/Run:
  javac TripCostAnalyzer_Starter.java
  java TripCostAnalyzer_Starter
*/

import java.util.Scanner;

public class TripCostAnalyzer_Starter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        final double MIN_MPG = 1.0;

        // Input
        System.out.print("Enter distance in miles: ");
        double distance = input.nextDouble();
        System.out.print("Enter vehicle fuel efficiency (MPG): ");
        double mpg = input.nextDouble();
        System.out.print("Enter price per gallon ($): ");
        double pricePerGallon = input.nextDouble();
        System.out.print("Enter number of passengers: ");
        int passengers = input.nextInt();

        // Validation
        if (distance <= 0) {
            System.out.println("Error: Distance must be greater than 0.");
            input.close();
            return;
        }
        if (mpg < MIN_MPG) {
            System.out.println("Error: MPG must be at least " + MIN_MPG + ".");
            input.close();
            return;
        }
        if (pricePerGallon < 0) {
            System.out.println("Error: Price per gallon cannot be negative.");
            input.close();
            return;
        }

        // Gallons needed = distance ÷ mpg
        double gallonsNeeded = distance / mpg;
        // Total fuel cost = gallons needed × price per gallon
        double totalFuelCost = gallonsNeeded * pricePerGallon;
        // Cost per mile = total fuel cost ÷ distance
        double costPerMile = totalFuelCost / distance;

        // Output
        System.out.println("\n========== Trip Cost Summary ==========");
        System.out.printf("Distance:            %.2f miles%n", distance);
        System.out.printf("Fuel Efficiency:     %.2f MPG%n", mpg);
        System.out.printf("Price per Gallon:    $%.2f%n", pricePerGallon);
        System.out.printf("Gallons Needed:      %.2f gal%n", gallonsNeeded);
        System.out.printf("Total Fuel Cost:     $%.2f%n", totalFuelCost);
        System.out.printf("Cost per Mile:       $%.2f%n", costPerMile);
        // Cost per passenger = total fuel cost ÷ passengers (only if passengers > 0)
        if (passengers > 0) {
            double costPerPassenger = totalFuelCost / passengers;
            System.out.printf("Cost per Passenger:  $%.2f%n", costPerPassenger);
        } else {
            System.out.println("Cost per Passenger:  N/A (invalid passenger count)");
        }
        System.out.println("========================================");

        input.close();
    }
}
