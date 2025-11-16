package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import models2.ApplicationStatus;
import models2.InternshipLevel;
import models2.Status;
import repo.*;

public class Internship {
    private String title;
    private String description;
    private InternshipLevel level;
    private String preferredMajor;
    private LocalDate openDate;
    private LocalDate closeDate;
    private Status status;
    private String companyName;
    private CR representative;
    private int totalSlots;
    private int availableSlots;
    private int maxSlots = 10;
    private boolean isVisible;
    private ArrayList<InternshipApplication> applications;
    private ArrayList<InternshipApplication> pending = new ArrayList<>();
    private ArrayList<InternshipApplication> accepted = new ArrayList<>();

    public Internship(String title, String description, InternshipLevel level,
    String preferredMajor, LocalDate openDate, LocalDate closeDate,
    String companyName, CR representative, int slots) {
        this.title = title;
        this.description = description;
        this.level = level;
        this.preferredMajor = preferredMajor;
        this.openDate = openDate;
        this.closeDate = closeDate;
        this.status = Status.PENDING;
        this.companyName = companyName;
        this.representative = representative;
        this.totalSlots = slots;
        this.availableSlots = slots;
        this.isVisible = false; // hidden until approved
        this.applications = new ArrayList<>();
    }

    // ======= Getters and Setters =======
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public InternshipLevel getLevel() { return level; }
    public String getPreferredMajor() { return preferredMajor; }
    public int getSlots() { return availableSlots; }
    public LocalDate getOpenDate() { return openDate; }
    public LocalDate getCloseDate() { return closeDate; }
    public Status getStatus() { return status; }
    public String getCompanyName() { return companyName; }
    public CR getRepresentative() { return representative; }
    public boolean isVisible() { return isVisible; }
    public ArrayList<InternshipApplication> getApplications() { return applications; }
    public ArrayList<InternshipApplication> getPending() { return pending; }
    public ArrayList<InternshipApplication> getAccepted() { return accepted; }


    public void setVisible(boolean visible) { this.isVisible = visible; }

    public void setStatus(Status status) {
        this.status = status;
        if (status == Status.APPROVED) {
            setVisible(true);
        }
    }

    // ======= Functional Methods =======
    public int changeSlots(int newTotal) {
        this.totalSlots = Math.min(newTotal, maxSlots);
        int confirmed = accepted.size();
        this.availableSlots = Math.max(0, totalSlots - confirmed);
        if (availableSlots <= 0) {
            this.status = Status.FILLED;
        }
        else if (this.status == Status.FILLED && availableSlots > 0) {
        this.status = Status.APPROVED;
        }
        return this.totalSlots;
    }

    public void addApplication(InternshipApplication app) {
        applications.add(app);
    }

    public boolean isOpenForApplications() {
        LocalDate now = LocalDate.now();
        return (status == Status.APPROVED) && isVisible &&
               now.isAfter(openDate) &&
               now.isBefore(closeDate.plusDays(1));
    }

    public boolean hasAvailableSlot() {
        
        return availableSlots > 0;
    }

    public void updateFilledStatus() {
        if (!hasAvailableSlot()) {
            this.status = Status.FILLED;
        }
    }

    // check approve method
    public void approve(String UserId){
        for (int i = 0;i<applications.size();i++ ){
            InternshipApplication application = applications.get(i);
            if (application.getStudent().getUserID().equalsIgnoreCase(UserId)){
                if (availableSlots <= 0){
                    System.out.println("No slots available");
                    return;
                }
                pending.add(application);
                application.setApplicationStatus(ApplicationStatus.SUCCESSFUL);
                applications.remove(i);
                System.out.println("Application approved");
                return;
            }
        }
        System.out.println("Application not found");
    }
    // check accept method
    public void accept(String UserId){
        for (int i = 0;i<pending.size();i++ ){
            InternshipApplication application = pending.get(i);
            if (application.getStudent().UserID.equalsIgnoreCase(UserId)){
                accepted.add(application);
                availableSlots -= 1;
                pending.remove(i);
                System.out.println("Application accepted");
                updateFilledStatus();
                return;
            }
        }
        System.out.println("Application not found");
    }
    public void rejectPending(String UserId){
        for (int i = 0;i<pending.size();i++ ){
            InternshipApplication application = pending.get(i);
            if (application.getStudent().UserID.equalsIgnoreCase(UserId)){
                pending.remove(i);
                application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                System.out.println("Pending application rejected");
                return;
            }
        }
        System.out.println("Application not found");
    }
    public void reject(String UserId){
        for (int i = 0;i<applications.size();i++ ){
            InternshipApplication application = applications.get(i);
            if (application.getStudent().UserID.equalsIgnoreCase(UserId)){
                application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                applications.remove(i);
                System.out.println("Application rejected");
                return;
            }
        }
        System.out.println("Application not found");
    }

    @Override
    public String toString() {
        return "Internship{" +
                "title='" + title + '\'' +
                ", level='" + level + '\'' +
                ", preferredMajor='" + preferredMajor + '\'' +
                ", slots='" + availableSlots + '\'' +
                ", company='" + companyName + '\'' +
                ", visible=" + isVisible +
                '}';
    }
}
