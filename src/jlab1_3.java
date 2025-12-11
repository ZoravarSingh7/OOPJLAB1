// Aim: Write a program to print the week day for the given day number using switch case statement.
// Input: Day number (1–7)
// Output: Corresponding weekday (Monday–Sunday)

import java.util.Scanner;

public class jlab1_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input: Take the day number from user
        System.out.print("Enter the Day Number (1 to 7): ");
        int dayNo = sc.nextInt();

        String dayName;

        // Using switch-case to find the corresponding weekday
        switch (dayNo) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day number! Please enter a number between 1 and 7.";
        }

        // Output: Display the weekday
        System.out.println("Week Day: " + dayName);

        sc.close();
    }
}
