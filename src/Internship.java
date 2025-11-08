package src;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Internship {
    private String title;
    private String description;
    private String level;  // "Basic", "Intermediate", "Advanced"
    private String preferredMajor;
    private LocalDate openDate;
    private LocalDate closeDate;
    private String status; // "Pending", "Approved", "Rejected", "Filled"
    private String companyName;
    private CompanyRepresentative representative;
    private int maxSlots;
    private boolean isVisible;
    private List<InternshipApplication> applications;

    public Internship(String title, String description, String level, String preferredMajor,
                      LocalDate openDate, LocalDate closeDate, String companyName,
                      CompanyRepresentative representative, int maxSlots) {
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
        this.isVisible = false; // hidden until approved
        this.applications = new ArrayList<>();
    }

    // ======= Getters and Setters =======
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getLevel() { return level; }
    public String getPreferredMajor() { return preferredMajor; }
    public LocalDate getOpenDate() { return openDate; }
    public LocalDate getCloseDate() { return closeDate; }
    public String getStatus() { return status; }
    public String getCompanyName() { return companyName; }
    public boolean isVisible() { return isVisible; }
    public List<InternshipApplication> getApplications() { return applications; }

    public void setStatus(String status) { this.status = status; }
    public void setVisible(boolean visible) { this.isVisible = visible; }

    // ======= Functional Methods =======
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
