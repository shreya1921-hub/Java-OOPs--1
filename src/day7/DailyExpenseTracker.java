package day7;

import java.util.Scanner;

public class DailyExpenseTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] expenses = new double[7];

        double total = 0;
        int daysAboveBudget = 0;

        System.out.print("Expenses: ");

        for (int i = 0; i < 7; i++) {

            expenses[i] = sc.nextDouble();

            while (expenses[i] < 0) {

                System.out.print(
                        "Invalid! Enter a positive expense: ");

                expenses[i] = sc.nextDouble();
            }

            total += expenses[i];
        }

        System.out.print(
                "Daily budget limit: ");

        double budgetLimit =
                sc.nextDouble();

        for (int i = 0; i < 7; i++) {

            if (expenses[i] > budgetLimit) {
                daysAboveBudget++;
            }
        }

        double average = total / 7;

        System.out.println(
                "\nEXPENSE REPORT");

        System.out.printf(
                "Total Spending: Rs. %.2f%n",
                total);

        System.out.printf(
                "Average Daily Spending: Rs. %.2f%n",
                average);

        System.out.println(
                "Days Above Budget: "
                        + daysAboveBudget);

    }
}