package day2;

import java.util.Scanner;

public class OnlineOrderBillCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Item Price: ");
        double price = sc.nextDouble();
        System.out.print("Quantity: ");
        int quantity = sc.nextInt();
        System.out.print("Delivery Charge: ");
        double deliveryCharge = sc.nextDouble();
        System.out.print("Discount Percentage: ");
        double discountPercent = sc.nextDouble();

        double subtotal = price * quantity;
        double discountAmount = subtotal * discountPercent / 100;
        double afterDiscount = subtotal - discountAmount;
        double finalAmount = afterDiscount + deliveryCharge;

        System.out.println();
        System.out.println("ORDER BILL");
        System.out.printf("Subtotal: Rs. %.2f%n", subtotal);
        System.out.printf("Discount: Rs. %.2f%n", discountAmount);
        System.out.printf("Delivery Charge: Rs. %.2f%n", deliveryCharge);
        System.out.printf("Final Payable Amount: Rs. %.2f%n", finalAmount);


	}

}
