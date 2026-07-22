package day8;

import java.util.Scanner;

public class ClassAttendanceAnalysis {

    public static void readAttendance(
            double[] values,
            Scanner sc) {

        System.out.print("Attendance: ");

        for (int i = 0; i < values.length; i++) {
            values[i] = sc.nextDouble();
        }
    }

    public static double calculateAverage(
            double[] values) {

        double sum = 0;

        for (int i = 0; i < values.length; i++) {
            sum += values[i];
        }

        return sum / values.length;
    }

    public static int countShortage(
            double[] values,
            double limit) {

        int count = 0;

        for (int i = 0; i < values.length; i++) {

            if (values[i] < limit) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(
                "Number of students: ");

        int n = sc.nextInt();

        double[] attendance =
                new double[n];

        readAttendance(
                attendance,
                sc);

        double average =
                calculateAverage(
                        attendance);

        int shortage =
                countShortage(
                        attendance,
                        75);

        System.out.println(
                "\nCLASS ATTENDANCE");

        System.out.printf(
                "Class Average: %.2f%%%n",
                average);

        System.out.println(
                "Students Below 75%: "
                        + shortage);

    }
}