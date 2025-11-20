package views;

import models2.*;
import repo.Repository;
import services.CCStaffService;
import utils.InputUtil;

import java.util.ArrayList;
import java.util.Scanner;

public class CCStaffView {

    /** 
     * @param staff
     * @param pendingReps
     * @param pendingInternships
     * @param pendingWithdrawals
     */
    public void displayDashboard(CCStaff staff, int pendingReps,
    int pendingInternships, int pendingWithdrawals) {
        System.out.println("=== CC Staff Dashboard ===");
        System.out.println("UserID: " + staff.getUserID() + " Department: " +
                staff.getStaffDepartment());

        if (pendingReps > 0) {
            System.out.println("Company Representatives pending approval: "
            + pendingReps);
        } else {
            System.out.println("No Company Representatives pending approval");
        }

        if (pendingInternships > 0) {
            System.out.println("Internship Opportunities pending approval: "
            + pendingInternships);
        } else {
            System.out.println("No Internship Opportunities pending approval");
        }

        if (pendingWithdrawals > 0) {
            System.out.println("Internship Applications pending " +
            "withdrawal approval: " + pendingWithdrawals);
        } else {
            System.out.println("No Application withdrawals pending approval");
        }
        System.out.println();
    }

    /** 
     * @param pendingReps
     */
    public void displayPendingCompanyReps(ArrayList<CR> pendingReps) {
        if (pendingReps.isEmpty()) {
            System.out.println("No pending company representatives " +
            "for approval.");
            return;
        }
        System.out.println("Pending Company Representatives:");
        for (int i = 0; i < pendingReps.size(); i++) {
            CR rep = pendingReps.get(i);
            System.out.println((i + 1) + ". " + rep.getName() +
                    " (Company: " + rep.getCompanyName() + ")");
        }
    }

    /** 
     * @param pendingInternships
     */
    public void displayPendingInternships(ArrayList<Internship> pendingInternships) {
        if (pendingInternships.isEmpty()) {
            System.out.println("No pending internships for approval.");
            return;
        }
        System.out.println("Pending Internships:");
        for (int i = 0; i < pendingInternships.size(); i++) {
            Internship internship = pendingInternships.get(i);
            System.out.println((i + 1) + ". " + internship.getTitle() +
                    " (Company: " + internship.getCompanyName() + ")");
        }
    }

    /** 
     * @param withdrawals
     */
    public void displayPendingWithdrawals(ArrayList<InternshipApplication> withdrawals) {
        if (withdrawals.isEmpty()) {
            System.out.println("No pending withdrawal requests.");
            return;
        }
        System.out.println("Pending Withdrawal Requests:");
        for (int i = 0; i < withdrawals.size(); i++) {
            InternshipApplication application = withdrawals.get(i);
            System.out.println((i + 1) + ". " +
                    application.getStudent().getName() + " (Internship: " +
                    application.getInternship().getTitle() + ")");
        }
    }

    /** 
     * @param message
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }

    /** 
     * @param sc
     * @param CCStaffServiceccStaffService
     * @param repo
     */
    public void displayApproveRepsForm(Scanner sc, CCStaffService
                                    ccStaffService, Repository repo) {
        System.out.println("--- Approve Company Representatives ---");
        ArrayList<CR> pendingReps = repo.getPendingCompanyReps();
        displayPendingCompanyReps(pendingReps);

        if (pendingReps.isEmpty()) {
            return;
        }

        System.out.println("Enter the number of the rep to approve:");
        int choice = InputUtil.getValidatedChoice(sc, 1, pendingReps.size());
        if (choice == -1) {
            System.out.println("Returning to menu.");
            return;
        }

        CR repToApprove = pendingReps.get(choice - 1);
        String result = ccStaffService.approveCompanyRep(repToApprove, repo);
        System.out.println(result);
    }

    /** 
     * @param sc
     * @param CCStaffServiceccStaffService
     * @param repo
     */
    public void displayApproveInternshipsForm(Scanner sc, CCStaffService
                                            ccStaffService, Repository repo) {
        System.out.println("--- Approve/Reject Internships ---");
        ArrayList<Internship> pendingInternships = repo.getPendingInternships();
        displayPendingInternships(pendingInternships);

        if (pendingInternships.isEmpty()) {
            return;
        }

        System.out.println("Enter the number of the internship to process:");
        int choice = InputUtil.getValidatedChoice(sc, 1,
                                                pendingInternships.size());
        if (choice == -1) {
            System.out.println("Returning to menu.");
            return;
        }

        Internship selectedInternship = pendingInternships.get(choice - 1);

        System.out.println("1. Approve");
        System.out.println("2. Reject");
        int actionChoice = InputUtil.getValidatedChoice(sc, 1, 2);
        if (actionChoice == -1) return;

        String result = "";
        if (actionChoice == 1) {
            result = ccStaffService
            .approveInternshipOpportunity(selectedInternship, repo);
        } else if (actionChoice == 2) {
            result = ccStaffService
            .rejectInternshipOpportunity(selectedInternship, repo);
        }
        System.out.println(result);
    }

    /** 
     * @param sc
     * @param CCStaffServiceccStaffService
     * @param repo
     */
    public void displayApproveWithdrawalsForm(Scanner sc, CCStaffService
                                        ccStaffService, Repository repo) {
        System.out.println("--- Approve/Reject Withdrawals ---");
        ArrayList<InternshipApplication> withdrawals = repo.getWithdrawals();
        displayPendingWithdrawals(withdrawals);

        if (withdrawals.isEmpty()) {
            return;
        }

        System.out.println("Enter the number of the withdrawal to process:");
        int choice = InputUtil.getValidatedChoice(sc, 1, withdrawals.size());
        if (choice == -1) {
            System.out.println("Returning to menu.");
            return;
        }

        InternshipApplication selectedApp = withdrawals.get(choice - 1);

        System.out.println("1. Approve Withdrawal");
        System.out.println("2. Reject Withdrawal");
        int actionChoice = InputUtil.getValidatedChoice(sc, 1, 2);
        if (actionChoice == -1) return;

        String result = "";
        if (actionChoice == 1) {
            result = ccStaffService.approveWithdrawal(selectedApp, repo);
        } else if (actionChoice == 2) {
            result = ccStaffService.rejectWithdrawal(selectedApp, repo);
        }
        System.out.println(result);
    }

    /** 
     * @param ccStaffService
     * @param repo
     * @param prefs
     */
    public void displayInternshipReportForm(CCStaffService ccStaffService,
                                    Repository repo, UserPreferences prefs) {
        System.out.println("--- Internship Report ---");
        ArrayList<Internship> internships = ccStaffService
        .getFilteredInternships(repo, prefs);
        String report = ccStaffService.generateReport(internships);
        System.out.println(report);
    }

    /** 
     * @param repo
     */
    public void displayStudentList(Repository repo) {
        System.out.println("--- All Students ---");
        ArrayList<Student> students = repo.getStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%d. %s (ID: %s, Major: %s)\n", (i + 1),
            s.getName(), s.getUserID(), s.getMajor());
        }
    }

    /** 
     * @param repo
     */
    public void displayCompanyRepList(Repository repo) {
        System.out.println("--- All Approved Company Reps ---");
        ArrayList<CR> reps = repo.getCompanyReps();
        if (reps.isEmpty()) {
            System.out.println("No company reps found.");
            return;
        }
        for (int i = 0; i < reps.size(); i++) {
            CR cr = reps.get(i);
            System.out.printf("%d. %s (ID: %s, Company: %s)\n", (i + 1),
            cr.getName(), cr.getUserID(), cr.getCompanyName());
        }
    }
}
