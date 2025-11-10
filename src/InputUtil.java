package src;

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
}

