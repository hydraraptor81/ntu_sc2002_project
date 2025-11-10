
package src;

import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Student extends User {
    private int yearOfStudy;
    private String major;
    private List<InternshipApplication> applications;
    private Internship acceptedInternship;
    private static Scanner sc = new Scanner(System.in);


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
    public void menuStudent(repository repo){
        int choice;
        do{
        System.out.println("Welcome, " + this.getName() + " (Student)");
        System.out.println("1. View Available Internships");
        System.out.println("2. Apply for Internship");
        System.out.println("3. View My Applications");
        System.out.println("4. Logout");
        choice = sc.nextInt();
        switch (choice){
            case 1:
                // View Available Internships
                break;
            case 2:
                // Apply for Internship
                break;
            case 3:
                // View My Applications
          
   
                if (applications.isEmpty()) {
                    System.out.println("You have not applied for any internships yet.");
            } else {
        
                    for (int i = 0; i < applications.size(); i++) {
                        InternshipApplication app = applications.get(i);
                        System.out.println((i + 1) + ". " + app.getInternship().getTitle() + " & Status is: " + app.getApplicationStatus());
        }
    }
         

                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }}while (choice != 4);
    }
    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
    }
    public int getYearOfStudy() {return yearOfStudy;}
    public String getMajor() {return major;}
    public List<InternshipApplication> getApplications() {return applications;}
    public Internship getAcceptedInternship() {return acceptedInternship;}

    public String applyForInternship(Internship internship){ 
        if (applications.size() >= 3) { 
        return "You have reached the cap of 3 internship applications. You are not allowed to apply for more internships.";
    }
        if (yearOfStudy < 3 && internship.getLevel() != InternshipLevel.BASIC){
            return "You are not eligible to apply for this internship, only basic internships are allowed for year 1 and 2s.";
        }

        if (internship.getPreferredMajor() != null && !internship.getPreferredMajor().equalsIgnoreCase(this.major)) {
             return "You are not eligible for this internship; not preferred major"
                 }

        for (InternshipApplication app : applications) {
            if (app.getInternship().equals(internship)) {
                return "You have already applied for this internship, so unable to apply again.";
        }
    }
        InternshipApplication application = new InternshipApplication(this, internship);
        applications.add(application);
        internship.addApplication(application);
        return "Application Submitted Successfully";
    }


}
