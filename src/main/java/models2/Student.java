package models2;

import java.util.ArrayList;

import views.handler.MenuHandler;

public class Student extends User implements ISaveable {
    private int yearOfStudy;
    private String major;
    private ArrayList<InternshipApplication> applications;
    private Internship acceptedInternship;
    private static MenuHandler HANDLER = null;

    public Student(String UserID, String Name, String Password,
                   int yearOfStudy, String major) {
        super(UserID, Name, Password);
        if (!isValidStudentID(UserID)) {
            throw new IllegalArgumentException("Invalid Student ID. " +
                    "ID must start with 'U', 7 digits and end with a letter");
        }
        this.yearOfStudy = yearOfStudy;
        this.major = major;
        this.applications = new ArrayList<>();
        this.acceptedInternship = null;
        this.prefs.setMajorFilter(major);
        if (this.yearOfStudy <= 2) {
            this.prefs.setLevelFilter(InternshipLevel.BASIC);
        }
    }

    public int getYearOfStudy() { return yearOfStudy; }
    public String getMajor() { return major; }
    public ArrayList<InternshipApplication> getApplications() { return applications; }
    public Internship getAcceptedInternship() { return acceptedInternship; }
    public void setAcceptedInternship(Internship internship) { acceptedInternship = internship; }
    public UserPreferences getPrefs() { return prefs; }

    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
    }

    public void displayDashboard(){
        System.out.println("=== Student Dashboard ===");
        System.out.println("UserID: " + this.getUserID() + " Major: " +
                this.getMajor() + " Year of Study: " +
                this.getYearOfStudy());

        if (this.getAcceptedInternship() != null) {
            System.out.println("Accepted Internship: " +
                    this.getAcceptedInternship().getTitle() + " at " +
                    this.getAcceptedInternship().getCompanyName());
        } else {
            displayMyApplications();
        }
        System.out.println();
    }

    public static void initHandler(MenuHandler handler){
        HANDLER = handler;
    }
    public MenuHandler getMenuHandler(){
        return HANDLER;
    }

    public void displayMyApplications() {
        if (this.getApplications().isEmpty()) {
            System.out.println("No applications found.");
            return;
        }
        for (int i = 0; i < this.getApplications().size(); i++) {
            InternshipApplication application = this.getApplications().get(i);
            System.out.println((i + 1) + ". " + application.toString());
        }
        System.out.println();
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
                    if (application.getApplicationStatus() == ApplicationStatus.SUCCESSFUL){
                        application.getInternship().rejectPending(application.getStudent().getUserID());
                    }
                    else{
                        application.getInternship().reject(application.getStudent().getUserID());
                    }
                    application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                } else {
                    application.setApplicationStatus(ApplicationStatus.ACCEPTED);
                    application.getInternship().accept(this.UserID);
                    acceptedInternship = application.getInternship();
                }
            }
            return true;
        }
        return false;
    }

    public String toCsvString() {
        return String.join(",", 
            this.UserID, 
            this.Name, 
            this.major, 
            String.valueOf(this.yearOfStudy)
        );
    }
}