package services;

import models2.*;
import repo.Repository;
import java.time.LocalDate;
import java.util.ArrayList;

public class CRService {

    public String createInternship(CR cr, String title, String description,InternshipLevel level, String preferredMajors,
                                    LocalDate openingDate, LocalDate closingDate,
                                    int slots, Repository repo) {

        if (cr.getCreatedInternships().size() >= 5) {
            return "You have reached the maximum number of created internships (5). Cannot create more.";
        }

        for (Internship internship : repo.getInternships()) {
            if (internship.getTitle().equalsIgnoreCase(title)) {
                return "An internship with this title already exists. Please choose a different title.";
            }
        }
        for (Internship internship : repo.getPendingInternships()) {
            if (internship.getTitle().equalsIgnoreCase(title)) {
                return "An internship with this title (pending approval) already exists. Please choose a different title.";
            }
        }

        Internship newInternship = new Internship(title, description, level,
                preferredMajors, openingDate, closingDate,
                cr.getCompanyName(), cr, slots);

        cr.getCreatedInternships().add(newInternship);
        repo.getPendingInternships().add(newInternship);
        return "Internship created successfully and is pending approval.";
    }

    public void approveApplication(Internship internship, String UserID) {
        internship.approve(UserID);
    }

    public void rejectApplication(Internship internship, String UserID) {
        internship.reject(UserID);
    }

    public void changeSlots(Internship internship, int newSlots) {
        internship.changeSlots(newSlots);
    }

    public void toggleVisibility(Internship internship) {
        boolean visible = internship.isVisible();
        internship.setVisible(!visible);
    }

    public InternshipApplication findApplicationByStudentID(String studentID, ArrayList<InternshipApplication> applications) {
        for (InternshipApplication app : applications) {
            if (app.getStudent().getUserID().equalsIgnoreCase(studentID)) {
                return app; 
            }
        }
        return null; 
    }
}
