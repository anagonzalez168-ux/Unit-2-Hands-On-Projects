/*
Exercise 2 — Paycheck & Overtime Calculator (Student Starter with TODOs)
Focus: variables, primitives, operators, type conversion, branching, formatted output

Compile/Run:
  javac PaycheckOvertime_Starter.java
  java PaycheckOvertime_Starter
*/

import java.util.Scanner;

public class PaycheckOvertime_Starter {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        final double OVERTIME_THRESHOLD = 40.0; // hours before overtime applies
        final double OVERTIME_MULTIPLIER = 1.5; // overtime pay rate multiplier

        // Input
        System.out.print("Enter employee name: ");
        String name = input.nextLine();
        System.out.print("Enter hours worked this week: ");
        double hoursWorked = input.nextDouble();
        System.out.print("Enter hourly rate ($): ");
        double hourlyRate = input.nextDouble();
        System.out.print("Enter retirement contribution percentage (e.g., 5 for 5%): ");
        int retirementPercent = input.nextInt();
        System.out.print("Print detailed pay stub? (Y/N): ");
        char printStub = input.next().charAt(0);

        // Validation
        if (hoursWorked < 0) {
            System.out.println("Error: Hours worked cannot be negative.");
            input.close();
            return;
        }
        if (hourlyRate < 0) {
            System.out.println("Error: Hourly rate cannot be negative.");
            input.close();
            return;
        }
        if (retirementPercent < 0 || retirementPercent > 100) {
            System.out.println("Error: Retirement percentage must be between 0 and 100.");
            input.close();
            return;
        }

        // --- Calculations ---
        // Regular hours = minimum of hours worked and 40
        double regularHours = Math.min(hoursWorked, OVERTIME_THRESHOLD);
        // Overtime hours = maximum of (hours − 40) and 0
        double overtimeHours = Math.max(hoursWorked - OVERTIME_THRESHOLD, 0);
        // Gross pay = (regular hours × rate) + (overtime hours × rate × 1.5)
        double grossPay = (regularHours * hourlyRate) + (overtimeHours * hourlyRate * OVERTIME_MULTIPLIER);
        // Retirement deduction = gross pay × (percent ÷ 100.0)
        double retirementDeduction = grossPay * (retirementPercent / 100.0);
        // Net pay = gross pay − retirement deduction
        double netPay = grossPay - retirementDeduction;

        // Output
        if (Character.toLowerCase(printStub) == 'y') {
            System.out.println("\n============== PAY STUB ==============");
            System.out.printf("Employee:              %s%n", name);
            System.out.printf("Hours Worked:          %.2f hrs%n", hoursWorked);
            System.out.printf("  Regular Hours:       %.2f hrs%n", regularHours);
            System.out.printf("  Overtime Hours:      %.2f hrs%n", overtimeHours);
            System.out.printf("Hourly Rate:           $%.2f%n", hourlyRate);
            System.out.printf("Gross Pay:             $%.2f%n", grossPay);
            System.out.printf("Retirement (%d%%):       $%.2f%n", retirementPercent, retirementDeduction);
            System.out.printf("Net Pay:               $%.2f%n", netPay);
            System.out.println("======================================");
        } else {
            System.out.printf("%nNet Pay for %s: $%.2f%n", name, netPay);
        }

        input.close();
    }
}
