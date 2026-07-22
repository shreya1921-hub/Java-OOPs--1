package day13;

import java.util.Scanner;

class CartItem {
    String itemName;
    double unitPrice;
    int quantity;

    
    public CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    
    public CartItem updateQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
        return this;
    }

        public double calculateAmount() {
        return this.unitPrice * this.quantity;
    }

        public void displayDetails() {
        System.out.println("CART ITEM");
        System.out.println("Item: " + itemName);
        System.out.println("Unit Price: Rs. " + String.format("%.2f", unitPrice));
        System.out.println("Updated Quantity: " + quantity);
        System.out.println("Current Total: Rs. " + String.format("%.2f", calculateAmount()));
    }
}

public class ShoppingCartItemsUpdate {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Item: ");
        String itemName = scanner.nextLine();

        System.out.print("Unit price: ");
        double unitPrice = scanner.nextDouble();

        System.out.print("Initial quantity: ");
        int initialQuantity = scanner.nextInt();

        System.out.print("Updated quantity: ");
        int updatedQuantity = scanner.nextInt();

        
        CartItem item = new CartItem(itemName, unitPrice, initialQuantity);
        
        System.out.println();
        item.updateQuantity(updatedQuantity).displayDetails();

        scanner.close();
    }
}