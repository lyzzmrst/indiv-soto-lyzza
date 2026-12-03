package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {

    public static void main(String[] args) {
        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

        double foodAllowPercentage = (foodAllowance / income) * 100;
        double transportationPercentage = (transportation / income) * 100;
        double rentPercentage = (rent / income) * 100;
        double utilityBillPercentage = (utilityBill / income) * 100;

        System.out.println("Monthly Expense Breakdown");
        System.out.printf("INCOME                : %.2f%n", income);
        System.out.println("=================================");
        System.out.printf("Food Allowance expense: %.1f%%%n", foodAllowPercentage);
        System.out.printf("Transportation expense: %.1f%%%n", transportationPercentage);
        System.out.printf("Rent expense          : %.1f%%%n", rentPercentage);
        System.out.printf("Utility Bill expense  : %.1f%%%n", utilityBillPercentage);

        double totalExpenses = foodAllowance + transportation + rent + utilityBill;
        double remainingBalance = income - totalExpenses;

        System.out.println("=================================");
        System.out.printf("Total Expenses         : %.2f%n", totalExpenses);
        System.out.println("=================================");
        System.out.printf("Remaining Balance      : %.2f%n", remainingBalance);
    }
}
