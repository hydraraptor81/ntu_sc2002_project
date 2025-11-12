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
import repo.*;

public class MenuStudent {
    public static void menuStudent(repository repo, Scanner sc, Student student) {
        int choice;
        UserPreferences prefs = student.getPrefs();

        if (student.getYearOfStudy() <= 2) {
            System.out.println("As a Year 1/2 student, your view is automatically filtered for BASIC internships.");
        }

        System.out.println("Welcome, " + student.getName() + " (Student)");
        do {
            boolean haveApplied = student.dashboard();
            
            System.out.println("1. View Available Internships");
            System.out.println("2. Accept Applications (Only for Successful Applications)");
            System.out.println("3. Logout");
            choice = getValidatedChoice(sc, 1, 3);
            if (choice == -1) {
                return;
            }
            switch (choice) {
                case 1 -> {
                    // View Available Internships
                    int filterChoice;
                    do {
                        System.out.println("1. View All Internships");
                        System.out.println("2. Set Filters");
                        System.out.println("3. Set Sorting");
                        System.out.println("4. Clear Filters and Sorting");
                        System.out.println("5. Apply for Internships");
                        System.out.println("6. Back to Main Menu");
                        filterChoice = getValidatedChoice(sc, 1, 6);
                        
                        if (filterChoice == -1) break; 

                        switch (filterChoice) {
                            case 1 -> student.viewInternships(repo, prefs);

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
                                    switch (setFilterChoice) {
                                        case 1 -> {
                                            System.out.println("Enter Major to filter by:");
                                            String majorFilter = sc.nextLine();
                                            prefs.setMajorFilter(majorFilter);
                                        }
                                        case 2 -> { 
                                            if (student.getYearOfStudy() <= 2) {
                                                System.out.println("As a Year 1/2 student, you can only see BASIC level internships.");
                                                prefs.setLevelFilter(InternshipLevel.BASIC);
                                            } else {
                                                try {
                                                    System.out.println("Enter Internship Level to filter by (BASIC, INTERMEDIATE, ADVANCED):");
                                                    String levelStr = sc.nextLine().trim(); 
                                                    prefs.setLevelFilter(InternshipLevel.valueOf(levelStr.toUpperCase()));
                                                    System.out.println("Filter set to: " + levelStr.toUpperCase());
                                                } catch (IllegalArgumentException e) {
                                                    System.out.println("Invalid Level. Please enter BASIC, INTERMEDIATE, or ADVANCED.");
                                                }
                                            }
                                        }
                                        case 3 -> { 
                                            try {
                                                System.out.println("Enter Status to filter by (OPEN, CLOSED):");
                                                String statusStr = sc.nextLine().trim();
                                                prefs.setStatusFilter(Status.valueOf(statusStr.toUpperCase()));
                                                System.out.println("Filter set to: " + statusStr.toUpperCase());
                                            } catch (IllegalArgumentException e) {
                                                System.out.println("Invalid Status. Please enter OPEN or CLOSED.");
                                            }
                                        }
                                        case 4 -> { 
                                            try {
                                                System.out.println("Enter Closing Date From (YYYY-MM-DD):");
                                                String dateFromStr = sc.nextLine().trim();
                                                prefs.setClosingDateFrom(LocalDate.parse(dateFromStr));
                                                System.out.println("Filter set to: " + dateFromStr);
                                            } catch (DateTimeParseException e) {
                                                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
                                            }
                                        }
                                        case 5 -> { 
                                            try {
                                                System.out.println("Enter Closing Date To (YYYY-MM-DD):");
                                                String dateToStr = sc.nextLine().trim();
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
                                        case 7 -> System.out.println("Returning to previous menu...");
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
                            case 4 -> { // Clear Filters
                                prefs.setDefault();
                                prefs.setMajorFilter(student.getMajor());
                                if (student.getYearOfStudy() <= 2) {
                                    prefs.setLevelFilter(InternshipLevel.BASIC);
                                }
                                System.out.println("Filters cleared and reset to your profile defaults.");
                            }
                            case 5 -> { // Apply for Internships
                                ArrayList<Internship> filteredInternships = student.viewInternships(repo, prefs);
                                if (filteredInternships.isEmpty()) {
                                    System.out.println("No internships matching your filters to apply for.");
                                    break;
                                }
                                System.out.println("Enter the internship number to apply for:");
                                int index = getValidatedChoice(sc, 1, filteredInternships.size());
                                if (index == -1) {
                                    break;
                                }
                                index -= 1;
                                String result = student.applyForInternship(filteredInternships.get(index));
                                System.out.println(result);
                            }
                            case 6 -> System.out.println("Returning to Main Menu...");
                            default -> System.out.println("Invalid choice. Try again.");
                        }
                    } while (filterChoice != 6);
                }
                case 2 -> { // Accept Applications
                    if (!haveApplied) {
                        System.out.println("You have no applications to accept.");
                        break;
                    }
                    
                    System.out.println("Enter the application number to accept (based on the list above):");     
                    int internNum = getValidatedChoice(sc, 1, student.getApplications().size());
                    if (internNum == -1) {
                        break;
                    }
                    internNum -= 1; 

                    InternshipApplication appToAccept = student.getApplications().get(internNum);
                    
                    boolean result = student.acceptInternship(appToAccept.getInternship());
                    
                    if (result) {
                        System.out.println("Internship accepted successfully.");
                    } else {
                    }
                }
                
                case 3 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }
}