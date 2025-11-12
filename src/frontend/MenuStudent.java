package frontend;

import static utils.InputUtil.getValidatedChoice;

import java.util.ArrayList;
import java.util.Scanner;

import models.Internship;
import models.InternshipApplication;
import models.Student;
import models.UserPreferences;
import repo.*;

public class MenuStudent {
    public static void menuStudent(repository repo, Scanner sc, Student student){
        int choice;
        UserPreferences prefs = student.getPrefs();
        System.out.println("Welcome, " + student.getName() + " (Student)");
        do{
        boolean haveApplied = student.dashboard();
        System.out.println("1. View Available Internships");
        System.out.println("2. Accept Applications (Only for Successful Applications)");
        System.out.println("3. Logout");
        choice = getValidatedChoice(sc, 1, 3);
        if (choice == -1){
            return;
        }
        switch (choice){
            case 1 ->{
                // View Available Internships
                int filterChoice;
                do{
                    System.out.println("1. View All Internships");
                    System.out.println("2. Set Filters");
                    System.out.println("3. Set Sorting");
                    System.out.println("4. Clear Filters and Sorting");
                    System.out.println("5. Apply for Internships");
                    System.out.println("6. Back to Main Menu");
                    filterChoice = getValidatedChoice(sc, 1, 6);
                    if (filterChoice == -1) break;
                    switch (filterChoice){
                        case 1 -> student.viewInternships(repo, prefs);
                            
                        case 2 -> {
                            int setFilterChoice;
                            do{
                                System.out.println("Set Filters:");
                                System.out.println("1. Major");
                                System.out.println("2. Internship Level");
                                System.out.println("3. Status");
                                System.out.println("4. Closing Date From");
                                System.out.println("5. Closing Date To");
                                System.out.println("6. Company Name");
                                System.out.println("7. Back");
                                setFilterChoice = getValidatedChoice(sc, 1, 7);
                                if (setFilterChoice == -1){
                                    break;
                                }
                                switch (setFilterChoice){
                                    case 1 ->{
                                        System.out.println("Enter Major to filter by:");
                                        String majorFilter = sc.nextLine();
                                        prefs.setMajorFilter(majorFilter);
                                    }
                                    case 2 ->{
                                        System.out.println("Enter Internship Level to filter by (BASIC, INTERMEDIATE, ADVANCED):");
                                        String levelStr = sc.nextLine();
                                        prefs.setLevelFilter(InternshipLevel.valueOf(levelStr.toUpperCase()));
                                    }
                                    case 3 ->{
                                        System.out.println("Enter Status to filter by (OPEN, CLOSED):");
                                        String statusStr = sc.nextLine();
                                        prefs.setStatusFilter(Status.valueOf(statusStr.toUpperCase()));
                                    }
                                    case 4 ->{
                                        System.out.println("Enter Closing Date From (YYYY-MM-DD):");
                                        String dateFromStr = sc.nextLine();
                                        prefs.setClosingDateFrom(java.time.LocalDate.parse(dateFromStr));
                                    }
                                    case 5 ->{
                                        System.out.println("Enter Closing Date To (YYYY-MM-DD):");
                                        String dateToStr = sc.nextLine();
                                        prefs.setClosingDateTo(java.time.LocalDate.parse(dateToStr));
                                    }
                                    case 6 ->{
                                        System.out.println("Enter Company Name to filter by:");
                                        String companyNameFilter = sc.nextLine();
                                        prefs.setCompanyNameFilter(companyNameFilter);
                                    }
                                    case 7 -> System.out.println("Returning to previous menu...");
                                    default -> System.out.println("Invalid choice.");
                                }
                            }while (setFilterChoice !=7);
                        }
                        case 3->{
                            int setSortby;
                            do{
                                System.out.println("Set Sorting:");
                                System.out.println("1. Title");
                                System.out.println("2. Level");
                                System.out.println("3. Company Name");
                                System.out.println("4. Closing Date");
                                System.out.println("5. Opening Date");
                                System.out.println("6. Back");
                                setSortby = getValidatedChoice(sc, 1, 6);
                                if (setSortby == -1){
                                    break;
                                }
                                switch (setSortby){
                                    case 1->{
                                        prefs.setSortBy(SortBy.TITLE);
                                        System.out.println("Sort by Title set.");
                                    }
                                    case 2->{
                                        prefs.setSortBy(SortBy.LEVEL);
                                        System.out.println("Sort by Level set.");
                                    }
                                    case 3 ->{
                                        prefs.setSortBy(SortBy.COMPANYNAME);
                                        System.out.println("Sort by Company Name set.");
                                    }
                                    case 4->{
                                        prefs.setSortBy(SortBy.CLOSINGDATE);
                                        System.out.println("Sort by Closing Date set.");
                                    }
                                    case 5->{
                                        prefs.setSortBy(SortBy.OPENINGDATE);
                                        System.out.println("Sort by Opening Date set.");
                                    }
                                    case 6 -> System.out.println("Returning to previous menu...");
                                    default-> System.out.println("Invalid choice.");
                                }
                            }while (setSortby !=6);
                        }
                        case 4->{
                            prefs.setDefault();
                            prefs.setMajorFilter(student.getMajor());
                            if (student.getYearOfStudy() <=2){
                                prefs.setLevelFilter(InternshipLevel.BASIC);
                            }
                            System.out.println("Filters cleared.");
                        }
                        case 5->{
                            ArrayList<Internship> filteredInternships = student.viewInternships(repo, prefs);
                            System.out.println("Enter the internship number to apply for:");
                            int index  = getValidatedChoice(sc, 1, filteredInternships.size());
                            if (index == -1){
                                break;
                            }
                            index -= 1;
                            String result = student.applyForInternship(filteredInternships.get(index));
                            System.out.println(result);
                        }
                        case 6 -> System.out.println("Returning to Main Menu...");
                        default -> System.out.println("Invalid choice. Try again.");
                    }
            }while (filterChoice != 6);
            }
            case 2 ->{
                if (!haveApplied)  break;
                System.out.println("Enter the internship number to accept:");
                int internNum = getValidatedChoice(sc, 1, student.getApplications().size()+1);
                if (internNum == -1){
                    break;
                }
                internNum -= 1;
                InternshipApplication appToAccept = student.getApplications().get(internNum);
                boolean result = student.acceptInternship(appToAccept.getInternship());
                if (result){        
                System.out.println("Internship accepted successfully.");
                }   
                else {
                    System.out.println("Failed to accept internship.");
                }
                System.out.println("Returning to Main Menu.");
            }
            case 3 -> System.out.println("Logging out...");
            default -> System.out.println("Invalid choice. Please try again.");
        }}while (choice != 3);
    }
}
