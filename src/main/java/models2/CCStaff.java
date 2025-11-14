package models2;

public class CCStaff extends User {
    private final String staffDepartment;
    private UserPreferences prefs = new UserPreferences();

    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
        this.prefs.setDefault();
    }

    public String getStaffDepartment() { return staffDepartment; }
    public UserPreferences getPrefs() { return prefs; }
}