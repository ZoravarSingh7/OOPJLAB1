// Aim: Write a program to print your name, roll no, section, and branch in separate lines.
// Input: Mention Name, Roll no, Section, and Branch
// Output: Display Name, Roll No, Section, and Branch on separate lines
import java.util.Scanner;
public class jlab1{
    public static void main(String[] args) {
        // Create a Scanner object to take input from user
        Scanner sc = new Scanner(System.in);

        // Taking user input
        System.out.print("Enter your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter your Roll No: ");
        String rollNo = sc.nextLine();

        System.out.print("Enter your Section: ");
        String section = sc.nextLine();

        System.out.print("Enter your Branch: ");
        String branch = sc.nextLine();

        // Printing output
        System.out.println("\n--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Section: " + section);
        System.out.println("Branch: " + branch);

        // Close the scanner
        sc.close();
    }
}
