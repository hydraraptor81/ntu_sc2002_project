package models2;

public class CCStaff extends User implements ISaveable {
    private final String staffDepartment;
    private UserPreferences prefs = new UserPreferences();

    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
        this.prefs.setDefault();
    }

    public String getStaffDepartment() { return staffDepartment; }
    public UserPreferences getPrefs() { return prefs; }

    public String toCsvString() {
        return String.join(",", 
            this.UserID, 
            this.Name, 
            "password",
            this.staffDepartment
        );
    }
}