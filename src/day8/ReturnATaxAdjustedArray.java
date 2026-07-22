package day8;

import java.util.Scanner;

public class ReturnATaxAdjustedArray {

    public static double[] addTax(
            double[] prices,
            double taxRate) {

        double[] adjustedPrices =
                new double[prices.length];

        for (int i = 0; i < prices.length; i++) {

            adjustedPrices[i] =
                    prices[i] +
                    (prices[i] * taxRate / 100);
        }

        return adjustedPrices;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(
                "Number of items: ");

        int n = sc.nextInt();

        double[] prices =
                new double[n];

        System.out.print("Prices: ");

        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextDouble();
        }

        System.out.print(
                "GST percentage: ");

        double gst =
                sc.nextDouble();

        double[] gstAdjustedPrices =
                addTax(prices, gst);

        System.out.print(
                "\nORIGINAL PRICES: ");

        for (int i = 0; i < prices.length; i++) {

            System.out.printf(
                    "%.2f ",
                    prices[i]);
        }

        System.out.print(
                "\nGST-ADJUSTED PRICES: ");

        for (int i = 0; i < gstAdjustedPrices.length; i++) {

            System.out.printf(
                    "%.2f ",
                    gstAdjustedPrices[i]);
        }

        System.out.println();

    }
}