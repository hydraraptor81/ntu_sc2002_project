package views;

import models2.CR;
import models2.Internship;
import models2.InternshipApplication;
import models2.CCStaff;
import java.util.ArrayList;

public class CCStaffView{

    public void displayDashboard(CCStaff staff, int pendingReps, int pendingInternships, int pendingWithdrawals) {
        System.out.println("=== CC Staff Dashboard ===");
        System.out.println("UserID: " + staff.getUserID() + " Department: " +
                staff.getStaffDepartment());
        
        if (pendingReps > 0) {
            System.out.println("Company Representatives pending approval: " + pendingReps);
        } else {
            System.out.println("No Company Representatives pending approval");
        }
        
        if (pendingInternships > 0) {
            System.out.println("Internship Opportunities pending approval: " + pendingInternships);
        } else {
            System.out.println("No Internship Opportunities pending approval");
        }

        if (pendingWithdrawals > 0) {
            System.out.println("Internship Applications pending withdrawal approval: " + pendingWithdrawals);
        } else {
            System.out.println("No Application withdrawals pending approval");
        }
        System.out.println();
    }

    public void displayPendingCompanyReps(ArrayList<CR> pendingReps) {
        if (pendingReps.isEmpty()) {
            System.out.println("No pending company representatives for approval.");
            return;
        }
        System.out.println("Pending Company Representatives:");
        for (int i = 0; i < pendingReps.size(); i++) {
            CR rep = pendingReps.get(i);
            System.out.println((i + 1) + ". " + rep.getName() +
                    " (Company: " + rep.getCompanyName() + ")");
        }
    }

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

    public void displayPendingWithdrawals(ArrayList<InternshipApplication> withdrawals) {
        if (withdrawals.isEmpty()) {
            System.out.println("No pending withdrawal requests.");
            return;
        }
        System.out.println("Pending Withdrawal Requests:");
        for (int i = 0; i < withdrawals.size(); i++) {
            InternshipApplication application = withdrawals.get(i);
            System.out.println((i + 1) + ". " +
                    application.getStudent().getName() +
                    " (Internship: " + application.getInternship().getTitle() + ")");
        }
    }

    public void displayInternshipList(ArrayList<Internship> internships) {
        if (internships.isEmpty()) {
            System.out.println("No internships found with the current filters.");
            return;
        }
        for (Internship internship : internships) {
            System.out.println(internship.toString());
        }
    }

    public void displayReport(String report) {
        System.out.println(report);
    }
    
    public void displayMessage(String message) {
        System.out.println(message);
    }
}