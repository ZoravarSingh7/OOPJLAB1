// Aim: Write a program to print the corresponding grade for the given mark using if..else statement.

import java.util.Scanner;

public class jlab1_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: Take marks from user
        System.out.print("Enter your marks (out of 100): ");
        int marks = sc.nextInt();

        // Using if..else statements to determine grade
        char grade;

        if (marks >= 90) {
            grade = 'O';  // Outstanding
        } else if (marks >= 80) {
            grade = 'E';  // Excellent
        } else if (marks >= 70) {
            grade = 'A';  // Very Good
        } else if (marks >= 60) {
            grade = 'B';  // Good
        } else if (marks >= 50) {
            grade = 'C';  // Satisfactory
        } else {
            grade = 'F';  // Fail
        }

        // Output: Display the grade
        System.out.println("Your Grade is: " + grade);

        sc.close();
    }
}
