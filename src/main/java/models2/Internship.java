package models2;

import java.time.LocalDate;
import java.util.ArrayList;

public class Internship {
    private String title;
    private String description;
    private InternshipLevel level;
    private String preferredMajor;
    private LocalDate openDate;
    private LocalDate closeDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private int monthlyPay;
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

    public Internship(String title, String description,
                    InternshipLevel level, String preferredMajor,
                    LocalDate openDate, LocalDate closeDate,
                    LocalDate startDate, LocalDate endDate,
                    int monthlyPay, String companyName,
                    CR representative, int slots) {
        this.title = title;
        this.description = description;
        this.level = level;
        this.preferredMajor = preferredMajor;
        this.openDate = openDate;
        this.closeDate = closeDate;
        this.startDate = startDate;
        this.endDate = endDate;
        this.monthlyPay = monthlyPay;
        this.status = Status.PENDING;
        this.companyName = companyName;
        this.representative = representative;
        this.totalSlots = slots;
        this.availableSlots = slots;
        this.isVisible = false;
        this.applications = new ArrayList<>();
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public InternshipLevel getLevel() { return level; }
    public String getPreferredMajor() { return preferredMajor; }
    public int getSlots() { return availableSlots; }
    public LocalDate getOpenDate() { return openDate; }
    public LocalDate getCloseDate() { return closeDate; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public int getMonthlyPay() { return monthlyPay; }
    public Status getStatus() { return status; }
    public String getCompanyName() { return companyName; }
    public CR getRepresentative() { return representative; }
    public boolean isVisible() { return isVisible; }
    public ArrayList<InternshipApplication> getApplications() { return applications; }
    public ArrayList<InternshipApplication> getPending() { return pending; }
    public ArrayList<InternshipApplication> getAccepted() { return accepted; }

    public void setVisible(boolean visible) { this.isVisible = visible; }

    /** 
     * @param status
     */
    public void setStatus(Status status) {
        this.status = status;
        if (status == Status.APPROVED) {
            setVisible(true);
        }
    }

    /** 
     * @param newTotal
     * @return int
     */
    public int changeSlots(int newTotal) {
        if (status == Status.APPROVED){
            System.err.println("Cant change slots when Internship is already approved");
        }
        this.totalSlots = Math.min(newTotal, maxSlots);
        int confirmed = accepted.size();
        this.availableSlots = Math.max(0, totalSlots - confirmed);
        if (availableSlots <= 0) {
            this.status = Status.FILLED;
        } else if (this.status == Status.FILLED && availableSlots > 0) {
            this.status = Status.APPROVED;
        }
        return this.totalSlots;
    }

    /** 
     * @param app
     */
    public void addApplication(InternshipApplication app) {
        applications.add(app);
    }

    /** 
     * @return boolean
     */
    public boolean isOpenForApplications() {
        LocalDate now = LocalDate.now();
        return (status == Status.APPROVED) && isVisible &&
                now.isAfter(openDate) &&
                now.isBefore(closeDate.plusDays(1));
    }

    /** 
     * @return boolean
     */
    public boolean hasAvailableSlot() {
        return availableSlots > 0;
    }

    public void updateFilledStatus() {
        if (!hasAvailableSlot()) {
            this.status = Status.FILLED;
        }
    }

    /** 
     * @param UserId
     * @return boolean
     */
    public boolean approve(String UserId) {
        for (int i = 0; i < applications.size(); i++) {
            InternshipApplication application = applications.get(i);
            if (application.getStudent().getUserID().equalsIgnoreCase(UserId)) {
                if (availableSlots <= 0) {
                    return false;
                }
                pending.add(application);
                application.setApplicationStatus(ApplicationStatus.SUCCESSFUL);
                applications.remove(i);
                return true;
            }
        }
        return false;
    }

    /** 
     * @param UserId
     * @return boolean
     */
    public boolean accept(String UserId) {
        for (int i = 0; i < pending.size(); i++) {
            InternshipApplication application = pending.get(i);
            if (application.getStudent().userID.equalsIgnoreCase(UserId)) {
                accepted.add(application);
                availableSlots -= 1;
                pending.remove(i);
                updateFilledStatus();
                return true;
            }
        }
        return false;
    }

    /** 
     * @param UserId
     * @return boolean
     */
    public boolean rejectPending(String UserId) {
        for (int i = 0; i < pending.size(); i++) {
            InternshipApplication application = pending.get(i);
            if (application.getStudent().userID.equalsIgnoreCase(UserId)) {
                pending.remove(i);
                application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                return true;
            }
        }
        return false;
    }

    /** 
     * @param UserId
     * @return boolean
     */
    public boolean reject(String UserId) {
        for (int i = 0; i < applications.size(); i++) {
            InternshipApplication application = applications.get(i);
            if (application.getStudent().userID.equalsIgnoreCase(UserId)) {
                application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                applications.remove(i);
                return true;
            }
        }
        return false;
    }

    /** 
     * @return String
     */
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
