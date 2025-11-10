package src;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Internship {
    private String title;
    private String description;
    private String level;  // "Basic", "Intermediate", "Advanced"
    private ArrayList<String> preferredMajor;
    private LocalDate openDate;
    private LocalDate closeDate;
    private String status = "Pending"; // "Pending", "Approved", "Rejected", "Filled"
    private String companyName;
    private CR representative;
    private int maxSlots;
    private int slots;
    private boolean isVisible;
    private ArrayList<InternshipApplication> applications;
    private ArrayList<InternshipApplication> pending = new ArrayList<>();
    private ArrayList<InternshipApplication> accepted = new ArrayList<>();

    public Internship(String title, String description, String level, ArrayList<String> preferredMajor,
                      LocalDate openDate, LocalDate closeDate, String companyName,
                      CR representative, int maxSlots) {
        this.title = title;
        this.description = description;
        this.level = level;
        this.preferredMajor = preferredMajor;
        this.openDate = openDate;
        this.closeDate = closeDate;
        this.status = "Pending";
        this.companyName = companyName;
        this.representative = representative;
        this.maxSlots = Math.min(maxSlots, 10);
        this.slots = Math.min(maxSlots, 10);
        this.isVisible = false; // hidden until approved
        this.applications = new ArrayList<>();
    }

    // ======= Getters and Setters =======
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getLevel() { return level; }
    public ArrayList<String> getPreferredMajor() { return preferredMajor; }
    public int getSlots() { return slots; }
    public LocalDate getOpenDate() { return openDate; }
    public LocalDate getCloseDate() { return closeDate; }
    public String getStatus() { return status; }
    public String getCompanyName() { return companyName; }
    public boolean isVisible() { return isVisible; }
    public ArrayList<InternshipApplication> getApplications() { return applications; }
    public ArrayList<InternshipApplication> getPending() { return pending; }
    public ArrayList<InternshipApplication> getAccepted() { return accepted; }

    public void setStatus(String status) { this.status = status; }
    public void setVisible(boolean visible) { this.isVisible = visible; }

    // ======= Functional Methods =======
    
    public int changeSlots(int slots){
        this.slots = slots;
        return this.slots;
    }

    public int changeMaxSlots(int maxSlots){
        this.maxSlots = maxSlots;
        return this.maxSlots;
    }
    public void addApplication(InternshipApplication app) {
        applications.add(app);
    }

    public boolean isOpenForApplications() {
        LocalDate now = LocalDate.now();
        return status.equals("Approved") && isVisible &&
               now.isAfter(openDate.minusDays(1)) && now.isBefore(closeDate.plusDays(1)) &&
               !status.equals("Filled");
    }

    public boolean hasAvailableSlot() {
        long confirmed = applications.stream()
                .filter(app -> app.getStatus().equalsIgnoreCase("Successful"))
                .count();
        return confirmed < maxSlots;
    }

    public void updateFilledStatus() {
        if (!hasAvailableSlot()) {
            this.status = "Filled";
        }
    }
    
    public void approve(String UserId){
        for (int i = 0;i<applications.size();i++ ){
            InternshipApplication application = applications.get(i);
            if (application.getStudent().UserID == UserId){
                if (slots == 0){
                    System.out.println("No slots available");
                    return;
                }
                pending.add(application);
                application.setStatus("Successful");
                applications.remove(i);
                slots -= 1;
                System.out.println("Application approved");
                return;
            }
        }
        System.out.println("Application not found");
    }
    public void accept(String UserId){
        for (int i = 0;i<pending.size();i++ ){
            InternshipApplication application = pending.get(i);
            if (application.getStudent().UserID == UserId){
                accepted.add(application);
                application.setStatus("Accepted");
                pending.remove(i);
                System.out.println("Application accepted");
                return;
            }
        }
        System.out.println("Application not found");
    }
    public void rejectPending(String UserId){
        for (int i = 0;i<pending.size();i++ ){
            InternshipApplication application = pending.get(i);
            if (application.getStudent().UserID == UserId){
                pending.remove(i);
                application.setStatus("Rejected");
                slots += 1;
                System.out.println("Pending application rejected");
                return;
            }
        }
        System.out.println("Application not found");
    }
    public void reject(String UserId){
        for (int i = 0;i<applications.size();i++ ){
            InternshipApplication application = applications.get(i);
            if (application.getStudent().UserID == UserId){
                application.setStatus("Unsuccessful");
                applications.remove(i);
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
                ", status='" + status + '\'' +
                ", company='" + companyName + '\'' +
                ", visible=" + isVisible +
                '}';
    }
}
