package models;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

import models2.Status;

import java.util.Comparator;
import static utils.InputUtil.getValidatedChoice;
import repo.*;

public class CCStaff extends User {
    private final String staffDepartment;
    private UserPreferences prefs = new UserPreferences();

    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
        this.prefs.setDefault();
    }
    public String getStaffDepartment() {return staffDepartment;}
    public UserPreferences getPrefs() {return prefs;}

    public boolean dashboard(Repository repo){
        System.out.println("=== CC Staff Dashboard ===");
        System.out.println("UserID: " + this.getUserID() + " Department: " +
        this.getStaffDepartment());
        if (!repo.getPendingCompanyReps().isEmpty()){
            System.out.println("Company Representatives pending approval: " +
            repo.getPendingCompanyReps().size());
        }else{System.out.println("No Company Representatives pending approval");}
        if (!repo.getPendingInternships().isEmpty()){
            System.out.println("Internship Opportunities pending approval: " +
            repo.getPendingInternships().size());
        }else{System.out.println("No Internship Opportunities pending approval");}
        if (!repo.getWithdrawals().isEmpty()){
            System.out.println("Internship Applications pending withdrawal " +
            "approval: " + repo.getWithdrawals().size());
        }else{System.out.println("No Application withdrawals pending approval");}
        System.out.println();
        return true;
    }
    public void viewPendingCompanyReps(Repository repo){
        ArrayList<CR> pendingReps = repo.getPendingCompanyReps();
        if (pendingReps.isEmpty()){
            System.out.println("No pending company representatives " +
            "for approval.");
            return;
        }
        System.out.println("Pending Company Representatives:");
        for (int i = 0; i < pendingReps.size(); i++){
            CR rep = pendingReps.get(i);
            System.out.println((i+1) + ". " + rep.getName() +
            " (Company: " + rep.getCompanyName() + ")");
        }
    }
    public void viewPendingInternships(Repository repo){
        ArrayList<Internship> pendingInternships = repo.getPendingInternships();
        if (pendingInternships.isEmpty()){
            System.out.println("No pending internships for approval.");
            return;
        }
        System.out.println("Pending Internships:");
        for (int i = 0; i < pendingInternships.size(); i++){
            Internship internship = pendingInternships.get(i);
            System.out.println((i+1) + ". " + internship.getTitle() +
            " (Company: " + internship.getCompanyName() + ")");
        }
    }
    public void viewPendingWithdrawals(Repository repo){
        ArrayList<InternshipApplication> withdrawals = repo.getWithdrawals();
        if (withdrawals.isEmpty()){
            System.out.println("No pending withdrawal requests.");
            return;
        }
        System.out.println("Pending Withdrawal Requests:");
        for (int i = 0; i < withdrawals.size(); i++){
            InternshipApplication application = withdrawals.get(i);
            System.out.println((i+1) + ". " +
            application.getStudent().getName() +
            " (Internship: " + application.getInternship().getTitle() + ")");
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
        //internship.getRepresentative().getCreatedInternships().remove(internship);
        System.out.println("Internship opportunity rejected");
        return;
    }

    public void approveWithdrawal(InternshipApplication application) {
        if (application == null) {
            System.out.println("Invalid application");
            return;
        }

        if (!application.getWithdrawalRequested()) {
            System.out.println("No withdrawal request found " +
            "for this application.");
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
    public ArrayList<Internship> viewInternships(Repository repo,
    UserPreferences prefs){
        ArrayList<Internship> filteredInternships = new ArrayList<>();
        ArrayList<Internship> allInternships = new ArrayList<>();
        allInternships.addAll(repo.getInternships());         // Add approved
        allInternships.addAll(repo.getPendingInternships());  // Add pending

        for (Internship internship : allInternships){
            if (prefs.passesFilters(internship)){
                filteredInternships.add(internship);
            }
        }
        Comparator<Internship> SortBy = prefs.getComparator();
        filteredInternships = (ArrayList<Internship>) filteredInternships.stream()
                .sorted(prefs.isAscending() ? SortBy : SortBy.reversed())
                .collect(Collectors.toCollection(ArrayList::new));
        if (filteredInternships.isEmpty()){
            System.out.println("No internships found with the current filters.");
            return filteredInternships;
        }
        for (int i = 0; i < filteredInternships.size(); i++){
            Internship internship = filteredInternships.get(i);
            System.out.println(internship.toString());
        }
        String report = generateReport(filteredInternships);
        return filteredInternships;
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
