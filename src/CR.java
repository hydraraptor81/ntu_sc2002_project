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
        do{
        if (!isApproved()){
            System.out.println("Your account is not approved yet. Pls wait for CC Staff to approve it.");
            return;
        }
        System.out.println("Welcome, " + this.getName() + " (Company: " + this.getCompanyName() + ")");
        System.out.println("1. View Created Internships");
        System.out.println("2. Create Internship");
        System.out.println("3. Logout");
        choice = sc.nextInt();
        switch (choice){
            case 1:
                viewCreatedInternships();
                if (createdInternships.size() == 0){
                    System.out.println("No internships created yet.");
                    break;
                }
                int sel;
                do{
                System.out.println("Pls enter internship number");
                int index = sc.nextInt() - 1;
                Internship internship = createdInternships.get(index);
                System.out.println("1. View Applications");
                System.out.println("2. Change Slots");
                System.out.println("3. Toggle Visibility");
                System.out.println("4. Back to Main Menu");
                sel = sc.nextInt();
                switch (sel) {
                    case 1:
                        viewApplications(internship);
                        System.out.println("Enter Application UserID to Approve/Reject:");
                        String appUserID = sc.next();
                        int appChoice;
                        do{
                        System.out.println("1. Approve Application");
                        System.out.println("2. Reject Application");
                        System.out.println("3. Back to Main Menu");
                        appChoice = sc.nextInt();
                        switch (appChoice) {
                            case 1:
                                approveApplication(internship, appUserID);
                                break;
                            case 2:
                                rejectApplication(internship, appUserID);
                                break;
                        }}while (appChoice != 3);
                        break;
                    case 2:
                        System.out.println("current slots: " + internship.getSlots());
                        System.out.println("Enter new number of slots:");
                        int newSlots = sc.nextInt();
                        changeSLots(internship, newSlots);
                        System.out.println("Slots updated successfully.");
                        break;
                    case 3:
                        toggleVisibility(internship);
                        System.out.println("Visibility toggled successfully."); 
                        break;
                }}while (sel != 4);
                break;
            case 2:
                System.out.println("Creating Internship:");
                System.out.println("Enter Title:");
                String title = sc.next();
                System.out.println("Enter Description:");
                String description = sc.next();
                System.out.println("Enter Level:");
                System.out.println("1. Basic");
                System.out.println("2. Intermediate");
                System.out.println("3. Advanced");
                int levelChoice = sc.nextInt();
                String level = "";
                switch (levelChoice) {
                    case 1:
                        level = "Basic";
                        break;
                    case 2:
                        level = "Intermediate";
                        break;
                    case 3:
                        level = "Advanced";         
                    default:
                        break;
                }
                System.out.println("Enter Preferred Majors (comma separated):");
                String majorsInput = sc.next();
                ArrayList<String> preferredMajors = new ArrayList<>();
                for (String major : majorsInput.split(",")) {
                    preferredMajors.add(major.trim());
                }
                System.out.println("Enter Number of Slots:");
                int slots = sc.nextInt();
                System.out.println("Enter Opening Date (YYYY-MM-DD):");
                String openingDateStr = sc.next();
                LocalDate openingDate = LocalDate.parse(openingDateStr);
                System.out.println("Enter Closing Date (YYYY-MM-DD):");
                String closingDateStr = sc.next();
                LocalDate closingDate = LocalDate.parse(closingDateStr);
                createInternship(title, description,level, getCompanyName(), this, preferredMajors, slots, openingDate, closingDate,repo);
                System.out.println("Internship Created Successfully!");
                break;
            case 3:
                System.out.println(logout(this.getUserID()));
                sc.close();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        } }while (choice != 3);
    }
    
    public void createInternship(String title,String description,String level,String companyName,CR companyRepresentativeInCharge, ArrayList<String> prefferedMajors,int slots,LocalDate openingDate,LocalDate closingDate,repository repo){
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
        Internship newInternshipOpportunity = new Internship(title, description, "Pending", prefferedMajors, openingDate, closingDate, companyName, companyRepresentativeInCharge, slots);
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
            Internship internship = createdInternships.get(i);
            System.out.println(internship.toString());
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
    public void changeSLots(Internship internship,int newSlots){
        internship.changeSlots(newSlots);
        return;
    }
    public void toggleVisibility(Internship internship){
        boolean visible = createdInternships.get((sc.nextInt()-1)).isVisible();
        createdInternships.get((sc.nextInt()-1)).setVisible(!visible);;
    }
    
}
