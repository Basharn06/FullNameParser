package com.pluralsight;
import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose a format:");
        System.out.println("1 - First and Last name");
        System.out.println("2 - First, Middle, and Last name");
        System.out.print("Enter 1 or 2: ");
        int choice = scanner.nextInt();
        scanner.nextLine();


        if (choice == 1) {
            System.out.print("Please enter your name (first last): ");
        } else {
            System.out.print("Please enter your name (first middle last): ");
        }

        String fullName = scanner.nextLine().trim();
        String[] parts = fullName.split(" ");


        String firstName = parts[0];
        String middleName = "(none)";
        String lastName = "";


        if (choice == 1 && parts.length == 2) {
            lastName = parts[1];
        } else if (choice == 2 && parts.length == 3) {
            middleName = parts[1];
            lastName = parts[2];
        }


        System.out.println("First name: " + firstName);
        System.out.println("Middle name: " + middleName);
        System.out.println("Last name: " + lastName);
    }
}
