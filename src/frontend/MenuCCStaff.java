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
import repo.InternshipLevel;
import repo.SortBy;
import repo.Status;
import repo.repository;

public class MenuCCStaff {
    public static void menuCCStaff(repository repo, Scanner sc, CCStaff staff) {
        int choice;
        UserPreferences prefs = staff.getPrefs();
        System.out.println("Welcome, " + staff.getName() + " (Department: " + staff.getStaffDepartment() + ")");

        do {
            staff.dashboard(repo);
            System.out.println("1. Approve Company Representative");
            System.out.println("2. Approve/Reject Internship Opportunity");
            System.out.println("3. Approve/Reject Withdrawal Request");
            System.out.println("4. Generate Report (Filter/Sort Internships)");
            System.out.println("5. Logout");

            choice = getValidatedChoice(sc, 1, 5);

            if (choice == -1) {
                return; 
            }

            switch (choice) {
                case 1 -> { // Approve Company Representative
                    staff.viewPendingCompanyReps(repo);
                    System.out.println("Pls enter representative number to approve:");
                    int repIndex = getValidatedChoice(sc, 1, repo.getPendingCompanyReps().size());
                    if (repIndex == -1) {
                        break;
                    }
                    repIndex -= 1;
                    CR repToApprove = repo.getPendingCompanyReps().get(repIndex);
                    staff.approveCompanyRep(repToApprove);
                    repo.getCompanyReps().add(repToApprove);
                    repo.getPendingCompanyReps().remove(repToApprove);
                }
                case 2 -> { // Approve/Reject Internship Opportunity
                    staff.viewPendingInternships(repo);
                    System.out.println("Pls enter internship number to approve/reject:");
                    int internIndex = getValidatedChoice(sc, 1, repo.getPendingInternships().size());
                    if (internIndex == -1) {
                        break;
                    }
                    internIndex -= 1;
                    Internship intern = repo.getPendingInternships().get(internIndex);

                    System.out.println("1. Approve Internship Opportunity");
                    System.out.println("2. Reject Internship Opportunity");
                    System.out.println("3. Return to menu");
                    int selInternIndex = getValidatedChoice(sc, 1, 3);
                    if (selInternIndex == -1) {
                        break;
                    }

                    // --- Nested switch 1 ---
                    switch (selInternIndex) {
                        case 1 -> { // Approve Internship Opportunity
                            staff.approveInternshipOpportunity(intern);
                            repo.getInternships().add(intern);
                            repo.getPendingInternships().remove(intern);
                        }
                        case 2 -> { // Reject internship opportunity
                            staff.rejectInternshipOpportunity(intern);
                            repo.getPendingInternships().remove(intern);
                        }
                        case 3 -> { // Return to menu
                            break;
                        }
                    }
                }
                case 3 -> { // Approve/Reject Withdrawal Request
                    staff.viewPendingWithdrawals(repo);
                    System.out.println("Pls enter withdrawal request number to approve:");
                    int withdrawIndex = getValidatedChoice(sc, 1, repo.getWithdrawals().size());
                    if (withdrawIndex == -1) {
                        break;
                    }
                    withdrawIndex -= 1;
                    InternshipApplication app = repo.getWithdrawals().get(withdrawIndex);

                    System.out.println("1. Approve Withdrawal");
                    System.out.println("2. Reject Withdrawal");
                    System.out.println("3. Return to menu");
                    int selWithdrawIndex = getValidatedChoice(sc, 1, 3);
                    if (selWithdrawIndex == -1) {
                        break;
                    }

                    // --- Nested switch 2 ---
                    switch (selWithdrawIndex) {
                        case 1 -> { // Approve Withdrawal
                            staff.approveWithdrawal(app);
                            repo.getWithdrawals().remove(app);
                        }
                        case 2 -> { // Reject Withdrawal
                            staff.rejectWithdrawal(app);
                            repo.getWithdrawals().remove(app);
                        }
                        case 3 -> { // Return to menu
                            break;
                        }
                    }
                }
                case 4 -> { // Generate Report (Filter/Sort Internships)
                    int filterChoice;
                    do {
                        System.out.println("1. View All Internships");
                        System.out.println("2. Set Filters");
                        System.out.println("3. Set Sorting");
                        System.out.println("4. Clear Filters and Sorting");
                        System.out.println("5. Back to Main Menu");
                        filterChoice = getValidatedChoice(sc, 1, 5);
                        if (filterChoice == -1) {
                            break;
                        }

                        // --- REFACTOR: Nested switch 3 ---
                        switch (filterChoice) {
                            case 1 -> staff.viewInternships(repo, prefs);
                            case 2 -> { // Set Filters
                                int setFilterChoice;
                                do {
                                    System.out.println("Set Filters:");
                                    System.out.println("1. Major");
                                    System.out.println("2. Internship Level");
                                    System.out.println("3. Status");
                                    System.out.println("4. Closing Date From");
                                    System.out.println("5. Closing Date To");
                                    System.out.println("6. Company Name");
                                    System.out.println("7. Back");
                                    setFilterChoice = getValidatedChoice(sc, 1, 7);
                                    if (setFilterChoice == -1) {
                                        break;
                                    }

                                    // --- Nested switch 4 ---
                                    switch (setFilterChoice) {
                                        case 1 -> {
                                            System.out.println("Enter Major to filter by:");
                                            String majorFilter = sc.nextLine();
                                            prefs.setMajorFilter(majorFilter);
                                        }
                                        case 2 -> {
                                            try {
                                                System.out.println("Enter Internship Level to filter by (BASIC, INTERMEDIATE, ADVANCED):");
                                                String levelStr = sc.nextLine();
                                                prefs.setLevelFilter(InternshipLevel.valueOf(levelStr.toUpperCase()));
                                                System.out.println("Filter set to: " + levelStr.toUpperCase());
                                            } catch (IllegalArgumentException e) {
                                                System.out.println("Invalid Level. Please enter BASIC, INTERMEDIATE, or ADVANCED.");
                                            }
                                        }
                                        case 3 -> {
                                            try {
                                                System.out.println("Enter Status to filter by (OPEN, CLOSED):");
                                                String statusStr = sc.nextLine();
                                                prefs.setStatusFilter(Status.valueOf(statusStr.toUpperCase()));
                                                System.out.println("Filter set to: " + statusStr.toUpperCase());
                                            } catch (IllegalArgumentException e) {
                                                System.out.println("Invalid Status. Please enter OPEN or CLOSED.");
                                            }
                                        }
                                        case 4 -> {
                                            try {
                                                System.out.println("Enter Closing Date From (YYYY-MM-DD):");
                                                String dateFromStr = sc.nextLine();
                                                prefs.setClosingDateFrom(LocalDate.parse(dateFromStr));
                                                System.out.println("Filter set to: " + dateFromStr);
                                            } catch (DateTimeParseException e) {
                                                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                                            }
                                        }
                                        case 5 -> {
                                            try {
                                                System.out.println("Enter Closing Date To (YYYY-MM-DD):");
                                                String dateToStr = sc.nextLine();
                                                prefs.setClosingDateTo(LocalDate.parse(dateToStr));
                                                System.out.println("Filter set to: " + dateToStr);
                                            } catch (DateTimeParseException e) {
                                                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                                            }
                                        }
                                        case 6 -> {
                                            System.out.println("Enter Company Name to filter by:");
                                            String companyNameFilter = sc.nextLine();
                                            prefs.setCompanyNameFilter(companyNameFilter);
                                        }
                                        case 7 -> System.out.println("Returning to filter menu...");
                                        default -> System.out.println("Invalid choice.");
                                    }
                                } while (setFilterChoice != 7);
                            }
                            case 3 -> { // Set Sorting
                                int setSortby;
                                do {
                                    System.out.println("Set Sorting:");
                                    System.out.println("1. Title");
                                    System.out.println("2. Level");
                                    System.out.println("3. Company Name");
                                    System.out.println("4. Closing Date");
                                    System.out.println("5. Opening Date");
                                    System.out.println("6. Back");
                                    setSortby = getValidatedChoice(sc, 1, 6);
                                    if (setSortby == -1) {
                                        break;
                                    }

                                    // --- Nested switch 5 ---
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
                                        case 6 -> System.out.println("Returning to filter menu...");
                                        default -> System.out.println("Invalid choice.");
                                    }
                                } while (setSortby != 6);
                            }
                            case 4 -> {
                                prefs.setDefault();
                                System.out.println("Filters cleared.");
                            }
                            case 5 -> System.out.println("Returning to main menu...");
                        }
                    } while (filterChoice != 5);
                }
                case 5 -> System.out.println("Logging out...");
            }
        } while (choice != 5);
    }
}