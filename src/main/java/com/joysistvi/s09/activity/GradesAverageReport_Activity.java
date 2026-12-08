package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradesAverageReport_Activity {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int studentCount = scanner.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjectCount = scanner.nextInt();
        scanner.nextLine();

        String[] subjects = new String[subjectCount];
        System.out.println("\nEnter subject names:");
        for (int j = 0; j < subjectCount; j++) {
            System.out.print("Subject " + (j + 1) + ": ");
            subjects[j] = scanner.nextLine();
        }

        String[] studentNames = new String[studentCount];
        double[][] grades = new double[studentCount][subjectCount];
        double[] averages = new double[studentCount];

        for (int i = 0; i < studentCount; i++) {
            System.out.print("\nName of Student " + (i + 1) + ": ");
            studentNames[i] = scanner.nextLine();

            System.out.println("Enter grades for each subject:");
            double sum = 0;

            for (int j = 0; j < subjectCount; j++) {
                System.out.print(subjects[j] + ": ");
                grades[i][j] = scanner.nextDouble();
                sum += grades[i][j];
            }
            scanner.nextLine();

            averages[i] = sum / subjectCount;
        }

        // 5 & 6. Grades Report Table (2 decimal places sa average)
        System.out.println("\nGrades Report");
        System.out.printf("%-15s", "Student");
        for (int j = 0; j < subjectCount; j++) {
            System.out.printf(" %-12s", subjects[j]);
        }
        System.out.printf(" %-10s%n", "Average");

        for (int i = 0; i < studentCount; i++) {
            System.out.printf("%-15s", studentNames[i]);
            for (int j = 0; j < subjectCount; j++) {
                System.out.printf(" %-12.2f", grades[i][j]);
            }
            System.out.printf(" %-10.2f%n", averages[i]);
        }

        scanner.close();
    }
}