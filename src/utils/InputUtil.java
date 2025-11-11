package utils;

import java.time.LocalDate;
import java.util.Scanner;

public final class InputUtil {
    private InputUtil() { }

    public static int getValidatedChoice(Scanner sc, int min, int max) {
        int choice;
        while (true) {
            System.out.print("Enter your choice: ");
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter a number between "
                                   + min + " and " + max + ".");
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    public static LocalDate getValidatedDate(Scanner sc) {
        String datePattern = "\\d{4}-\\d{2}-\\d{2}";
        LocalDate date;
        while (true) {
            System.out.print("Enter date (YYYY-MM-DD): ");
            String dateInput = sc.nextLine().trim();
            if (dateInput.matches(datePattern)) {
                try {date = LocalDate.parse(dateInput);} catch (Exception e) {
                    System.out.println("Invalid date. Please enter a valid date in YYYY-MM-DD format.");
                    continue;
                }
                return date;
            } else {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }

    public static String getValidUserID(Scanner sc, char firstChar, int length) {
        String userID;
        String pattern = firstChar + "\\d{" + (length - 1) + "}";
        while (true) {
            System.out.print("Enter UserID: ");
            userID = sc.nextLine().trim();
            if (userID.matches(pattern)) {
                return userID;
            } else {
                System.out.println("Invalid UserID format. It should start with '" + firstChar + "' followed by " + (length - 1) + " digits.");
            }
        }
    }
}

