package models2;

import repo.Repository;

public class CCStaff extends User implements ISaveable {
    private final String staffDepartment;

    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
    }

    public String getStaffDepartment() { return staffDepartment; }


    
    public void displayDashboard(Repository repository) {
        int pendingReps = repository.getPendingCompanyReps().size();
        int pendingInternships = repository.getPendingInternships().size();
        int pendingWithdrawals = repository.getWithdrawals().size();

        System.out.println("=== CC Staff Dashboard ===");
        System.out.println("UserID: " + this.getUserID() + " Department: " +
                this.getStaffDepartment());
        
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

    public String toCsvString() {
        return String.join(",", 
            this.UserID, 
            this.Name, 
            this.Password,
            this.staffDepartment
        );
    }
}