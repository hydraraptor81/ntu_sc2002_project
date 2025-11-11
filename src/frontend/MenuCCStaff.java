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
	        System.out.println("2. Approve Internship Opportunity");
	        System.out.println("3. Reject Internship Opportunity");
	        System.out.println("4. Approve Withdrawal Request");
	        System.out.println("5. Reject Withdrawal Request");
	        System.out.println("6. Generate Report");
	        System.out.println("7. Logout");
	        choice = getValidatedChoice(sc, 1, 7);
	        switch (choice){
	            case 1:
	                staff.viewPendingCompanyReps(repo);
	                System.out.println("Pls enter representative number to approve:");
	                int repIndex = sc.nextInt() - 1;
	                CR repToApprove = repo.getPendingCompanyReps().get(repIndex);
	                staff.approveCompanyRep(repToApprove);
	                repo.getCompanyReps().add(repToApprove);
	                repo.getPendingCompanyReps().remove(repToApprove);
	                break;
	                // Approve Company Representative
	            case 2:
	                staff.viewPendingInternships(repo);
	                System.out.println("Pls enter internship number to approve:");
	                int internIndex = sc.nextInt() - 1;
	                Internship internToApprove = repo.getPendingInternships().get(internIndex);
	                staff.approveInternshipOpportunity(internToApprove);
	                repo.getInternships().add(internToApprove);
	                repo.getPendingInternships().remove(internToApprove);
	                break;
	                // Approve Internship Opportunity
	            case 3:
	                staff.viewPendingInternships(repo);
	                System.out.println("Pls enter internship number to reject:");
	                int internRejectIndex = sc.nextInt() - 1;
	                Internship internToReject = repo.getPendingInternships().get(internRejectIndex);
	                staff.rejectInternshipOpportunity(internToReject);
	                repo.getPendingInternships().remove(internToReject);
	                break;
	                // Reject Internship Opportunity
	            case 4:
	                staff.viewPendingWithdrawals(repo);
	                System.out.println("Pls enter withdrawal request number to approve:");
	                int withdrawIndex = sc.nextInt() - 1;
	                InternshipApplication appToApprove = repo.getWithdrawals().get(withdrawIndex);
	                staff.approveWithdrawal(appToApprove);
	                repo.getWithdrawals().remove(appToApprove);
	                break;
	                // Approve Withdrawal Request
	            case 5:
	                staff.viewPendingWithdrawals(repo);
	                System.out.println("Pls enter withdrawal request number to reject:");
	                int withdrawRejectIndex = sc.nextInt() - 1;
	                InternshipApplication appToReject = repo.getWithdrawals().get(withdrawRejectIndex);
	                staff.rejectWithdrawal(appToReject);
	                repo.getWithdrawals().remove(appToReject);
	                break;
	                // Reject Withdrawal Request
	            case 6:
                // View Available Internships
                    int filterChoice;
                    do{
                        System.out.println("1. View All Internships");
                        System.out.println("2. Set Filters");
                        System.out.println("3. Set Sorting");
                        System.out.println("4. Clear Filters and Sorting");
                        System.out.println("5. Back to Main Menu");
                        filterChoice = getValidatedChoice(sc, 1, 5);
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
                            default:
                                System.out.println("Invalid choice.");
                    }}while (filterChoice != 5);
                    break;
	                // Generate Report
	            case 7:
	                System.out.println("Logging out...");
	                break;
	                // Logout
	            }
	    } while (choice != 7);
   }
}
