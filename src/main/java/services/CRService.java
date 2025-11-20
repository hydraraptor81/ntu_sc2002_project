package services;

import models2.*;
import repo.Repository;
import java.time.LocalDate;

public class CRService {

    /** 
     * @param cr
     * @param title
     * @param description
     * @param level
     * @param preferredMajors
     * @param openingDate
     * @param closingDate
     * @param startDate
     * @param endDate
     * @param monthlyPay
     * @param slots
     * @param repo
     * @return String
     */
    public String createInternship(CR cr, String title, String description,
                                InternshipLevel level, String preferredMajors,
                                LocalDate openingDate, LocalDate closingDate,
                                LocalDate startDate, LocalDate endDate,
                                int monthlyPay, int slots, Repository repo) {

        if (cr.getCreatedInternships().size() >= 5) {
            return "You have reached the maximum number of " +
            "created internships (5). Cannot create more.";
        }

        for (Internship internship : repo.getInternships()) {
            if (internship.getTitle().equalsIgnoreCase(title)) {
                return "An internship with this title already exists. " +
                "Please choose a different title.";
            }
        }
        for (Internship internship : repo.getPendingInternships()) {
            if (internship.getTitle().equalsIgnoreCase(title)) {
                return "An internship with this title (pending approval) " +
                "already exists. Please choose a different title.";
            }
        }

        Internship newInternship = new Internship(title, description, level,
                preferredMajors, openingDate, closingDate,
                startDate, endDate, monthlyPay,
                cr.getCompanyName(), cr, slots);

        cr.getCreatedInternships().add(newInternship);
        repo.getPendingInternships().add(newInternship);
        return "Internship created successfully and is pending approval.";
    }

    /** 
     * @param internship
     * @param UserID
     */
    public void approveApplication(Internship internship, String UserID) {
        internship.approve(UserID);
    }

    /** 
     * @param internship
     * @param UserID
     */
    public void rejectApplication(Internship internship, String UserID) {
        internship.reject(UserID);
    }

    /** 
     * @param internship
     * @param newSlots
     */
    public void changeSlots(Internship internship, int newSlots) {
        internship.changeSlots(newSlots);
    }

    /** 
     * @param internship
     */
    public void toggleVisibility(Internship internship) {
        boolean visible = internship.isVisible();
        internship.setVisible(!visible);
    }
}
