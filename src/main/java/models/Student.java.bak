
package models;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

import models2.ApplicationStatus;
import models2.InternshipLevel;

import java.util.ArrayList;
import java.util.Comparator;
import static utils.InputUtil.getValidatedChoice;
import repo.*;

public class Student extends User {
    private int yearOfStudy;
    private String major;
    private ArrayList<InternshipApplication> applications;
    private Internship acceptedInternship;
    private UserPreferences prefs = new UserPreferences();


    public Student(String UserID, String Name, String Password,
    int yearOfStudy, String major){
        super(UserID, Name, Password);
        if (!isValidStudentID(UserID)){
            throw new IllegalArgumentException("Invalid Student ID. " +
            "ID must start with 'U', 7 digits and end with a letter");
        }
        this.yearOfStudy = yearOfStudy;
        this.major = major;
        this.applications = new ArrayList<>();
        this.acceptedInternship = null;
        prefs.setDefault();
        prefs.setMajorFilter(major);
        if (this.yearOfStudy <=2){
            prefs.setLevelFilter(InternshipLevel.BASIC);
        }
    }
    public int getYearOfStudy() {return yearOfStudy;}
    public String getMajor() {return major;}
    public String getUserID() {return UserID;}
    public ArrayList<InternshipApplication> getApplications() {return applications;}
    public Internship getAcceptedInternship() {return acceptedInternship;}
    public void setAcceptedInternship(Internship internship) {acceptedInternship = internship;}
    public UserPreferences getPrefs() {return prefs;}

    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
    }

    public boolean dashboard(){
        System.out.println("=== Student Dashboard ===");
        System.out.println("UserID: " + this.getUserID() + " Major: " +
        this.getMajor() + " Year of Study: " + this.getYearOfStudy());
        boolean result = false;
        if (acceptedInternship != null){
            System.out.println("Accepted Internship: " +
            acceptedInternship.getTitle() + " at " +
            acceptedInternship.getCompanyName());
        } else {
            result = viewMyApplications();
        }
        System.out.println();
    return result;
    }

    public ArrayList<Internship> viewInternships(Repository repo,
    UserPreferences prefs){
        ArrayList<Internship> filteredInternships = new ArrayList<>();
        ArrayList<Internship> internships = repo.getInternships();
        for (int i = 0; i < internships.size(); i++){
            Internship internship = internships.get(i);
            // restricted to visible internships only
            if (prefs.passesFilters(internship) && internship.isVisible()){
                filteredInternships.add(internship);
            }
        }
        Comparator<Internship> SortBy = prefs.getComparator();
        filteredInternships = (ArrayList<Internship>) filteredInternships.stream()
                .sorted(prefs.isAscending() ? SortBy : SortBy.reversed())
                .collect(Collectors.toCollection(ArrayList::new));
        for (int i = 0; i < filteredInternships.size(); i++){
            Internship internship = filteredInternships.get(i);
            System.out.println(i+1 + ". Title: " + internship.getTitle() +
            " Company: "+internship.getCompanyName()+ " Level: "+
            internship.getLevel() + " Slots: "+internship.getSlots() +
            " Opening Date: "+ internship.getOpenDate() + " Closing Date: " +
            internship.getCloseDate());
        }
        System.out.println();
        return filteredInternships;
    }

    public String applyForInternship(Internship internship){
        if (applications.size() >= 3) {
            return "You have reached the cap of 3 internship applications. " +
            "You are not allowed to apply for more internships.";
        }
        if (yearOfStudy < 3 && internship.getLevel() != InternshipLevel.BASIC){
            return "You are not eligible to apply for this internship, only " +
            "basic internships are allowed for year 1 and 2s.";
        }

        if (internship.getPreferredMajor() != null &&
        !internship.getPreferredMajor().equalsIgnoreCase(this.major)) {
             return "You are not eligible for this internship; " +
             "not preferred major";
                 }
        if (acceptedInternship != null){
            return "You have already accepted an internship.";
        }
        for (InternshipApplication app : applications) {
            if (app.getInternship().equals(internship)) {
                return "You have already applied for this internship, " +
                "so unable to apply again.";
        }
        }
        if (internship.isOpenForApplications()){
        InternshipApplication application = new InternshipApplication(this,
        internship);
        applications.add(application);
        internship.addApplication(application);
        return "Application Submitted Successfully";
        }
        else{return "Application failed";}

    }

    public boolean viewMyApplications(){
        if (applications.isEmpty()){
            System.out.println("No applications found.");
            return false;
        }
        for (int i = 0; i < applications.size(); i++){
            InternshipApplication application = applications.get(i);
            System.out.println((i+1) + ". " + application.toString());
        }
        System.out.println();
        return true;
    }
    public boolean acceptInternship(Internship internship){
        if (acceptedInternship != null){
            System.out.println("You have already accepted an internship.");
            return false;
        }
        int index = -1;
        for (int i = 0; i < applications.size(); i++){
            InternshipApplication app = applications.get(i);
            if (app.getInternship().equals(internship)){
                index = i;
                if (app.getApplicationStatus() != ApplicationStatus.SUCCESSFUL){
                    System.out.println("You cannot accept an unsuccessful " +
                    "application.");
                    return false;
                }
                break;
            }
        }
        if (index != -1) {
            for (int j = 0; j < applications.size(); j++){
                InternshipApplication application = applications.get(j);
                if (j != index){
                    application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                    application.getInternship().reject(application.getStudent().getUserID());
                }
                else{
                    application.setApplicationStatus(ApplicationStatus.ACCEPTED);
                    application.getInternship().accept(this.UserID);
                    acceptedInternship = application.getInternship();
                }
            }return true;
        }return false;
    }

}
