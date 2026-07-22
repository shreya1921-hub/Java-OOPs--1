package day6;

import java.util.Scanner;

public class ElectricityConsumptionEstimator {

    public static double calculateBill(int units) {

        return units * 6;
    }

    public static double calculateBill(
            int units,
            double equipmentCharge) {

        return (units * 6) + equipmentCharge;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Room");
        System.out.println("2. Laboratory");

        System.out.print("Consumer Type: ");
        int type = sc.nextInt();

        if (type == 1) {

            System.out.print("Units: ");
            int units = sc.nextInt();

            double totalCost =
                    calculateBill(units);

            System.out.println(
                    "\nELECTRICITY ESTIMATE");
            System.out.println(
                    "Type: Room");

            System.out.printf(
                    "Energy Charge: Rs. %.2f%n",
                    totalCost);

            System.out.printf(
                    "Total Cost: Rs. %.2f%n",
                    totalCost);

        } else if (type == 2) {

            System.out.print("Units: ");
            int units = sc.nextInt();

            System.out.print(
                    "Fixed equipment charge: ");
            double equipmentCharge =
                    sc.nextDouble();

            double energyCharge =
                    units * 6;

            double totalCost =
                    calculateBill(
                            units,
                            equipmentCharge);

            System.out.println(
                    "\nELECTRICITY ESTIMATE");
            System.out.println(
                    "Type: Laboratory");

            System.out.printf(
                    "Energy Charge: Rs. %.2f%n",
                    energyCharge);

            System.out.printf(
                    "Equipment Charge: Rs. %.2f%n",
                    equipmentCharge);

            System.out.printf(
                    "Total Cost: Rs. %.2f%n",
                    totalCost);

        } else {

            System.out.println(
                    "Invalid Consumer Type!");
        }

    }
}