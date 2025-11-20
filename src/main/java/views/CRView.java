package views;

import models2.*;
import repo.Repository;
import services.CRService;
import utils.InputUtil;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class CRView {

    /** 
     * @param cr
     */
    public void displayDashboard(CR cr) {
        System.out.println("=== Company Representative Dashboard ===");
        System.out.println("UserID: " + cr.getUserID() + " Company: " +
                cr.getCompanyName() + " Department: " + cr.getDepartment() +
                " Position: " + cr.getPosition());
        displayCreatedInternships(cr);
        System.out.println();
    }

    /** 
     * @param cr
     */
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

    /** 
     * @param internship
     */
    public void displayApplications(Internship internship) {
        ArrayList<InternshipApplication> applications = internship.getApplications();
        ArrayList<InternshipApplication> pending = internship.getPending();
        ArrayList<InternshipApplication> accepted = internship.getAccepted();

        if (applications.isEmpty() && pending.isEmpty() && accepted.isEmpty()) {
            System.out.println("No applications found");
            return;
        }

        System.out.println("Slots available: " + internship.getSlots());
        System.out.println("Pending Review Applications:");
        for (int i = 0; i < applications.size(); i++) {
            InternshipApplication application = applications.get(i);
            System.out.println((i + 1) + ". " +
                    application.getStudent().getName() + " (UserID: " +
                    application.getStudent().getUserID() + ")");
        }

        System.out.println("Pending Student Acceptance:");
        for (int i = 0; i < pending.size(); i++) {
            InternshipApplication application = pending.get(i);
            System.out.println((i + 1) + ". " +
                    application.getStudent().getName() + " (UserID: " +
                    application.getStudent().getUserID() + ")");
        }

        System.out.println("Accepted Applications:");
        for (int i = 0; i < accepted.size(); i++) {
            InternshipApplication application = accepted.get(i);
            System.out.println("Application " + (i + 1) + ": " +
                    application.getStudent().getName() + " (UserID: " +
                    application.getStudent().getUserID() + ")");
        }
        System.out.println();
    }

    /** 
     * @param message
     */
    public void displayMessage(String message) {
        System.out.println(message);
    }

    /** 
     * @param sc
     * @param crService
     * @param cr
     * @param repo
     */
    public void displayCreateInternshipForm(Scanner sc, CRService crService,
                                            CR cr, Repository repo) {
        System.out.println("--- Create New Internship ---");
        System.out.println("Enter Title:");
        String title = sc.nextLine();

        System.out.println("Enter Description:");
        String description = sc.nextLine();

        InternshipLevel level = selectInternshipLevel(sc);
        if (level == null) return;

        String preferredMajors = selectMajor(sc);
        if (preferredMajors == null) return;

        System.out.println("Number of Slots (1-10):");
        int slots = InputUtil.getValidatedChoice(sc, 1, 10);
        if (slots == -1) return;

        int monthlyPay = InputUtil.getValidatedInt(sc,
        "Enter Monthly Pay (e.g., 1000): ");
        if (monthlyPay == -1) return;

        System.out.println("Opening Date (YYYY-MM-DD):");
        LocalDate openingDate = InputUtil.getValidatedDate(sc);
        if (openingDate == null) return;

        System.out.println("Closing Date (YYYY-MM-DD):");
        LocalDate closingDate = InputUtil.getValidatedDate(sc);
        if (closingDate == null) return;

        if (openingDate.isAfter(closingDate)) return;

        System.out.println("Internship Start Date (YYYY-MM-DD):");
        LocalDate startDate = InputUtil.getValidatedDate(sc);
        if (startDate == null) return;

        System.out.println("Internship End Date (YYYY-MM-DD):");
        LocalDate endDate = InputUtil.getValidatedDate(sc);
        if (endDate == null) return;

        if (startDate.isAfter(endDate)) return;

        String result = crService.createInternship(
            cr, title, description, level, preferredMajors,
            openingDate, closingDate,
            startDate, endDate,
            monthlyPay, slots, repo
        );

        System.out.println(result);
    }

    /** 
     * @param sc
     * @param crService
     * @param cr
     * @param repo
     */
    public void displayProcessApplicationsForm(Scanner sc,
                                CRService crService, CR cr, Repository repo) {
        System.out.println("--- Process Applications ---");

        if (cr.getCreatedInternships().isEmpty()) {
            System.out.println("You have not created any internships.");
            return;
        }

        System.out.println("Select an internship to view its applications:");
        displayCreatedInternships(cr);
        int choice = InputUtil.getValidatedChoice(sc, 1,
                                            cr.getCreatedInternships().size());
        if (choice == -1) return;

        Internship selectedInternship = cr.getCreatedInternships().get(choice - 1);
        displayApplications(selectedInternship);

        if (selectedInternship.getApplications().isEmpty()) {
            System.out.println("There are no new applications " +
                                "to process for this internship.");
            return;
        }

        String studentID = InputUtil.getValidStudentID(sc);
        if (studentID == "-1") return;

        System.out.println("1. Approve Application");
        System.out.println("2. Reject Application");
        int actionChoice = InputUtil.getValidatedChoice(sc, 1, 2);
        if (actionChoice == -1) return;

        if (actionChoice == 1) {
            crService.approveApplication(selectedInternship, studentID);
            System.out.println("Application approved and moved to " +
            "'Pending Student Acceptance'.");
        } else {
            crService.rejectApplication(selectedInternship, studentID);
            System.out.println("Application rejected.");
        }
    }

    /** 
     * @param sc
     * @param crService
     * @param cr
     */
    public void displayToggleVisibilityForm(Scanner sc,
                                        CRService crService, CR cr) {
        System.out.println("--- Toggle Internship Visibility ---");
        if (cr.getCreatedInternships().isEmpty()) {
            System.out.println("You have not created any internships.");
            return;
        }

        System.out.println("Select an internship to toggle its visibility:");
        displayCreatedInternships(cr);
        int choice = InputUtil.getValidatedChoice(sc, 1,
        cr.getCreatedInternships().size());
        if (choice == -1) return;

        Internship selectedInternship = cr.getCreatedInternships()
        .get(choice - 1);

        if (selectedInternship.getStatus() != Status.APPROVED) {
            System.out.println("Only APPROVED internships can have " +
            "their visibility toggled.");
            return;
        }

        crService.toggleVisibility(selectedInternship);
        System.out.println("Visibility toggled. New status: " +
                            (selectedInternship.isVisible() ?
                            "Visible" : "Hidden"));
    }
    /** 
     * @param sc
     * @param crService
     * @param cr
     */
    public void displayChangeSlotsForm(Scanner sc,
                                        CRService crService, CR cr) {
        System.out.println("--- Change Internships Slots ---");
        if (cr.getCreatedInternships().isEmpty()) {
            System.out.println("You have not created any internships.");
            return;
        }

        System.out.println("Select an internship to change slots:");
        displayCreatedInternships(cr);
        int choice = InputUtil.getValidatedChoice(sc, 1,
        cr.getCreatedInternships().size());
        if (choice == -1) return;

        Internship selectedInternship = cr.getCreatedInternships()
        .get(choice - 1);

        if (selectedInternship.getStatus() == Status.APPROVED) {
            System.out.println("Only UNAPPROVED internships can have " +
            "their slots changed.");
            return;
        }
        System.out.println("Current number of slots are: " + selectedInternship.getSlots());
        int slots = InputUtil.getValidatedChoice(sc, 1,10);
        if (slots == -1) return;
        crService.changeSlots(selectedInternship,slots);
        System.out.println("Changed Slots. New number of slots: " +
                            (selectedInternship.getSlots()));
    }
    /** 
     * @param sc
     * @return InternshipLevel
     */
    private InternshipLevel selectInternshipLevel(Scanner sc) {
        System.out.println("Select Level:");
        System.out.println("1. BASIC");
        System.out.println("2. INTERMEDIATE");
        System.out.println("3. ADVANCED");
        int levelChoice = InputUtil.getValidatedChoice(sc, 1, 3);
        if (levelChoice == -1) return null;
        return switch (levelChoice) {
            case 1 -> InternshipLevel.BASIC;
            case 2 -> InternshipLevel.INTERMEDIATE;
            case 3 -> InternshipLevel.ADVANCED;
            default -> null;
        };
    }

    /** 
     * @param sc
     * @return String
     */
    private String selectMajor(Scanner sc) {
        System.out.println("Select Preferred Major (1 only):");
        for (int i = 0; i < InputUtil.VALID_MAJORS.length; i++) {
            System.out.println((i + 1) + ". " + InputUtil.VALID_MAJORS[i]);
        }
        int majorIndex = InputUtil.getValidatedChoice(sc, 1,
                                                InputUtil.VALID_MAJORS.length);
        if (majorIndex == -1) return null;
        return InputUtil.VALID_MAJORS[majorIndex - 1];
    }
}
