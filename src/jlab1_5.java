// Aim: Write a program in Java to take first name and last name from user
// and print both in one line as last name followed by first name.

import java.util.Scanner;

public class jlab1_5{
    public static void main(String[] args) {
        // Step 1: Create Scanner object to take input from the user
        Scanner sc = new Scanner(System.in);

        // Step 2: Take input for first name
        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        // Step 3: Take input for last name
        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        // Step 4: Display last name followed by first name
        System.out.println("Output: " + lastName + " " + firstName);

        // Step 5: Close the scanner
        sc.close();
    }
}
