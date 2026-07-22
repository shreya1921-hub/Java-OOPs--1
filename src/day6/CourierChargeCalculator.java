package day6;

import java.util.Scanner;

public class CourierChargeCalculator {

    public static double calculateCharge(
            double weight) {
        return 50 + (weight * 20);
    }

    public static double calculateCharge(
            double weight,
            double distance) {
        return 100 + (weight * 15)
                + (distance * 1.2);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Local");
        System.out.println("2. Outstation");

        System.out.print("Delivery type: ");
        int type = sc.nextInt();

        double charge;

        if (type == 1) {

            System.out.print("Weight: ");
            double weight = sc.nextDouble();

            charge = calculateCharge(weight);

            System.out.println("\nCOURIER CHARGE");
            System.out.println("Delivery: Local");
            System.out.println(
                    "Weight: " + weight + " kg");
            System.out.printf(
                    "Charge: Rs. %.2f%n",
                    charge);

        } else if (type == 2) {

            System.out.print("Weight: ");
            double weight = sc.nextDouble();

            System.out.print("Distance: ");
            double distance = sc.nextDouble();

            charge = calculateCharge(
                    weight,
                    distance);

            System.out.println(
                    "\nCOURIER CHARGE");
            System.out.println(
                    "Delivery: Outstation");
            System.out.println(
                    "Weight: " + weight + " kg");
            System.out.println(
                    "Distance: "
                            + (int) distance
                            + " km");

            System.out.printf("Charge: Rs. %.2f%n",charge);

        } else {

            System.out.println(
                    "Invalid Delivery Type!");
        }

    }
}