package day14;

import java.util.Scanner;

class Learner {
    String id;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance = new int[7];

    public Learner(String id, String name, double courseFee, double amountPaid, int[] attendance) {
        this.id = id;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;
        this.attendance = attendance;
    }

    public double calculatePendingFee() {
        return courseFee - amountPaid;
    }

    public double calculateAttendancePercentage() {
        int presentCount = 0;
        for (int val : attendance) {
            if (val == 1) {
                presentCount++;
            }
        }
        return (presentCount * 100.0) / 7.0;
    }

    public String isCertificateEligible() {
        double pending = calculatePendingFee();
        double attPct = calculateAttendancePercentage();
        
        if (pending > 0 && attPct < 75.0) {
            return "Not Eligible (fee pending and low attendance)";
        } else if (pending > 0) {
            return "Not Eligible (fee pending)";
        } else if (attPct < 75.0) {
            return "Not Eligible (low attendance)";
        } else {
            return "Eligible";
        }
    }

    public void displayReport() {
        System.out.println("LEARNER REPORT");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Pending Fee: Rs. " + String.format("%.2f", calculatePendingFee()));
        System.out.println("Attendance: " + String.format("%.2f", calculateAttendancePercentage()) + "%");
        System.out.println("Certificate Eligibility: " + isCertificateEligible());
    }
}

public class TrainingCentreFeeAndAttendanceSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Learner ID: ");
        String id = scanner.nextLine();

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Course fee: ");
        double fee = scanner.nextDouble();

        System.out.print("Amount paid: ");
        double paid = scanner.nextDouble();

        System.out.print("Attendance (7 space-separated values): ");
        int[] att = new int[7];
        for (int i = 0; i < 7; i++) {
            att[i] = scanner.nextInt();
        }

        Learner learner = new Learner(id, name, fee, paid, att);
        
        System.out.println();
        learner.displayReport();
	}

}
