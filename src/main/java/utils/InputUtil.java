package utils;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.ArrayList;
import repo.Repository;
import models.*;

public final class InputUtil {
    private InputUtil() { }

    public static int getValidatedChoice(Scanner sc, int min, int max) {
        int choice;
        while (true) {
            System.out.print("Enter your choice (Enter -1 to quit): ");
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine();
                if (choice == -1){
                    return choice;
                }
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("Invalid choice. Please enter a number " +
                "between " + min + " and " + max + ".");
            } else {
                System.out.println("Invalid input. " +
                "Please enter a valid number.");
                sc.nextLine();
            }
        }
    }

    public static LocalDate getValidatedDate(Scanner sc) {
        String datePattern = "\\d{4}-\\d{2}-\\d{2}";
        LocalDate date;
        while (true) {
            System.out.print("Enter date (YYYY-MM-DD) (Enter -1 to quit): ");
            String dateInput = sc.nextLine().trim();
            if (dateInput.equals("-1")){
                return null;
            }
            if (dateInput.matches(datePattern)) {
                try {date = LocalDate.parse(dateInput);} catch (Exception e) {
                    System.out.println("Invalid date. " +
                    "Please enter a valid date in YYYY-MM-DD format.");
                    continue;
                }
                return date;
            } else {
                System.out.println("Invalid date format. " +
                "Please use YYYY-MM-DD.");
            }
        }
    }

    public static String getValidStudentID(Scanner sc,
    ArrayList<InternshipApplication> applications) {
        String userId;
        String studentIdPattern = "[uU]\\d{7}[a-zA-Z]";
        while (true) {
            System.out.print("Enter UserID (Enter -1 to quit): ");
            userId = sc.nextLine().trim();
            if (userId.equals("-1")){
                return null;
            }
            if (!userId.matches(studentIdPattern)){
                System.out.println("Invalid StudentID format. " +
                "It should start with U followed by 7 digits and a letter.");
                continue;
            }
            for (int i = 0 ; i< applications.size(); i++){
                if (userId.equalsIgnoreCase(applications.get(i).getStudent().getUserID())){
                    return userId;
                }
            }
        }
    }
    public static final String[] VALID_MAJORS = {
        "Computer Science",
        "Data Science & AI",
        "Computer Engineering",
        "Information Engineering & Media"
    };
}

