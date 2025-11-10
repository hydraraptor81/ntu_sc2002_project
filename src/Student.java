
package src;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Comparator;

public class Student extends User {
    private int yearOfStudy;
    private String major;
    private ArrayList<InternshipApplication> applications;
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
    public int getYearOfStudy() {return yearOfStudy;}
    public String getMajor() {return major;}
    public ArrayList<InternshipApplication> getApplications() {return applications;}
    public Internship getAcceptedInternship() {return acceptedInternship;}
    
    private boolean isValidStudentID(String userID) {
        return userID.matches("U\\d{7}[A-Za-z]");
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
                UserPreferences prefs = new UserPreferences();
                prefs.setDefault();
                int filterChoice;
                do{
                    System.out.println("1. View All Internships");
                    System.out.println("2. Set Filters");
                    System.out.println("3. Set Sorting");
                    System.out.println("4. Clear Filters and Sorting");
                    System.out.println("5. Back to Main Menu");
                    filterChoice = sc.nextInt();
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
                                setFilterChoice = sc.nextInt();
                                sc.nextLine(); // Consume newline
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
                                setSortby = sc.nextInt();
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
                            System.out.println("Filters cleared.");
                            break;
                        case 5:
                            break;
                        default:
                            System.out.println("Invalid choice.");
                }}while (filterChoice != 5);
                break;
            case 2:
                // Apply for Internship
            
                break;
            case 3:
                // View My Applications
                viewMyApplications();
                System.out.println("1. Accept an Internship (Only for Successful Applications)");
                System.out.println("2. Back to Main Menu");
                int appChoice = sc.nextInt();
                if (appChoice == 1){
                    System.out.println("Enter the internship number to accept:");
                    int internNum = sc.nextInt() - 1;
                    if (internNum < 0 || internNum >= applications.size()){
                        System.out.println("Invalid internship number.");
                        break;
                    }
                    InternshipApplication appToAccept = applications.get(internNum);
                    acceptInternship(appToAccept.getInternship());
                    System.out.println("Internship accepted successfully.");
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }}while (choice != 4);
    }


    
    public void viewInternships(repository repo, UserPreferences prefs){
        ArrayList<Internship> filteredInternships = new ArrayList<>();
        ArrayList<Internship> internships = repo.getInternships();
        for (int i = 0; i < internships.size(); i++){
            Internship internship = internships.get(i);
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
            System.out.println(internship.toString());
        }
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
        InternshipApplication application = new InternshipApplication(this, internship);
        applications.add(application);
        internship.addApplication(application);
        return "Application Submitted Successfully";
    }

    public void viewMyApplications(){
        if (applications.isEmpty()){
            System.out.println("No applications found.");
            return;
        }
        for (int i = 0; i < applications.size(); i++){
            InternshipApplication application = applications.get(i);
            System.out.println((i+1) + ". " + application.toString());
        }
    }
    public void acceptInternship(Internship internship){
        if (acceptedInternship != null){
            System.out.println("You have already accepted an internship.");
            return;
        }
        for (int i = 0; i < applications.size(); i++){
            InternshipApplication application = applications.get(i);
            if (application.getInternship() == internship){
                if (application.getApplicationStatus() != ApplicationStatus.SUCCESSFUL){
                    System.out.println("You cannot accept an unsuccessful application.");
                    return;
                }
                acceptedInternship = internship;
                application.setApplicationStatus(ApplicationStatus.ACCEPTED);
            } else {
                application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                application.getInternship().changeSlots(application.getInternship().getSlots()+1);
                application.getInternship().reject(application.getStudent().getUserID());
            }
        }
    }

}
