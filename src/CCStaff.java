package src;

import java.util.ArrayList;
import java.util.Scanner;
import static src.InputUtil.getValidatedChoice;

public class CCStaff extends User {
    private final String staffDepartment;

    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
    }
    public String getStaffDepartment() {
        return staffDepartment;
    }

    public void menuCCStaff(repository repo, Scanner sc){
        int choice;
	    do {
	        System.out.println("Welcome, " + this.getName() + " (Department: " + this.getStaffDepartment() + ")");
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
	                viewPendingCompanyReps(repo);
	                System.out.println("Pls enter representative number to approve:");
	                int repIndex = sc.nextInt() - 1;
	                CR repToApprove = repo.getPendingCompanyReps().get(repIndex);
	                approveCompanyRep(repToApprove);
	                repo.getCompanyReps().add(repToApprove);
	                repo.getPendingCompanyReps().remove(repToApprove);
	                break;
	                // Approve Company Representative
	            case 2:
	                viewPendingInternships(repo);
	                System.out.println("Pls enter internship number to approve:");
	                int internIndex = sc.nextInt() - 1;
	                Internship internToApprove = repo.getPendingInternships().get(internIndex);
	                approveInternshipOpportunity(internToApprove);
	                repo.getInternships().add(internToApprove);
	                repo.getPendingInternships().remove(internToApprove);
	                break;
	                // Approve Internship Opportunity
	            case 3:
	                viewPendingInternships(repo);
	                System.out.println("Pls enter internship number to reject:");
	                int internRejectIndex = sc.nextInt() - 1;
	                Internship internToReject = repo.getPendingInternships().get(internRejectIndex);
	                rejectInternshipOpportunity(internToReject);
	                repo.getPendingInternships().remove(internToReject);
	                break;
	                // Reject Internship Opportunity
	            case 4:
	                viewPendingWithdrawals(repo);
	                System.out.println("Pls enter withdrawal request number to approve:");
	                int withdrawIndex = sc.nextInt() - 1;
	                InternshipApplication appToApprove = repo.getWithdrawals().get(withdrawIndex);
	                approveWithdrawal(appToApprove);
	                repo.getWithdrawals().remove(appToApprove);
	                break;
	                // Approve Withdrawal Request
	            case 5:
	                viewPendingWithdrawals(repo);
	                System.out.println("Pls enter withdrawal request number to reject:");
	                int withdrawRejectIndex = sc.nextInt() - 1;
	                InternshipApplication appToReject = repo.getWithdrawals().get(withdrawRejectIndex);
	                rejectWithdrawal(appToReject);
	                repo.getWithdrawals().remove(appToReject);
	                break;
	                // Reject Withdrawal Request
	            case 6:
	                String report = generateReport(repo.getInternships());
	                System.out.println(report);
	                break;
	                // Generate Report
	            case 7:
	                System.out.println("Logging out...");
	                break;
	                // Logout
	            }
	    } while (choice != 7);
   }
    public void viewPendingCompanyReps(repository repo){
        ArrayList<CR> pendingReps = repo.getPendingCompanyReps();
        if (pendingReps.isEmpty()){
            System.out.println("No pending company representatives for approval.");
            return;
        }
        System.out.println("Pending Company Representatives:");
        for (int i = 0; i < pendingReps.size(); i++){
            CR rep = pendingReps.get(i);
            System.out.println((i+1) + ". " + rep.getName() + " (Company: " + rep.getCompanyName() + ")");
        }
    }
    public void viewPendingInternships(repository repo){
        ArrayList<Internship> pendingInternships = repo.getPendingInternships();
        if (pendingInternships.isEmpty()){
            System.out.println("No pending internships for approval.");
            return;
        }
        System.out.println("Pending Internships:");
        for (int i = 0; i < pendingInternships.size(); i++){
            Internship internship = pendingInternships.get(i);
            System.out.println((i+1) + ". " + internship.getTitle() + " (Company: " + internship.getCompanyName() + ")");
        }
    }
    public void viewPendingWithdrawals(repository repo){
        ArrayList<InternshipApplication> withdrawals = repo.getWithdrawals();
        if (withdrawals.isEmpty()){
            System.out.println("No pending withdrawal requests.");
            return;
        }
        System.out.println("Pending Withdrawal Requests:");
        for (int i = 0; i < withdrawals.size(); i++){
            InternshipApplication application = withdrawals.get(i);
            System.out.println((i+1) + ". " + application.getStudent().getName() + " (Internship: " + application.getInternship().getTitle() + ")");
        }
    }
    public void approveCompanyRep(CR rep) {
        if (rep == null) {
            System.out.println("Invalid company representative");
            return;
        }

        if (!rep.isApproved()) {
            rep.setApproved(true);
            System.out.println("Company representative approved successfully");
            return;
        }
        System.out.println("Company representative was already approved");
        return;
    }

    public void approveInternshipOpportunity(Internship internship) {
        if (internship == null) {
            System.out.println("invalid internship opportunity");
            return;
        }

        if (internship.getStatus() == Status.APPROVED) {
            System.out.println("Internship opportunity was already approved");
            return;
        }

        internship.setStatus(Status.APPROVED);
        internship.setVisible(true);
        System.out.println("Internship opportunity approved successfully");
        return;
    }

    public void rejectInternshipOpportunity(Internship internship) {
        if (internship == null) {
            System.out.println("Invalid internship opportunity");
            return;
        }

        internship.setStatus(Status.REJECTED);
        internship.setVisible(false);
        System.out.println("Internship opportunity rejected");
        return;
    }

    public void approveWithdrawal(InternshipApplication application) {
        if (application == null) {
            System.out.println("Invalid application");
            return;
        }

        if (!application.getWithdrawalRequested()) {
            System.out.println("No withdrawal request found for this application.");
            return;
        }

        if (!application.isWithdrawalApproved()) {
            application.approveWithdrawal();
            System.out.println("Withdrawal approved");
            return;
        }

    System.out.println("Withdrawal was already approved");
}


    public void rejectWithdrawal(InternshipApplication application) {
        if (application == null) {
            System.out.println("Invalid application");
            return;
        }
        application.rejectWithdrawal();
        System.out.println("Withdrawal request rejected");
        return;
    }

    public String generateReport(ArrayList<Internship> internships) {
        if (internships == null || internships.isEmpty()) {
            return "No internships to report.";
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Internship Report:\n");
        for (Internship i : internships) {
            sb.append(i.toString()).append(System.lineSeparator());
        }

        return sb.toString();
    }
}
