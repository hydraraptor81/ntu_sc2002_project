package models2;

import java.util.ArrayList;

import views.handler.MenuHandler;


public class CR extends User implements ISaveable {
    private String companyName;
    private String department;
    private String position;
    private boolean approved = false;
    private ArrayList<Internship> createdInternships = new ArrayList<>();
    private static MenuHandler HANDLER = null;

    public CR(String userID, String name, String password, String companyName,
              String department, String position) {
        super(userID, name, password);
        this.companyName = companyName;
        this.department = department;
        this.position = position;
    }

    public String getCompanyName() { return companyName; }
    public String getDepartment() { return department; }
    public String getPosition() { return position; }
    public boolean isApproved() { return approved; }
    public ArrayList<Internship> getCreatedInternships() {
        return createdInternships;
    }
    public void setApproved(boolean approved) { this.approved = approved; }

    public void displayDashboard() {
        System.out.println("=== Company Representative Dashboard ===");
        System.out.println("UserID: " + this.getUserID() + " Company: " +
                this.getCompanyName() + " Department: " + this.getDepartment() +
                " Position: " + this.getPosition());
        displayCreatedInternships();
        System.out.println();
    }

    public static void initHandler(MenuHandler handler){
        HANDLER = handler;
    }
    public MenuHandler getMenuHandler(){
        return HANDLER;
    }

    public void displayCreatedInternships() {
        if (this.getCreatedInternships().isEmpty()) {
            System.out.println("No internships created yet.");
            return;
        }
        for (int i = 0; i < this.getCreatedInternships().size(); i++) {
            Internship internship = this.getCreatedInternships().get(i);
            System.out.println((i + 1) + ". " +
                    internship.getTitle() + " (Status: " +
                    internship.getStatus() + " Visible: " +
                    internship.isVisible() + " Slots: " +
                    internship.getSlots() + " Number of applicants: " +
                    internship.getApplications().size() + ")");
        }
        System.out.println();
    }

    public String toCsvString() {
        return String.join(",", 
            this.UserID,
            this.Name,
            this.Password,
            this.companyName,
            this.department,
            this.position
        );
    }
}