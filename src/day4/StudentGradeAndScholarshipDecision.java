package day4;

import java.util.Scanner;

public class StudentGradeAndScholarshipDecision {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Percentage: ");
        int percentage = sc.nextInt();

        System.out.print("Attendance: ");
        int attendance = sc.nextInt();

        
        if (percentage < 0 || percentage > 100 || attendance < 0 || attendance > 100) {

            System.out.println("\nValidation: Invalid input! Values must be between 0 and 100.");

        } else {

            String grade;

            if (percentage >= 85) {
                grade = "A";
            } else if (percentage >= 75) {
                grade = "B";
            } else if (percentage >= 60) {
                grade = "C";
            } else if (percentage >= 40) {
                grade = "D";
            } else {
                grade = "F";
            }

            boolean scholarship =
                    (percentage >= 85 && attendance >= 90);

            System.out.println("\nACADEMIC DECISION");
            System.out.println("Grade: " + grade);

            if (scholarship) {
                System.out.println(
                        "Scholarship: Eligible");
            } else {
                System.out.println(
                        "Scholarship: Not Eligible");
            }

            System.out.println(
                    "Validation: Input accepted");
        }
    }
}