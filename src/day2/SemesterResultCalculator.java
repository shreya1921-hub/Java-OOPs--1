package day2;

import java.util.Scanner;

public class SemesterResultCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int s1, s2, s3, s4, s5;

        System.out.print("Marks in five subjects: ");

        s1 = sc.nextInt();
        s2 = sc.nextInt();
        s3 = sc.nextInt();
        s4 = sc.nextInt();
        s5 = sc.nextInt();

        int total = s1 + s2 + s3 + s4 + s5;

        double percentage = total / 5.0;

        boolean isPass = (percentage >= 40);

        System.out.println("\nSEMESTER RESULT");
        System.out.println("Total Marks: " + total + " / 500");
        System.out.printf("Percentage: %.2f%%\n", percentage);

        if (isPass) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

    }
}