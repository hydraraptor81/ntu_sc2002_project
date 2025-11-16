package models2;

import java.util.ArrayList;

public class CR extends User implements ISaveable {
    private String companyName;
    private String department;
    private String position;
    private boolean approved = false;
    private ArrayList<Internship> createdInternships = new ArrayList<>();
    private UserPreferences prefs = new UserPreferences();

    public CR(String userID, String name, String password, String companyName,
              String department, String position) {
        super(userID, name, password);
        this.companyName = companyName;
        this.department = department;
        this.position = position;
        this.prefs.setDefault();
    }

    public String getCompanyName() { return companyName; }
    public String getDepartment() { return department; }
    public String getPosition() { return position; }
    public boolean isApproved() { return approved; }
    public ArrayList<Internship> getCreatedInternships() {
        return createdInternships;
    }
    public UserPreferences getPrefs() { return prefs; }
    public void setApproved(boolean approved) { this.approved = approved; }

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