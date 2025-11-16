package models2;

public class CCStaff extends User implements ISaveable {
    private final String staffDepartment;

    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
    }

    public String getStaffDepartment() { return staffDepartment; }

    public String toCsvString() {
        return String.join(",", 
            this.UserID, 
            this.Name, 
            "password",
            this.staffDepartment
        );
    }
}