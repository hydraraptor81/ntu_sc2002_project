package frontend;

import static utils.InputUtil.getValidatedChoice;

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
    public static void menuCCStaff(repository repo, Scanner sc, CCStaff staff){
        int choice;
        UserPreferences prefs = staff.getPrefs();
        System.out.println("Welcome, " + staff.getName() + " (Department: " + staff.getStaffDepartment() + ")");

	    do {
            staff.dashboard(repo);
	        System.out.println("1. Approve Company Representative");
	        System.out.println("2. Approve/Reject Internship Opportunity");
	        System.out.println("3. Reject Internship Opportunity");
	        System.out.println("4. Approve Withdrawal Request");
	        System.out.println("5. Reject Withdrawal Request");
	        System.out.println("6. Generate Report");
	        System.out.println("7. Logout");
	        choice = getValidatedChoice(sc, 1, 7);
            if (choice == -1){
                return;
            }
	        switch (choice){
	            case 1:
	                staff.viewPendingCompanyReps(repo);
	                System.out.println("Pls enter representative number to approve:");
	                int repIndex = getValidatedChoice(sc, 1, repo.getPendingCompanyReps().size()) -1;
                    if (repIndex == -1){
                        break;
                    }
	                CR repToApprove = repo.getPendingCompanyReps().get(repIndex);
	                staff.approveCompanyRep(repToApprove);
	                repo.getCompanyReps().add(repToApprove);
	                repo.getPendingCompanyReps().remove(repToApprove);
	                break;
	                // Approve Company Representative
	            case 2:
	                staff.viewPendingInternships(repo);
                    System.out.println("Pls enter internship number to approve/reject:");
	                int internIndex = getValidatedChoice(sc, 1, repo.getPendingInternships().size())-1;
                    if (internIndex == -1){
                        break;
                    }
                    Internship intern = repo.getPendingInternships().get(internIndex);

	                System.out.println("1. Approve Internship Opportunity");
                    System.out.println("2. Reject Internship Opportunity");
	                System.out.println("3. Return to menu");
                    int selInternIndex = getValidatedChoice(sc, 1, 3);
                    if (selInternIndex == -1){
                        break;
                    }
                    switch (selInternIndex) {
                        case 1:// Approve Internship Opportunity
                            staff.approveInternshipOpportunity(intern);
                            repo.getInternships().add(intern);
                            repo.getPendingInternships().remove(intern);
                            break;
                        case 2://reject internship opportunity
                            staff.rejectInternshipOpportunity(intern);
                            repo.getPendingInternships().remove(intern);
                            break;
                        case 3:
                            break;
                    }
                    break;
	            case 3:
	                staff.viewPendingWithdrawals(repo);
	                System.out.println("Pls enter withdrawal request number to approve:");
	                int withdrawIndex = getValidatedChoice(sc, 1, repo.getWithdrawals().size());
	                if (withdrawIndex == -1){
                        break;
                    }
                    InternshipApplication app = repo.getWithdrawals().get(withdrawIndex);
	                
                    System.out.println("1. Approve Withdrawal");
                    System.out.println("2. Reject Withdrawal");
	                System.out.println("3. Return to menu");
                    int selWithdrawIndex = getValidatedChoice(sc, 1, 3);
                    if (selWithdrawIndex == -1){
                        break;
                    }
                    switch (selWithdrawIndex) {
                        case 1:// Approve Internship Opportunity
                            staff.approveWithdrawal(app);
	                        repo.getWithdrawals().remove(app);
                            break;
                        case 2://reject internship opportunity
                            staff.rejectWithdrawal(app);
	                        repo.getWithdrawals().remove(app);
                            break;
                        case 3:
                            break;
                    }
                    break;
	                
	            case 4:
                // View Available Internships
                    int filterChoice;
                    do{
                        System.out.println("1. View All Internships");
                        System.out.println("2. Set Filters");
                        System.out.println("3. Set Sorting");
                        System.out.println("4. Clear Filters and Sorting");
                        System.out.println("5. Back to Main Menu");
                        filterChoice = getValidatedChoice(sc, 1, 5);
                        if (filterChoice == -1){
                            break;
                        }
                        switch (filterChoice){
                            case 1:
                                staff.viewInternships(repo, prefs);
                                break;
                            case 2:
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
                                        case 1:
                                            System.out.println("Enter Major to filter by:");
                                            String majorFilter = sc.nextLine();
                                            prefs.setMajorFilter(majorFilter);
                                            break;
                                        case 2:
                                            System.out.println("Enter Internship Level to filter by (BASIC, INTERMEDIATE, ADVANCED):");
                                            String levelStr = sc.nextLine();
                                            prefs.setLevelFilter(InternshipLevel.valueOf(levelStr.toUpperCase()));
                                            break;
                                        case 3:
                                            System.out.println("Enter Status to filter by (OPEN, CLOSED):");
                                            String statusStr = sc.nextLine();
                                            prefs.setStatusFilter(Status.valueOf(statusStr.toUpperCase()));
                                            break;
                                        case 4:
                                            System.out.println("Enter Closing Date From (YYYY-MM-DD):");
                                            String dateFromStr = sc.nextLine();
                                            prefs.setClosingDateFrom(java.time.LocalDate.parse(dateFromStr));
                                            break;
                                        case 5:
                                            System.out.println("Enter Closing Date To (YYYY-MM-DD):");
                                            String dateToStr = sc.nextLine();
                                            prefs.setClosingDateTo(java.time.LocalDate.parse(dateToStr));
                                            break;
                                        case 6:
                                            System.out.println("Enter Company Name to filter by:");
                                            String companyNameFilter = sc.nextLine();
                                            prefs.setCompanyNameFilter(companyNameFilter);
                                            break;
                                        case 7:
                                            break;
                                        default:
                                            System.out.println("Invalid choice.");
                                    }
                                }while (setFilterChoice !=7);
                                break;
                            case 3:
                                int setSortby;
                                do{
                                    System.out.println("Set Sorting:");
                                    System.out.println("1. Title");
                                    System.out.println("2. Level");
                                    System.out.println("3. Company Name");
                                    System.out.println("4. Closing Date");
                                    System.out.println("5. Closing Date");
                                    System.out.println("6. Back");
                                    setSortby = getValidatedChoice(sc, 1, 6);
                                    if (setSortby == -1){
                                        break;
                                    }
                                    switch (setSortby){
                                        case 1:
                                            prefs.setSortBy(SortBy.TITLE);
                                            System.out.println("Sort by Title set.");
                                            break;
                                        case 2:
                                            prefs.setSortBy(SortBy.LEVEL);
                                            System.out.println("Sort by Level set.");
                                            break;
                                        case 3:
                                            prefs.setSortBy(SortBy.COMPANYNAME);
                                            System.out.println("Sort by Company Name set.");
                                            break;
                                        case 4:
                                            prefs.setSortBy(SortBy.CLOSINGDATE);
                                            System.out.println("Sort by Closing Date set.");
                                            break;
                                        case 5:
                                            prefs.setSortBy(SortBy.OPENINGDATE);
                                            System.out.println("Sort by Opening Date set.");
                                            break;
                                        default:
                                            System.out.println("Invalid choice.");
                                    }
                                }while (setSortby !=6);
                                break;
                            case 4:
                                prefs.setDefault();
                                System.out.println("Filters cleared.");
                                break;
                            case 5:
                                break;
                    }}while (filterChoice != 5);
                    break;
	                // Generate Report
	            case 5:
	                System.out.println("Logging out...");
	                break;
	                // Logout
	            }
	    } while (choice != 5);
   }
}
