// Aim: Program to check whether a user-entered number is palindrome or not.
// Input: Mention the number in the program or enter during execution
// Output: Display whether the number is palindrome or not

import java.util.Scanner;

public class jlab1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: Take number from user
        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int originalNumber = number; // Store original number
        int reversedNumber = 0;
        int remainder;

        // Reverse the number
        while (number != 0) {
            remainder = number % 10;             // Get last digit
            reversedNumber = reversedNumber * 10 + remainder; // Build reversed number
            number = number / 10;                 // Remove last digit
        }

        // Check palindrome condition
        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " is a Palindrome number.");
        } else {
            System.out.println(originalNumber + " is NOT a Palindrome number.");
        }

        sc.close();
    }
}
