package models2;

import java.util.ArrayList;

public class CR extends User implements ISaveable {
    private String companyName;
    private String department;
    private String position;
    private boolean approved = false;
    private ArrayList<Internship> createdInternships = new ArrayList<>();

    public CR(String userID, String name, String companyName,
              String department, String position,
              Boolean status, String Password) {
        super(userID, name, Password);
        this.companyName = companyName;
        this.department = department;
        this.position = position;
        this.approved = status;
    }

    public String getCompanyName() { return companyName; }
    public String getDepartment() { return department; }
    public String getPosition() { return position; }
    public boolean isApproved() { return approved; }
    /** 
     * @return ArrayList<Internship>
     */
    public ArrayList<Internship> getCreatedInternships() {
        return createdInternships;
    }
    public void setApproved(boolean approved) { this.approved = approved; }

    /** 
     * @return String
     */
    public String toCsvString() {
        return String.join(",",
            this.userID,
            this.name,
            this.companyName,
            this.department,
            this.position,
            this.userID,
            String.valueOf(this.approved),
            this.password
        );
    }
}
