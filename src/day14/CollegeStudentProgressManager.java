package day14;

import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    int[] marks = new int[5];
    int attendance;

    public Student(int rollNumber, String name, int[] marks, int attendance) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.attendance = attendance;
    }

    public int calculateTotal() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    public double calculateAverage() {
        return calculateTotal() / 5.0;
    }

    public String getResult() {
        for (int m : marks) {
            if (m < 40) {
                return "FAIL";
            }
        }
        return "PASS";
    }

    public String getAttendanceStatus() {
        if (attendance < 75) {
            return "Shortage";
        }
        return "Satisfactory";
    }

    public void displayReport() {
        System.out.println(rollNumber + " " + name + " - Total: " + calculateTotal() + 
            ", Average: " + String.format("%.2f", calculateAverage()) + 
            ", Result: " + getResult() + ", Attendance: " + getAttendanceStatus());
    }
}

public class CollegeStudentProgressManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Number of students: ");
        int n = scanner.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for student " + (i + 1) + " (Roll Number, Name, 5 Subject Marks, Attendance):");
            int roll = scanner.nextInt();
            String name = scanner.next();
            int[] marks = new int[5];
            for (int j = 0; j < 5; j++) {
                marks[j] = scanner.nextInt();
            }
            int attendance = scanner.nextInt();

            students[i] = new Student(roll, name, marks, attendance);
        }

        System.out.println("\nCLASS REPORT");
        for (Student s : students) {
            s.displayReport();
        }
    }
}