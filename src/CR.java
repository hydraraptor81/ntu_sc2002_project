package src;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class CR extends User{
    private String companyName;
    private String department;
    private String position;
    private boolean approved = false;
    private ArrayList<Internship> createdInternships = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public CR(String userID, String name, String password,String companyName, String department, String position){
        super(userID, name, password);
        this.companyName=companyName;
        this.department=department;
        this.position=position;
    }

    public String getCompanyName(){return companyName;}
    public String getDepartment(){return department;}
    public String getPosition(){return position;}
    public boolean isApproved(){return approved;}
    public ArrayList<Internship> getCreatedInternships(){return createdInternships;}
    public void setApproved(boolean approved){this.approved=approved;}

    public void menuCR(repository repo){
        int choice;
        if (!isApproved()){
            System.out.println("Your account is not approved yet. Pls wait for CC Staff to approve it.");
            return;
        }
        do {
            System.out.println("Welcome, " + this.getName() + " (Company: " + this.getCompanyName() + ")");
            System.out.println("1. View Created Internships");
            System.out.println("2. Create Internship");
            System.out.println("3. Logout");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice){
                case 1:
                    viewCreatedInternships();
                    if (createdInternships.isEmpty()) break;
                    System.out.println("Pls enter internship number");
                    int index = sc.nextInt() - 1;
                    sc.nextLine(); // Consume newline

                    if (index < 0 || index >= createdInternships.size()) {
                        System.out.println("Invalid internship number.");
                        break;
                    }

                    Internship internship = createdInternships.get(index);
                    int sel;
                    do {
                        System.out.println("1. View Applications");
                        System.out.println("2. Change Slots");
                        System.out.println("3. Toggle Visibility");
                        System.out.println("4. Back to Main Menu");
                        sel = sc.nextInt();
                        sc.nextLine(); // Consume newline

                        switch (sel) {
                           case 1:
                                viewApplications(internship);
                                if (internship.getApplications().isEmpty()) break;
                                System.out.println("Enter Application UserID to Approve/Reject:");
                                String appUserID = sc.nextLine();
                                int appChoice;
                                do {
                                    System.out.println("1. Approve Application");
                                    System.out.println("2. Reject Application");
                                    System.out.println("3. Back to Internship Menu");
                                    appChoice = sc.nextInt();
                                    sc.nextLine(); // Consume newline

                                    switch (appChoice) {
                                        case 1:
                                            approveApplication(internship, appUserID);
                                            break;
                                        case 2:
                                            rejectApplication(internship, appUserID);
                                            break;
                                        case 3:
                                            break;
                                        default:
                                            System.out.println("Invalid choice.");
                                    }
                                } while (appChoice != 3);
                                break;
                            case 2:
                                System.out.println("Current slots: " + internship.getSlots());
                                System.out.println("Enter new number of slots:");
                                int newSlots = sc.nextInt();
                                sc.nextLine(); // Consume newline
                                changeSlots(internship, newSlots);
                                System.out.println("Slots updated successfully.");
                                break;
<<<<<<< HEAD
                            case 3:
                                toggleVisibility(internship);
                                System.out.println("Visibility toggled successfully.");
                                break;
                            case 4:
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                    } while (sel != 4);
                    break;
                case 2:
                    System.out.println("Creating Internship:");
                    System.out.println("Enter Title:");
                    String title = sc.nextLine();

                    System.out.println("Enter Description:");
                    String description = sc.nextLine();

                    System.out.println("Enter Level:");
                    System.out.println("1. Basic");
                    System.out.println("2. Intermediate");
                    System.out.println("3. Advanced");
                    int levelChoice = sc.nextInt();
                    sc.nextLine(); // Consume newline

                    InternshipLevel level = InternshipLevel.BASIC;
                    switch (levelChoice) {
                        case 1:
                            level = InternshipLevel.BASIC;
                            break;
                        case 2:
                            level = InternshipLevel.INTERMEDIATE;
                            break;
                        case 3:
                            level = InternshipLevel.ADVANCED;
                            break;
                        default:
                            System.out.println("Invalid choice. Defaulting to BASIC.");
                    }

                    System.out.println("Enter Preferred Major (1 only):");
                    String preferredMajors = sc.nextLine();

                    System.out.println("Enter Number of Slots:");
                    int slots = sc.nextInt();
                    sc.nextLine(); // Consume newline

                    System.out.println("Enter Opening Date (YYYY-MM-DD):");
                    String openingDateStr = sc.nextLine();
                    LocalDate openingDate;
                    try {
                        openingDate = LocalDate.parse(openingDateStr);
                    } catch (Exception e) {
                        System.out.println("Invalid date format. Using today's date.");
                        openingDate = LocalDate.now();
                    }

                    System.out.println("Enter Closing Date (YYYY-MM-DD):");
                    String closingDateStr = sc.nextLine();
                    LocalDate closingDate;
                    try {
                        closingDate = LocalDate.parse(closingDateStr);
                    } catch (Exception e) {
                        System.out.println("Invalid date format. Using today's date.");
                        closingDate = LocalDate.now();
                    }

                    createInternship(title, description, level, getCompanyName(), this, preferredMajors, slots, openingDate, closingDate, repo);
                    System.out.println("Internship Created Successfully!");
                    break;
                case 3:
                    System.out.println(logout(this.getUserID()));
                    sc.close();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 3);
    }

    public void createInternship(String title,
                                String description,
                                InternshipLevel level,
                                String companyName,
                                CR companyRepresentativeInCharge,
                                String preferredMajors,
                                int slots,
                                LocalDate openingDate,
                                LocalDate closingDate,
                                repository repo){
        if (createdInternships.size() >= 5){
            System.out.println("You have reached the maximum number of created internships (5). Cannot create more.");
            return;
        }
        for (Internship internship : createdInternships){
            if (internship.getTitle().equalsIgnoreCase(title)){
                System.out.println("An internship with this title already exists. Please choose a different title.");
                return;
            }
        }
        Internship newInternshipOpportunity =
        new Internship(title, description, level, preferredMajors,
        openingDate, closingDate, companyName,
        companyRepresentativeInCharge, slots);

        createdInternships.add(newInternshipOpportunity);
        repo.getPendingInternships().add(newInternshipOpportunity);
        return;
    }

    public void viewCreatedInternships(){
        if (createdInternships.size() == 0){
            System.out.println("No internships created yet.");
            return;
        }
        for (int i = 0; i< createdInternships.size(); i++){
            System.out.println((i+1) + ". " + createdInternships.get(i).toString());
        }
        return;
    }

    public void viewApplications(Internship internship){
        ArrayList<InternshipApplication> applications = internship.getApplications();
        if (applications.size() == 0){
            System.out.println("No applications found");
            return;
        }
        System.out.println("Slots available: " + internship.getSlots());
        for (int i = 0; i< applications.size(); i++){
            InternshipApplication application = applications.get(i);
            System.out.println("Application " + (i+1) + ": " + application.getStudent().getName() + " (UserID: " + application.getStudent().getUserID() + ")");
        }
        return;
    }

    public void approveApplication(Internship internship,String UserID){
        internship.approve(UserID);
        return;
    }

    public void rejectApplication(Internship internship,String UserID){
        internship.reject(UserID);
        return;
    }

    public void changeSlots(Internship internship,int newSlots){
        internship.changeSlots(newSlots);
        return;
    }

    public void toggleVisibility(Internship internship){
        boolean visible = internship.isVisible();
        internship.setVisible(!visible);
    }
}

