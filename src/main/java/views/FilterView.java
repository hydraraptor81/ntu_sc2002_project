package views;

import java.time.LocalDate;
import java.util.Scanner;
import models2.InternshipLevel;
import models2.SortBy;
import models2.Status;
import models2.UserPreferences;
import utils.InputUtil;

public class FilterView {

    public void displayFilterMenu(Scanner sc, UserPreferences prefs) {
        boolean keepFiltering = true;
        while (keepFiltering) {
            System.out.println("\n--- Filter & Sort Settings ---");
            System.out.println("1. Set Filter by Major");
            System.out.println("2. Set Filter by Level");
            System.out.println("3. Set Filter by Status");
            System.out.println("4. Set Filter by Company");
            System.out.println("5. Set Sort By");
            System.out.println("6. Clear All Filters");
            System.out.println("7. Back to Main Menu");

            int choice = InputUtil.getValidatedChoice(sc, 1, 7);

            switch (choice) {
                case 1 -> setMajorFilter(sc, prefs);
                case 2 -> setLevelFilter(sc, prefs);
                case 3 -> setStatusFilter(sc, prefs);
                case 4 -> setCompanyNameFilter(sc, prefs);
                case 5 -> setSortBy(sc, prefs);
                case 6 -> {
                    prefs.setDefault();
                    System.out.println("All filters and sorting reset to default.");
                }
                case 7 -> keepFiltering = false;
            }
        }
    }

    private void setMajorFilter(Scanner sc, UserPreferences prefs) {
        System.out.println("Select Preferred Major:");
        for (int i = 0; i < InputUtil.VALID_MAJORS.length; i++) {
            System.out.println((i + 1) + ". " + InputUtil.VALID_MAJORS[i]);
        }
        int majorIndex = InputUtil.getValidatedChoice(sc, 1, InputUtil.VALID_MAJORS.length);
        if (majorIndex == -1) return;
        String major = InputUtil.VALID_MAJORS[majorIndex - 1];
        prefs.setMajorFilter(major);
        System.out.println("Filter set to: " + major);
    }

    private void setLevelFilter(Scanner sc, UserPreferences prefs) {
        System.out.println("Select Level:");
        System.out.println("1. BASIC");
        System.out.println("2. INTERMEDIATE");
        System.out.println("3. ADVANCED");
        int levelChoice = InputUtil.getValidatedChoice(sc, 1, 3);
        if (levelChoice == -1) return;

        InternshipLevel level = switch (levelChoice) {
            case 1 -> InternshipLevel.BASIC;
            case 2 -> InternshipLevel.INTERMEDIATE;
            case 3 -> InternshipLevel.ADVANCED;
            default -> null;
        };
        prefs.setLevelFilter(level);
        System.out.println("Filter set to: " + level);
    }

    private void setStatusFilter(Scanner sc, UserPreferences prefs) {
        System.out.println("Select Status:");
        System.out.println("1. PENDING");
        System.out.println("2. APPROVED");
        System.out.println("3. REJECTED");
        System.out.println("4. FILLED");
        int statusChoice = InputUtil.getValidatedChoice(sc, 1, 4);
        if (statusChoice == -1) return;

        Status status = switch (statusChoice) {
            case 1 -> Status.PENDING;
            case 2 -> Status.APPROVED;
            case 3 -> Status.REJECTED;
            case 4 -> Status.FILLED;
            default -> null;
        };
        prefs.setStatusFilter(status);
        System.out.println("Filter set to: " + status);
    }

    private void setCompanyNameFilter(Scanner sc, UserPreferences prefs) {
        System.out.println("Enter Company Name to filter by:");
        String company = sc.nextLine().trim();
        prefs.setCompanyNameFilter(company);
        System.out.println("Filter set to: " + company);
    }

    private void setSortBy(Scanner sc, UserPreferences prefs) {
        System.out.println("Select Sort By:");
        System.out.println("1. Title");
        System.out.println("2. Company Name");
        System.out.println("3. Level");
        System.out.println("4. Opening Date");
        System.out.println("5. Closing Date");
        int sortChoice = InputUtil.getValidatedChoice(sc, 1, 5);
        if (sortChoice == -1) return;

        SortBy sortBy = switch (sortChoice) {
            case 1 -> SortBy.TITLE;
            case 2 -> SortBy.COMPANYNAME;
            case 3 -> SortBy.LEVEL;
            case 4 -> SortBy.OPENINGDATE;
            case 5 -> SortBy.CLOSINGDATE;
            default -> SortBy.TITLE;
        };
        prefs.setSortBy(sortBy);

        System.out.println("Set Order:");
        System.out.println("1. Ascending");
        System.out.println("2. Descending");
        int orderChoice = InputUtil.getValidatedChoice(sc, 1, 2);
        if (orderChoice == -1) return;

        prefs.setAscending(orderChoice == 1);
        System.out.println("Sorting set to: " + sortBy + " " + (prefs.isAscending() ? "Ascending" : "Descending"));
    }
}