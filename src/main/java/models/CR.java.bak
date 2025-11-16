package models;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import models2.InternshipLevel;

import static utils.InputUtil.getValidatedChoice;
import static utils.InputUtil.getValidatedDate;

import repo.*;
public class CR extends User{
    private String companyName;
    private String department;
    private String position;
    private boolean approved = false;
    private ArrayList<Internship> createdInternships = new ArrayList<>();

    public CR(String userID, String name, String password,String companyName,
    String department, String position){
        super(userID, name, password);
        this.companyName=companyName;
        this.department=department;
        this.position=position;
    }

    public String getCompanyName(){return companyName;}
    public String getDepartment(){return department;}
    public String getPosition(){return position;}
    public boolean isApproved(){return approved;}
    public ArrayList<Internship> getCreatedInternships(){
        return createdInternships;
    }
    public void setApproved(boolean approved){this.approved=approved;}

    public boolean dashboard(){
        System.out.println("=== Company Representative Dashboard ===");
        System.out.println("UserID: " + this.getUserID() + " Company: " +
        this.getCompanyName() + " Department: " + this.getDepartment() +
        " Position: " + this.getPosition());
        viewCreatedInternships();
        System.out.println();
        return true;
    }

    public boolean createInternship(String title,
                                String description,
                                InternshipLevel level,
                                String companyName,
                                CR companyRepresentativeInCharge,
                                String preferredMajors,
                                int slots,
                                LocalDate openingDate,
                                LocalDate closingDate,
                                Repository repo){
        if (createdInternships.size() >= 5){
            System.out.println("You have reached the maximum number of " +
            "created internships (5). Cannot create more.");
            return false;
        }
        for (Internship internship : repo.getInternships()){
            if (internship.getTitle().equalsIgnoreCase(title)){
                System.out.println("An internship with this title already " +
                "exists. Please choose a different title.");
                return false;
            }
        }
        for (Internship internship : repo.getPendingInternships()){
            if (internship.getTitle().equalsIgnoreCase(title)){
                System.out.println("An internship with this title " +
                "(pending approval) already exists. " +
                "Please choose a different title.");
            return false;
            }
        }
        Internship newInternshipOpportunity =
        new Internship(title, description, level, preferredMajors,
        openingDate, closingDate, companyName,
        companyRepresentativeInCharge, slots);

        createdInternships.add(newInternshipOpportunity);
        repo.getPendingInternships().add(newInternshipOpportunity);
        return true;
    }

    public void viewCreatedInternships(){
        if (createdInternships.size() == 0){
            System.out.println("No internships created yet.");
            return;
        }
        for (int i = 0; i< createdInternships.size(); i++){
            System.out.println((i+1) + ". " +
            createdInternships.get(i).getTitle() + " (Status: " +
            createdInternships.get(i).getStatus() + " Visible: " +
            createdInternships.get(i).isVisible() + " Slots: " +
            createdInternships.get(i).getSlots() + " Number of applicants: " +
            createdInternships.get(i).getApplications().size() + ")");
        }
        System.out.println();
        return;
    }

    public void viewApplications(Internship internship){
        ArrayList<InternshipApplication> applications = internship.getApplications();
        ArrayList<InternshipApplication> pending = internship.getPending();
        ArrayList<InternshipApplication> accepted = internship.getAccepted();
        if (applications.size() == 0 && pending.size() ==0 && accepted.size()==0){
            System.out.println("No applications found");
            return;
        }
        System.out.println("Slots available: " + internship.getSlots());
        System.out.println("Applications:");
        for (int i = 0; i< applications.size(); i++){
            InternshipApplication application = applications.get(i);
            System.out.println("Application " + (i+1) + ": " +
            application.getStudent().getName() + " (UserID: " +
            application.getStudent().getUserID() + ")");
        }
        System.out.println("Pending applications:");
        for (int i = 0; i< pending.size(); i++){
            InternshipApplication application = pending.get(i);
            System.out.println("Application " + (i+1) + ": " +
            application.getStudent().getName() + " (UserID: " +
            application.getStudent().getUserID() + ")");
        }
        System.out.println("Accepted applications:");
        for (int i = 0; i< accepted.size(); i++){
            InternshipApplication application = accepted.get(i);
            System.out.println("Application " + (i+1) + ": " +
            application.getStudent().getName() + " (UserID: " +
            application.getStudent().getUserID() + ")");
        }
        System.out.println();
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

