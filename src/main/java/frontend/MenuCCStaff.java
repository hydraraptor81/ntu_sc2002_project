package frontend;

import static utils.InputUtil.getValidatedChoice;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import models.CCStaff;
import models.CR;
import models.Internship;
import models.InternshipApplication;
import models.User;
import models.UserPreferences;
import models2.InternshipLevel;
import models2.SortBy;
import models2.Status;
import repo.Repository;

public class MenuCCStaff {

    public static void menuCCStaff(Repository repo, Scanner sc, CCStaff staff) {
        UserPreferences prefs = staff.getPrefs();
        System.out.println("Welcome, " + staff.getName() +
                " (Department: " + staff.getStaffDepartment() + ")");

        while (true) {
            staff.dashboard(repo);
            printMainMenu();
            int choice = getValidatedChoice(sc, 1, 5);

            if (choice == -1) return;

            switch (choice) {
                case 1 -> handleApproveCompanyRepresentative(repo, sc, staff);
                case 2 -> handleApproveRejectInternship(repo, sc, staff);
                case 3 -> handleApproveRejectWithdrawal(repo, sc, staff);
                case 4 -> handleGenerateReport(repo, sc, staff, prefs);
                case 5 -> {
                    System.out.println("Logging out...");
                    return;
                }
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("1. Approve Company Representative");
        System.out.println("2. Approve/Reject Internship Opportunity");
        System.out.println("3. Approve/Reject Withdrawal Request");
        System.out.println("4. Generate Report (Filter/Sort Internships)");
        System.out.println("5. Logout");
    }

    private static void handleApproveCompanyRepresentative(Repository repo,
    Scanner sc, CCStaff staff) {
        staff.viewPendingCompanyReps(repo);
        System.out.println("Pls enter representative number to approve:");
        int repIndex = getValidatedChoice(sc, 1,
        repo.getPendingCompanyReps().size());
        if (repIndex == -1) return;

        CR repToApprove = repo.getPendingCompanyReps().get(repIndex - 1);
        staff.approveCompanyRep(repToApprove);
        repo.getCompanyReps().add(repToApprove);
        repo.getPendingCompanyReps().remove(repToApprove);
    }

    private static void handleApproveRejectInternship(Repository repo,
    Scanner sc, CCStaff staff) {
        staff.viewPendingInternships(repo);
        System.out.println("Pls enter internship number to approve/reject:");
        int internIndex = getValidatedChoice(sc, 1,
        repo.getPendingInternships().size());
        if (internIndex == -1) return;

        Internship intern = repo.getPendingInternships().get(internIndex - 1);
        int selInternIndex = promptInternshipAction(sc);
        if (selInternIndex == -1) return;

        switch (selInternIndex) {
            case 1 -> {
                staff.approveInternshipOpportunity(intern);
                repo.getInternships().add(intern);
                repo.getPendingInternships().remove(intern);
            }
            case 2 -> {
                staff.rejectInternshipOpportunity(intern);
                repo.getPendingInternships().remove(intern);
            }
            case 3 -> { /* Return to menu */ }
        }
    }

    private static int promptInternshipAction(Scanner sc) {
        System.out.println("1. Approve Internship Opportunity");
        System.out.println("2. Reject Internship Opportunity");
        System.out.println("3. Return to menu");
        return getValidatedChoice(sc, 1, 3);
    }

    private static void handleApproveRejectWithdrawal(Repository repo,
    Scanner sc, CCStaff staff) {
        staff.viewPendingWithdrawals(repo);
        System.out.println("Pls enter withdrawal request number to approve:");
        int withdrawIndex = getValidatedChoice(sc, 1,
        repo.getWithdrawals().size());
        if (withdrawIndex == -1) return;

        InternshipApplication app = repo.getWithdrawals().get(withdrawIndex - 1);
        int selWithdrawIndex = promptWithdrawalAction(sc);
        if (selWithdrawIndex == -1) return;

        switch (selWithdrawIndex) {
            case 1 -> {
                staff.approveWithdrawal(app);
                repo.getWithdrawals().remove(app);
            }
            case 2 -> {
                staff.rejectWithdrawal(app);
                repo.getWithdrawals().remove(app);
            }
            case 3 -> { /* Return to menu */ }
        }
    }

    private static int promptWithdrawalAction(Scanner sc) {
        System.out.println("1. Approve Withdrawal");
        System.out.println("2. Reject Withdrawal");
        System.out.println("3. Return to menu");
        return getValidatedChoice(sc, 1, 3);
    }

    private static void handleGenerateReport(Repository repo, Scanner sc,
    CCStaff staff, UserPreferences prefs) {
        while (true) {
            printReportSubMenu();
            int filterChoice = getValidatedChoice(sc, 1, 5);
            if (filterChoice == -1) return;

            switch (filterChoice) {
                case 1 -> staff.viewInternships(repo, prefs);
                case 2 -> handleSetFilters(sc, prefs);
                case 3 -> handleSetSorting(sc, prefs);
                case 4 -> {
                    prefs.setDefault();
                    System.out.println("Filters cleared.");
                }
                case 5 -> {
                    System.out.println("Returning to main menu...");
                    return;
                }
            }
        }
    }

    private static void printReportSubMenu() {
        System.out.println("1. View All Internships");
        System.out.println("2. Set Filters");
        System.out.println("3. Set Sorting");
        System.out.println("4. Clear Filters and Sorting");
        System.out.println("5. Back to Main Menu");
    }

    private static void handleSetFilters(Scanner sc, UserPreferences prefs) {
        while (true) {
            printFilterOptions();
            int setFilterChoice = getValidatedChoice(sc, 1, 7);
            if (setFilterChoice == -1) return;

            switch (setFilterChoice) {
                case 1 -> setMajorFilter(sc, prefs);
                case 2 -> setLevelFilter(sc, prefs);
                case 3 -> setStatusFilter(sc, prefs);
                case 4 -> setClosingDateFromFilter(sc, prefs);
                case 5 -> setClosingDateToFilter(sc, prefs);
                case 6 -> setCompanyNameFilter(sc, prefs);
                case 7 -> {
                    System.out.println("Returning to filter menu...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void printFilterOptions() {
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

    private static void setLevelFilter(Scanner sc, UserPreferences prefs) {
        try {
            System.out.println("Enter Internship Level to filter by (BASIC, " +
            "INTERMEDIATE, ADVANCED):");
            String levelStr = sc.nextLine();
            prefs.setLevelFilter(InternshipLevel.valueOf(levelStr.toUpperCase()));
            System.out.println("Filter set to: " + levelStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Level. Please enter BASIC, " +
            "INTERMEDIATE, or ADVANCED.");
        }
    }

    private static void setStatusFilter(Scanner sc, UserPreferences prefs) {
        try {
            System.out.println("Enter Status to filter by (OPEN, CLOSED):");
            String statusStr = sc.nextLine();
            prefs.setStatusFilter(Status.valueOf(statusStr.toUpperCase()));
            System.out.println("Filter set to: " + statusStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Status. Please enter OPEN or CLOSED.");
        }
    }

    private static void setClosingDateFromFilter(Scanner sc,
    UserPreferences prefs) {
        try {
            System.out.println("Enter Closing Date From (YYYY-MM-DD):");
            String dateFromStr = sc.nextLine();
            prefs.setClosingDateFrom(LocalDate.parse(dateFromStr));
            System.out.println("Filter set to: " + dateFromStr);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Please use YYYY-MM-DD.");
        }
    }

    private static void setClosingDateToFilter(Scanner sc, UserPreferences prefs) {
        try {
            System.out.println("Enter Closing Date To (YYYY-MM-DD):");
            String dateToStr = sc.nextLine();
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
        while (true) {
            printSortOptions();
            int setSortby = getValidatedChoice(sc, 1, 6);
            if (setSortby == -1) return;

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
                case 6 -> {
                    System.out.println("Returning to filter menu...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void printSortOptions() {
        System.out.println("Set Sorting:");
        System.out.println("1. Title");
        System.out.println("2. Level");
        System.out.println("3. Company Name");
        System.out.println("4. Closing Date");
        System.out.println("5. Opening Date");
        System.out.println("6. Back");
    }
}

