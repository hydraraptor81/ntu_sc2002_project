package frontend;

import static utils.InputUtil.getValidatedChoice;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import models.Internship;
import models.InternshipApplication;
import models.Student;
import models.UserPreferences;
import models2.InternshipLevel;
import models2.SortBy;
import models2.Status;
import repo.*;

public class MenuStudent {
    public static void menuStudent(Repository repo, Scanner sc, Student student) {
        int choice;
        UserPreferences prefs = student.getPrefs();

        if (student.getYearOfStudy() <= 2) {
            System.out.println("As a Year 1/2 student, your view is automatically filtered for BASIC internships.");
        }

        System.out.println("Welcome, " + student.getName() + " (Student)");
        do {
            student.dashboard();
            displayMainMenu();
            choice = getValidatedChoice(sc, 1, 3);

            if (choice == -1) return;

            switch (choice) {
                case 1 -> handleViewInternships(repo, sc, student, prefs);
                case 2 -> handleAcceptApplications(sc, student);
                case 3 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }

    private static void displayMainMenu() {
        System.out.println("1. View Available Internships");
        System.out.println("2. Accept Applications (Only for Successful Applications)");
        System.out.println("3. Logout");
    }

    private static void handleViewInternships(Repository repo, Scanner sc, Student student, UserPreferences prefs) {
        int filterChoice;
        do {
            displayInternshipSubMenu();
            filterChoice = getValidatedChoice(sc, 1, 6);

            if (filterChoice == -1) break;

            switch (filterChoice) {
                case 1 -> student.viewInternships(repo, prefs);
                case 2 -> handleSetFilters(sc, student, prefs);
                case 3 -> handleSetSorting(sc, prefs);
                case 4 -> clearFilters(prefs, student);
                case 5 -> applyForInternship(sc, repo, student, prefs);
                case 6 -> System.out.println("Returning to Main Menu...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (filterChoice != 6);
    }

    private static void displayInternshipSubMenu() {
        System.out.println("--- Internship Options ---");
        System.out.println("1. View All Internships");
        System.out.println("2. Set Filters");
        System.out.println("3. Set Sorting");
        System.out.println("4. Clear Filters and Sorting");
        System.out.println("5. Apply for Internships");
        System.out.println("6. Back to Main Menu");
    }

    private static void handleSetFilters(Scanner sc, Student student, UserPreferences prefs) {
        int setFilterChoice;
        do {
            displayFilterOptions();
            setFilterChoice = getValidatedChoice(sc, 1, 7);

            if (setFilterChoice == -1) break;

            switch (setFilterChoice) {
                case 1 -> setMajorFilter(sc, prefs);
                case 2 -> setLevelFilter(sc, student, prefs);
                case 3 -> setStatusFilter(sc, prefs);
                case 4 -> setClosingDateFromFilter(sc, prefs);
                case 5 -> setClosingDateToFilter(sc, prefs);
                case 6 -> setCompanyNameFilter(sc, prefs);
                case 7 -> System.out.println("Returning to previous menu...");
                default -> System.out.println("Invalid choice.");
            }
        } while (setFilterChoice != 7);
    }

    private static void displayFilterOptions() {
        System.out.println("Set Filters:");
        System.out.println("1. Major");
        System.out.println("2. Internship Level");
        System.out.println("3. Status");
        System.out.println("4. Closing Date From");
        System.out.println("5. Closing Date To");
        System.out.println("6. Company Name");
        System.out.println("7. Back");
    }

    private static void setMajorFilter(Scanner sc, UserPreferences prefs) {
        System.out.println("Enter Major to filter by:");
        String majorFilter = sc.nextLine();
        prefs.setMajorFilter(majorFilter);
    }

    private static void setLevelFilter(Scanner sc, Student student, UserPreferences prefs) {
        if (student.getYearOfStudy() <= 2) {
            System.out.println("As a Year 1/2 student, you can only see BASIC level internships.");
            prefs.setLevelFilter(InternshipLevel.BASIC);
            return;
        }

        try {
            System.out.println("Enter Internship Level to filter by (BASIC, INTERMEDIATE, ADVANCED):");
            String levelStr = sc.nextLine().trim();
            prefs.setLevelFilter(InternshipLevel.valueOf(levelStr.toUpperCase()));
            System.out.println("Filter set to: " + levelStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Level. Please enter BASIC, INTERMEDIATE, or ADVANCED.");
        }
    }

    private static void setStatusFilter(Scanner sc, UserPreferences prefs) {
        try {
            System.out.println("Enter Status to filter by (OPEN, CLOSED):");
            String statusStr = sc.nextLine().trim();
            prefs.setStatusFilter(Status.valueOf(statusStr.toUpperCase()));
            System.out.println("Filter set to: " + statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Status. Please enter OPEN or CLOSED.");
        }
    }

    private static void setClosingDateFromFilter(Scanner sc, UserPreferences prefs) {
        try {
            System.out.println("Enter Closing Date From (YYYY-MM-DD):");
            String dateFromStr = sc.nextLine().trim();
            prefs.setClosingDateFrom(LocalDate.parse(dateFromStr));
            System.out.println("Filter set to: " + dateFromStr);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    private static void setClosingDateToFilter(Scanner sc, UserPreferences prefs) {
        try {
            System.out.println("Enter Closing Date To (YYYY-MM-DD):");
            String dateToStr = sc.nextLine().trim();
            prefs.setClosingDateTo(LocalDate.parse(dateToStr));
            System.out.println("Filter set to: " + dateToStr);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    private static void setCompanyNameFilter(Scanner sc, UserPreferences prefs) {
        System.out.println("Enter Company Name to filter by:");
        String companyNameFilter = sc.nextLine();
        prefs.setCompanyNameFilter(companyNameFilter);
    }

    private static void handleSetSorting(Scanner sc, UserPreferences prefs) {
        int setSortby;
        do {
            displaySortOptions();
            setSortby = getValidatedChoice(sc, 1, 6);

            if (setSortby == -1) break;

            switch (setSortby) {
                case 1 -> {
                    prefs.setSortBy(SortBy.TITLE);
                    System.out.println("Sort by Title set.");
                }
                case 2 -> {
                    prefs.setSortBy(SortBy.LEVEL);
                    System.out.println("Sort by Level set.");
                }
                case 3 -> {
                    prefs.setSortBy(SortBy.COMPANYNAME);
                    System.out.println("Sort by Company Name set.");
                }
                case 4 -> {
                    prefs.setSortBy(SortBy.CLOSINGDATE);
                    System.out.println("Sort by Closing Date set.");
                }
                case 5 -> {
                    prefs.setSortBy(SortBy.OPENINGDATE);
                    System.out.println("Sort by Opening Date set.");
                }
                case 6 -> System.out.println("Returning to previous menu...");
                default -> System.out.println("Invalid choice.");
            }
        } while (setSortby != 6);
    }

    private static void displaySortOptions() {
        System.out.println("Set Sorting:");
        System.out.println("1. Title");
        System.out.println("2. Level");
        System.out.println("3. Company Name");
        System.out.println("4. Closing Date");
        System.out.println("5. Opening Date");
        System.out.println("6. Back");
    }

    private static void clearFilters(UserPreferences prefs, Student student) {
        prefs.setDefault();
        prefs.setMajorFilter(student.getMajor());
        if (student.getYearOfStudy() <= 2) {
            prefs.setLevelFilter(InternshipLevel.BASIC);
        }
        System.out.println("Filters cleared and reset to your profile defaults.");
    }

    private static void applyForInternship(Scanner sc, Repository repo, Student student, UserPreferences prefs) {
        ArrayList<Internship> filteredInternships = student.viewInternships(repo, prefs);
        if (filteredInternships.isEmpty()) {
            System.out.println("No internships matching your filters to apply for.");
            return;
        }

        System.out.println("Enter the internship number to apply for:");
        int index = getValidatedChoice(sc, 1, filteredInternships.size());
        if (index == -1) return;

        String result = student.applyForInternship(filteredInternships.get(index - 1));
        System.out.println(result);
    }

    private static void handleAcceptApplications(Scanner sc, Student student) {
        if (student.getApplications().isEmpty()) {
            System.out.println("You have no applications to accept.");
            return;
        }

        System.out.println("Enter the application number to accept (based on the list above):");
        int internNum = getValidatedChoice(sc, 1, student.getApplications().size());
        if (internNum == -1) return;

        InternshipApplication appToAccept = student.getApplications().get(internNum - 1);
        boolean result = student.acceptInternship(appToAccept.getInternship());

        if (result) {
            System.out.println("Internship accepted successfully.");
        }
    }
}

