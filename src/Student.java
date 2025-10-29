
package src;

import java.util.List;
import java.util.ArrayList;

public class Student extends User {
    private int yearOfStudy;
    private String major;
    private List<InternshipApplication> applications;
    private Internship acceptedInternship;


    public Student(String UserID, String Name, String Password, int yearOfStudy, String major){
        super(UserID, Name, Password);
        if (!isValidStudentID(UserID)){
            throw new IllegalArgumentException("Invalid Student ID. ID must start with 'U', 7 digits and end with a letter");
        }
        this.yearOfStudy = yearOfStudy;
        this.major = major;
        this.applications = new ArrayList<>();
        this.acceptedInternship = null;
    }
    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
    }
    public int getYearOfStudy() {return yearOfStudy;}
    public String getMajor() {return major;}
    public List<InternshipApplication> getApplications() {return applications;}
    public Internship getAcceptedInternship() {return acceptedInternship;}

    public String applyForInternship(Internship internship){
        InternshipApplication application = new InternshipApplication(this, internship);
        applications.add(application);
        internship.addApplication(application);
        return "Application Submitted Successfully";
    }


}
