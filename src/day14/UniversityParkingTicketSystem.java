package day14;
import java.util.Scanner;

class Vehicle {
    String vehicleNumber;
    int type;

    public Vehicle(String vehicleNumber, int type) {
        this.vehicleNumber = vehicleNumber;
        this.type = type;
    }

    public String getTypeName() {
        if (type == 1) {
            return "Two-wheeler";
        } else {
            return "Car";
        }
    }
}

class ParkingTicket {
    Vehicle vehicle;
    int hours;
    int fee;

    public ParkingTicket(Vehicle vehicle, int hours) {
        this.vehicle = vehicle;
        this.hours = hours;
        calculateFee();
    }

    public void calculateFee() {
        if (vehicle.type == 1) {
            fee = hours * 10;
        } else {
            fee = hours * 15;
        }
    }

    public void displayTicket(int index) {
        System.out.println("TICKET " + index + ": " + vehicle.vehicleNumber + ", " + vehicle.getTypeName() + ", " + hours + " hours, Fee Rs. " + fee);
    }
}

public class UniversityParkingTicketSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of vehicles: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        ParkingTicket[] tickets = new ParkingTicket[n];
        int totalRevenue = 0;

        for (int i = 0; i < n; i++) {
            System.out.print("Vehicle " + (i + 1) + " (Number, Type, Hours): ");
            String vNum = scanner.next();
            int type = scanner.nextInt();
            int hours = scanner.nextInt();

            Vehicle vehicle = new Vehicle(vNum, type);
            tickets[i] = new ParkingTicket(vehicle, hours);
            totalRevenue += tickets[i].fee;
        }

        System.out.println();
        for (int i = 0; i < n; i++) {
            tickets[i].displayTicket(i + 1);
        }
        System.out.println("Total Revenue: Rs. " + totalRevenue);

	}

}
