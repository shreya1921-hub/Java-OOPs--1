package day8;

import java.util.Scanner;

public class MonthlySalesPerformance {

    public static void readSales(
            double[] sales,
            Scanner sc) {

        System.out.print("Monthly Sales: ");

        for (int i = 0; i < sales.length; i++) {
            sales[i] = sc.nextDouble();
        }
    }

    public static double calculateTotal(
            double[] sales) {

        double total = 0;

        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }

        return total;
    }

    public static double calculateAverage(
            double[] sales) {

        return calculateTotal(sales)
                / sales.length;
    }

    public static int countTargetMonths(
            double[] sales,
            double target) {

        int count = 0;

        for (int i = 0; i < sales.length; i++) {

            if (sales[i] >= target) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] sales =
                new double[12];

        readSales(sales, sc);

        System.out.print("Target: ");
        double target =
                sc.nextDouble();

        double annualSales =
                calculateTotal(sales);

        double averageSales =
                calculateAverage(sales);

        int targetMonths =
                countTargetMonths(
                        sales,
                        target);

        System.out.println(
                "\nSALES PERFORMANCE");

        System.out.printf(
                "Annual Sales: Rs. %.2f%n",
                annualSales);

        System.out.printf(
                "Average Monthly Sales: Rs. %.2f%n",
                averageSales);

        System.out.println(
                "Months Achieving Target: "
                        + targetMonths);

    }
}