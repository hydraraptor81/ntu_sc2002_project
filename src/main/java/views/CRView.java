package views;

import java.util.ArrayList;
import models2.CR;
import models2.Internship;
import models2.InternshipApplication;

public class CRView {

    public void displayDashboard(CR cr) {
        System.out.println("=== Company Representative Dashboard ===");
        System.out.println("UserID: " + cr.getUserID() + " Company: " +
                cr.getCompanyName() + " Department: " + cr.getDepartment() +
                " Position: " + cr.getPosition());
        displayCreatedInternships(cr);
        System.out.println();
    }

    public void displayCreatedInternships(CR cr) {
        if (cr.getCreatedInternships().isEmpty()) {
            System.out.println("No internships created yet.");
            return;
        }
        for (int i = 0; i < cr.getCreatedInternships().size(); i++) {
            Internship internship = cr.getCreatedInternships().get(i);
            System.out.println((i + 1) + ". " +
                    internship.getTitle() + " (Status: " +
                    internship.getStatus() + " Visible: " +
                    internship.isVisible() + " Slots: " +
                    internship.getSlots() + " Number of applicants: " +
                    internship.getApplications().size() + ")");
        }
        System.out.println();
    }

    public void displayApplications(Internship internship) {
        ArrayList<InternshipApplication> applications = internship.getApplications();
        ArrayList<InternshipApplication> pending = internship.getPending();
        ArrayList<InternshipApplication> accepted = internship.getAccepted();

        if (applications.isEmpty() && pending.isEmpty() && accepted.isEmpty()) {
            System.out.println("No applications found");
            return;
        }

        System.out.println("Slots available: " + internship.getSlots());
        System.out.println("Applications:");
        for (int i = 0; i < applications.size(); i++) {
            InternshipApplication application = applications.get(i);
            System.out.println("Application " + (i + 1) + ": " +
                    application.getStudent().getName() + " (UserID: " +
                    application.getStudent().getUserID() + ")");
        }

        System.out.println("Pending applications:");
        for (int i = 0; i < pending.size(); i++) {
            InternshipApplication application = pending.get(i);
            System.out.println("Application " + (i + 1) + ": " +
                    application.getStudent().getName() + " (UserID: " +
                    application.getStudent().getUserID() + ")");
        }

        System.out.println("Accepted applications:");
        for (int i = 0; i < accepted.size(); i++) {
            InternshipApplication application = accepted.get(i);
            System.out.println("Application " + (i + 1) + ": " +
                    application.getStudent().getName() + " (UserID: " +
                    application.getStudent().getUserID() + ")");
        }
        System.out.println();
    }
    
    public void displayMessage(String message) {
        System.out.println(message);
    }
}