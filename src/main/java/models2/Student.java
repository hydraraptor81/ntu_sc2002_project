package models2;

import java.util.ArrayList;

public class Student extends User implements ISaveable {
    private int yearOfStudy;
    private String major;
    private String email;
    private ArrayList<InternshipApplication> applications;
    private Internship acceptedInternship;

    public Student(String UserID, String Name,
                    String major, int yearOfStudy, String email, String Password) {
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

    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
    }

    public String applyForInternship(Internship internship) {
        if (applications.size() >= 3) {
            return "You have reached the cap of 3 internship applications. " +
                    "You are not allowed to apply for more internships.";
        }
        if (yearOfStudy < 3 && internship.getLevel() != InternshipLevel.BASIC) {
            return "You are not eligible for this internship, only " +
                    "basic internships are allowed for year 1 and 2s.";
        }
        if (internship.getPreferredMajor() != null &&
                !internship.getPreferredMajor().equalsIgnoreCase(this.major)) {
            return "You are not eligible for this internship; " +
                    "not preferred major";
        }
        if (acceptedInternship != null) {
            return "You have already accepted an internship.";
        }
        for (InternshipApplication app : applications) {
            if (app.getInternship().equals(internship)) {
                return "You have already applied for this internship, " +
                        "so unable to apply again.";
            }
        }
        if (internship.isOpenForApplications()) {
            InternshipApplication application = new InternshipApplication(this,
                    internship);
            applications.add(application);
            internship.addApplication(application);
            return "Application Submitted Successfully";
        } else {
            return "Application failed";
        }
    }

    public boolean acceptInternship(Internship internship) {
        if (acceptedInternship != null) {
            return false;
        }
        int index = -1;
        for (int i = 0; i < applications.size(); i++) {
            InternshipApplication app = applications.get(i);
            if (app.getInternship().equals(internship)) {
                index = i;
                if (app.getApplicationStatus() != ApplicationStatus.SUCCESSFUL) {
                    return false;
                }
                break;
            }
        }
        if (index != -1) {
            for (int j = 0; j < applications.size(); j++) {
                InternshipApplication application = applications.get(j);
                if (j != index) {
                    application.getInternship().reject(application.getStudent().getUserID());
                    if (application.getApplicationStatus() == ApplicationStatus.SUCCESSFUL){
                        application.getInternship().rejectPending(application.getStudent().getUserID());
                    }
                    else{
                        application.getInternship().reject(application.getStudent().getUserID());
                    }
                    application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                } else {
                    application.setApplicationStatus(ApplicationStatus.ACCEPTED);
                    application.getInternship().accept(this.userID);
                    acceptedInternship = application.getInternship();
                }
            }
            return true;
        }
        return false;
    }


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