package models2;

import java.util.ArrayList;

public class Student extends User implements ISaveable {
    private int yearOfStudy;
    private String major;
    private String email;
    private ArrayList<InternshipApplication> applications;
    private Internship acceptedInternship;

    public Student(String UserID, String Name,
                    String major, int yearOfStudy,
                    String email, String Password) {
        super(UserID, Name, Password);
        if (!isValidStudentID(UserID)) {
            throw new IllegalArgumentException("Invalid Student ID. " +
                    "ID must start with 'U', 7 digits and end with a letter");
        }
        this.yearOfStudy = yearOfStudy;
        this.major = major;
        this.email = email;
        this.applications = new ArrayList<>();
        this.acceptedInternship = null;

        this.prefs.setMajorFilter(major);
        if (this.yearOfStudy <= 2) {
            this.prefs.setLevelFilter(InternshipLevel.BASIC);
        }
    }

    public int getYearOfStudy() { return yearOfStudy; }
    public String getMajor() { return major; }
    public String getEmail(){ return email; }
    public ArrayList<InternshipApplication> getApplications() { return applications; }
    public Internship getAcceptedInternship() { return acceptedInternship; }
    public void setAcceptedInternship(Internship internship) { acceptedInternship = internship; }

    /** 
     * @param userID
     * @return boolean
     */
    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
    }

    /** 
     * @return String
     */
    public String toCsvString() {
        return String.join(",",
            this.userID,
            this.name,
            this.major,
            String.valueOf(this.yearOfStudy),
            this.email,
            this.password
        );
    }
}
