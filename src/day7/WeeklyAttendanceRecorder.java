package day7;

import java.util.Scanner;

public class WeeklyAttendanceRecorder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] attendance = new int[7];

        System.out.print(
                "Attendance for 7 days: ");

        for (int i = 0; i < 7; i++) {

            attendance[i] = sc.nextInt();

            while (attendance[i] != 0
                    && attendance[i] != 1) {

                System.out.print(
                        "Invalid! Enter 0 or 1: ");

                attendance[i] =
                        sc.nextInt();
            }
        }

        int presentDays = 0;

        for (int i = 0; i < 7; i++) {

            if (attendance[i] == 1) {
                presentDays++;
            }
        }

        int absentDays = 7 - presentDays;

        double percentage =
                (presentDays * 100.0) / 7;

        System.out.println(
                "\nWEEKLY ATTENDANCE");

        System.out.println(
                "Present Days: "
                        + presentDays);

        System.out.println(
                "Absent Days: "
                        + absentDays);

        System.out.printf(
                "Attendance: %.2f%%%n",
                percentage);

    }
}