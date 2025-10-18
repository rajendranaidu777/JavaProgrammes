package prac.java;

import java.util.Scanner;

public class arrais {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Input number of students and subjects
        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        // Step 2: Declare 2D array
        int[][] marks = new int[students][subjects];

        // Step 3: Input marks for each student
        for (int i = 0; i < students; i++) {
            System.out.println("Enter marks for Student " + (i + 1) + ":");
            for (int j = 0; j < subjects; j++) {
                System.out.print("  Subject " + (j + 1) + ": ");
                marks[i][j] = sc.nextInt();
            }
        }

        // Step 4: Display the table
        System.out.println("\n--- Student Marks Table ---");
        System.out.print("Student\t");
        for (int j = 0; j < subjects; j++) {
            System.out.print("Sub" + (j + 1) + "\t");
        }
        System.out.println();

        for (int i = 0; i < students; i++) {
            System.out.print("S" + (i + 1) + "\t");
            for (int j = 0; j < subjects; j++) {
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}

