package frontend;

import static utils.InputUtil.getValidStudentID;
import static utils.InputUtil.getValidatedChoice;
import static utils.InputUtil.getValidatedDate;
import static utils.InputUtil.VALID_MAJORS;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;
import models.Internship;
import models2.InternshipLevel;
import models.CR;
import repo.Repository;

public class MenuCR {

    public static void menuCR(Repository repo, Scanner sc, CR cr) {
        if (!cr.isApproved()) {
            System.out.println("Your account is not approved yet. Pls wait " +
            "for CC Staff to approve it.");
            return;
        }
        System.out.println("Welcome, " + cr.getName() +
        " (Company: " + cr.getCompanyName() + ")");
        int choice;
        do {
            cr.dashboard();
            displayMainMenu();
            choice = getValidatedChoice(sc, 1, 5);
            if (choice == -1) return;

            switch (choice) {
                case 1 -> handleViewApplications(sc, cr);
                case 2 -> handleChangeSlots(sc, cr);
                case 3 -> handleToggleVisibility(sc, cr);
                case 4 -> handleCreateInternship(sc, repo, cr);
                case 5 -> System.out.println(cr.logout(cr.getUserID()));
            }
        } while (choice != 5);
    }

    private static void displayMainMenu() {
        System.out.println("1. View Applications");
        System.out.println("2. Change Slots");
        System.out.println("3. Toggle Visibility");
        System.out.println("4. Create Internship");
        System.out.println("5. Logout");
    }

    private static void handleViewApplications(Scanner sc, CR cr) {
        if (cr.getCreatedInternships().isEmpty()) {
            System.out.println("You have not created any internships yet.");
            return;
        }

        Internship selectedInternship = selectInternship(sc,
        cr.getCreatedInternships(), "Pls enter internship number");
        if (selectedInternship == null) return;

        cr.viewApplications(selectedInternship);

        if (selectedInternship.getApplications().isEmpty()) {
            return;
        }

        System.out.println("Enter Application UserID to Approve/Reject:");
        String appUserID = getValidStudentID(sc,
        selectedInternship.getApplications());
        if (appUserID == null) return;

        System.out.println("1. Approve Application");
        System.out.println("2. Reject Application");
        System.out.println("3. Back to Internship Menu");
        int appChoice = getValidatedChoice(sc, 1, 3);
        if (appChoice == -1) return;

        switch (appChoice) {
            case 1 -> cr.approveApplication(selectedInternship, appUserID);
            case 2 -> cr.rejectApplication(selectedInternship, appUserID);
            // case 3: Do nothing, go back
        }
    }

    private static void handleChangeSlots(Scanner sc, CR cr) {
        if (cr.getCreatedInternships().isEmpty()) {
            System.out.println("You have not created any internships yet.");
            return;
        }

        Internship selectedInternship = selectInternship(sc,
        cr.getCreatedInternships(), "Pls enter internship number");
        if (selectedInternship == null) return;

        System.out.println("Current slots: " + selectedInternship.getSlots());
        System.out.println("Enter new number of slots (1-10):");
        int newSlots = getValidatedChoice(sc, 1, 10);
        if (newSlots == -1) return;

        cr.changeSlots(selectedInternship, newSlots);
        System.out.println("Slots updated successfully.");
    }

    private static void handleToggleVisibility(Scanner sc, CR cr) {
        if (cr.getCreatedInternships().isEmpty()) {
            System.out.println("You have not created any internships yet.");
            return;
        }

        Internship selectedInternship = selectInternship(sc,
        cr.getCreatedInternships(), "Pls enter internship number");
        if (selectedInternship == null) return;

        cr.toggleVisibility(selectedInternship);
        System.out.println("Visibility toggled successfully.");
    }

    private static void handleCreateInternship(Scanner sc,
    Repository repo, CR cr) {
        if (cr.getCreatedInternships().size() >= 5) {
            System.out.println("You have already created the maximum (5) " +
            "of internship opportunities.");
            return;
        }

        System.out.println("Creating Internship:");
        System.out.println("Enter Title:");
        String title = sc.nextLine();

        if (isTitleDuplicate(title, repo)) {
            System.out.println("Title already exists. " +
            "Please use a unique title.");
            return;
        }

        System.out.println("Enter Description:");
        String description = sc.nextLine();

        System.out.println("Level:");
        System.out.println("1. Basic");
        System.out.println("2. Intermediate");
        System.out.println("3. Advanced");
        int levelChoice = getValidatedChoice(sc, 1, 3);
        if (levelChoice == -1) return;

        InternshipLevel level = switch (levelChoice) {
            case 1 -> InternshipLevel.BASIC;
            case 2 -> InternshipLevel.INTERMEDIATE;
            case 3 -> InternshipLevel.ADVANCED;
            default -> throw new IllegalStateException("Unexpected value: "
            + levelChoice);
        };

        System.out.println("Preferred Major (1 only):");
        for (int i = 0; i < VALID_MAJORS.length; i++) {
            System.out.println((i + 1) + ". " + VALID_MAJORS[i]);
        }
        int majorIndex = getValidatedChoice(sc, 1, VALID_MAJORS.length);
        if (majorIndex == -1) return;
        String preferredMajors = VALID_MAJORS[majorIndex - 1].toLowerCase();

        System.out.println("Number of Slots (1-10):");
        int slots = getValidatedChoice(sc, 1, 10);
        if (slots == -1) return;

        System.out.println("Opening Date (YYYY-MM-DD):");
        LocalDate openingDate = getValidatedDate(sc);
        if (openingDate == null) return;

        System.out.println("Closing Date (YYYY-MM-DD):");
        LocalDate closingDate = getValidatedDate(sc);
        if (closingDate == null) return;

        boolean result = cr.createInternship(
                title, description, level, cr.getCompanyName(), cr,
                preferredMajors, slots, openingDate, closingDate, repo
        );

        if (result) {
            System.out.println("Internship Created Successfully! " +
            "It is now pending approval.");
        } else {
            System.out.println("Failed to create internship.");
        }
    }

    // Helper method to select an internship from a list
    private static Internship selectInternship(Scanner sc,
    List<Internship> internships, String prompt) {
        System.out.println(prompt);
        int index = getValidatedChoice(sc, 1, internships.size());
        if (index == -1) return null;
        return internships.get(index - 1);
    }

    // Helper method to check for duplicate titles
    private static boolean isTitleDuplicate(String title, Repository repo) {
        for (Internship internship : repo.getInternships()) {
            if (internship.getTitle().equals(title)) {
                return true;
            }
        }
        for (Internship internship : repo.getPendingInternships()) {
            if (internship.getTitle().equals(title)) {
                return true;
            }
        }
        return false;
    }
}

