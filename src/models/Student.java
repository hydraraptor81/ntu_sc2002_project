
package models;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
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


    public Student(String UserID, String Name, String Password, int yearOfStudy, String major){
        super(UserID, Name, Password);
        if (!isValidStudentID(UserID)){
            throw new IllegalArgumentException("Invalid Student ID. ID must start with 'U', 7 digits and end with a letter");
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
    public ArrayList<InternshipApplication> getApplications() {return applications;}
    public Internship getAcceptedInternship() {return acceptedInternship;}
    public UserPreferences getPrefs() {return prefs;}
    
    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
    }

    public void menuStudent(repository repo, Scanner sc){
        int choice;
        do{
        System.out.println("Welcome, " + this.getName() + " (Student)");
        System.out.println("1. View Available Internships");
        System.out.println("2. View My Applications");
        System.out.println("3. Logout");
        choice = getValidatedChoice(sc, 1, 3);
        switch (choice){
            case 1:
                // View Available Internships
                int filterChoice;
                do{
                    System.out.println("1. View All Internships");
                    System.out.println("2. Set Filters");
                    System.out.println("3. Set Sorting");
                    System.out.println("4. Clear Filters and Sorting");
                    System.out.println("5. Apply for Internships");
                    System.out.println("6. Back to Main Menu");
                    filterChoice = getValidatedChoice(sc, 1, 6);
                    switch (filterChoice){
                        case 1:
                            viewInternships(repo, prefs);
                            break;
                        case 2:
                            int setFilterChoice;
                            do{
                                System.out.println("Set Filters:");
                                System.out.println("1. Major");
                                System.out.println("2. Internship Level");
                                System.out.println("3. Status");
                                System.out.println("4. Closing Date From");
                                System.out.println("5. Closing Date To");
                                System.out.println("6. Company Name");
                                System.out.println("7. Back");
                                setFilterChoice = getValidatedChoice(sc, 1, 7);
                                switch (setFilterChoice){
                                    case 1:
                                        System.out.println("Enter Major to filter by:");
                                        String majorFilter = sc.nextLine();
                                        prefs.setMajorFilter(majorFilter);
                                        break;
                                    case 2:
                                        System.out.println("Enter Internship Level to filter by (BASIC, INTERMEDIATE, ADVANCED):");
                                        String levelStr = sc.nextLine();
                                        prefs.setLevelFilter(InternshipLevel.valueOf(levelStr.toUpperCase()));
                                        break;
                                    case 3:
                                        System.out.println("Enter Status to filter by (OPEN, CLOSED):");
                                        String statusStr = sc.nextLine();
                                        prefs.setStatusFilter(Status.valueOf(statusStr.toUpperCase()));
                                        break;
                                    case 4:
                                        System.out.println("Enter Closing Date From (YYYY-MM-DD):");
                                        String dateFromStr = sc.nextLine();
                                        prefs.setClosingDateFrom(java.time.LocalDate.parse(dateFromStr));
                                        break;
                                    case 5:
                                        System.out.println("Enter Closing Date To (YYYY-MM-DD):");
                                        String dateToStr = sc.nextLine();
                                        prefs.setClosingDateTo(java.time.LocalDate.parse(dateToStr));
                                        break;
                                    case 6:
                                        System.out.println("Enter Company Name to filter by:");
                                        String companyNameFilter = sc.nextLine();
                                        prefs.setCompanyNameFilter(companyNameFilter);
                                        break;
                                    case 7:
                                        break;
                                    default:
                                        System.out.println("Invalid choice.");
                                }
                            }while (setFilterChoice !=7);
                            break;
                        case 3:
                            int setSortby;
                            do{
                                System.out.println("Set Sorting:");
                                System.out.println("1. Title");
                                System.out.println("2. Level");
                                System.out.println("3. Company Name");
                                System.out.println("4. Closing Date");
                                System.out.println("5. Closing Date");
                                System.out.println("6. Back");
                                setSortby = getValidatedChoice(sc, 1, 6);
                                switch (setSortby){
                                    case 1:
                                        prefs.setSortBy(SortBy.TITLE);
                                        System.out.println("Sort by Title set.");
                                        break;
                                    case 2:
                                        prefs.setSortBy(SortBy.LEVEL);
                                        System.out.println("Sort by Level set.");
                                        break;
                                    case 3:
                                        prefs.setSortBy(SortBy.COMPANYNAME);
                                        System.out.println("Sort by Company Name set.");
                                        break;
                                    case 4:
                                        prefs.setSortBy(SortBy.CLOSINGDATE);
                                        System.out.println("Sort by Closing Date set.");
                                        break;
                                    case 5:
                                        prefs.setSortBy(SortBy.OPENINGDATE);
                                        System.out.println("Sort by Opening Date set.");
                                        break;
                                    default:
                                        System.out.println("Invalid choice.");
                                }
                            }while (setSortby !=6);
                            break;
                        case 4:
                            prefs.setDefault();
                            prefs.setMajorFilter(major);
                            if (this.yearOfStudy <=2){
                                prefs.setLevelFilter(InternshipLevel.BASIC);
                            }
                            System.out.println("Filters cleared.");
                            break;
                        case 5:
                            ArrayList<Internship> filteredInternships = viewInternships(repo, prefs);
                            System.out.println("Enter the internship number to apply for:");
                            int index  = getValidatedChoice(sc, 1, filteredInternships.size()+1);
                            String result = applyForInternship(filteredInternships.get(index-1));
                            System.out.println(result);
                            break;
                        default:
                            System.out.println("Invalid choice.");
                }}while (filterChoice != 6);
                break;
            case 2:
                // View My Applications
                viewMyApplications();
                if (!viewMyApplications())  break;
                System.out.println("1. Accept an Internship (Only for Successful Applications)");
                System.out.println("2. Back to Main Menu");
                int appChoice = getValidatedChoice(sc, 1, 2);
                if (appChoice == 1){
                    System.out.println("Enter the internship number to accept:");
                    int internNum = getValidatedChoice(sc, 1, applications.size()+1) - 1;
                    InternshipApplication appToAccept = applications.get(internNum);
                    boolean result = acceptInternship(appToAccept.getInternship());
                    if (result){        
                    System.out.println("Internship accepted successfully.");
                    }   
                    else {
                        System.out.println("Failed to accept internship.");
                    }
                }
                System.out.println("Returning to Main Menu.");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }}while (choice != 3);
    }


    
    public ArrayList<Internship> viewInternships(repository repo, UserPreferences prefs){
        ArrayList<Internship> filteredInternships = new ArrayList<>();
        ArrayList<Internship> internships = repo.getInternships();
        for (int i = 0; i < internships.size(); i++){
            Internship internship = internships.get(i);
            if (prefs.passesFilters(internship) && internship.isVisible()){ // restricted to visible internships only
                filteredInternships.add(internship);
            }
        }
        Comparator<Internship> SortBy = prefs.getComparator();
        filteredInternships = (ArrayList<Internship>) filteredInternships.stream()
                .sorted(prefs.isAscending() ? SortBy : SortBy.reversed())
                .collect(Collectors.toCollection(ArrayList::new));
        for (int i = 0; i < filteredInternships.size(); i++){
            Internship internship = filteredInternships.get(i);
            System.out.println(i+1 + ", " + internship.toString());
        }
        return filteredInternships;
    }
    
    public String applyForInternship(Internship internship){
        if (applications.size() >= 3) {
            return "You have reached the cap of 3 internship applications. You are not allowed to apply for more internships.";
        }
        if (yearOfStudy < 3 && internship.getLevel() != InternshipLevel.BASIC){
            return "You are not eligible to apply for this internship, only basic internships are allowed for year 1 and 2s.";
        }

        if (internship.getPreferredMajor() != null && !internship.getPreferredMajor().equalsIgnoreCase(this.major)) {
             return "You are not eligible for this internship; not preferred major";
                 }

        for (InternshipApplication app : applications) {
            if (app.getInternship().equals(internship)) {
                return "You have already applied for this internship, so unable to apply again.";
        }
        }
        if (internship.isOpenForApplications()){
        InternshipApplication application = new InternshipApplication(this, internship);
        applications.add(application);
        internship.addApplication(application);
        }
        return "Application Submitted Successfully";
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
            if (app.getInternship() == internship){
                index = i;
                if (app.getApplicationStatus() != ApplicationStatus.SUCCESSFUL){
                    System.out.println("You cannot accept an unsuccessful application.");
                    return false;
                }
            }
        }
        if (index != -1) {
            for (int j = 0; j < applications.size(); j++){
                InternshipApplication application = applications.get(j);
                if (j != index)
                    application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                    application.getInternship().changeSlots(application.getInternship().getSlots()+1);
                    application.getInternship().reject(application.getStudent().getUserID());
            }return true;
        }return false;
    }

}
