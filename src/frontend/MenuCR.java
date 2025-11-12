package frontend;

import static utils.InputUtil.getValidStudentID;
import static utils.InputUtil.getValidatedChoice;
import static utils.InputUtil.getValidatedDate;
import static utils.InputUtil.VALID_MAJORS;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import models.Internship;
import models.CR;
import repo.InternshipLevel;
import repo.repository;

public class MenuCR {
    public static void menuCR(repository repo, Scanner sc, CR cr) {
        int choice;
        if (!cr.isApproved()) {
            System.out.println("Your account is not approved yet. Pls wait for CC Staff to approve it.");
            return;
        }
        System.out.println("Welcome, " + cr.getName() + " (Company: " + cr.getCompanyName() + ")");
        do {
            cr.dashboard();
            System.out.println("1. View Applications");
            System.out.println("2. Change Slots");
            System.out.println("3. Toggle Visibility");
            System.out.println("4. Create Internship");
            System.out.println("5. Logout");
            choice = getValidatedChoice(sc, 1, 5);
            if (choice == -1) {
                return;
            }
            int index;
            Internship internship;

            // --- REFACTOR: Main menu switch ---
            switch (choice) {
                case 1 -> { // View Applications
                    if (cr.getCreatedInternships().isEmpty()) {
                        System.out.println("You have not created any internships yet.");
                        break;
                    }
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size());
                    if (index == -1) {
                        break;
                    }
                    index -= 1;
                    internship = cr.getCreatedInternships().get(index);
                    cr.viewApplications(internship);

                    if (internship.getApplications().isEmpty()) {
                        break; // No applications to approve/reject
                    }
                    System.out.println("Enter Application UserID to Approve/Reject:");
                    String appUserID = getValidStudentID(sc, internship.getApplications());
                    if (appUserID == null) {
                        break;
                    }
                    int appChoice;
                    System.out.println("1. Approve Application");
                    System.out.println("2. Reject Application");
                    System.out.println("3. Back to Internship Menu");
                    appChoice = getValidatedChoice(sc, 1, 3);
                    if (appChoice == -1) {
                        break;
                    }

                    // --- Nested switch 1 ---
                    switch (appChoice) {
                        case 1 -> cr.approveApplication(internship, appUserID);
                        case 2 -> cr.rejectApplication(internship, appUserID);
                        case 3 -> { /* Do nothing, go back */ }
                    }
                }
                case 2 -> { // Change Slots
                    if (cr.getCreatedInternships().isEmpty()) {
                        System.out.println("You have not created any internships yet.");
                        break;
                    }
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size());
                    if (index == -1) {
                        break;
                    }
                    index -= 1;
                    internship = cr.getCreatedInternships().get(index);
                    System.out.println("Current slots: " + internship.getSlots());
                    System.out.println("Enter new number of slots (1-10):");
                    int newSlots;
                    newSlots = getValidatedChoice(sc, 1, 10);
                    if (newSlots == -1) {
                        break;
                    }
                    cr.changeSlots(internship, newSlots);
                    System.out.println("Slots updated successfully.");
                }
                case 3 -> { // Toggle Visibility
                    if (cr.getCreatedInternships().isEmpty()) {
                        System.out.println("You have not created any internships yet.");
                        break;
                    }
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size());
                    if (index == -1) {
                        break;
                    }
                    index -= 1;
                    internship = cr.getCreatedInternships().get(index);
                    cr.toggleVisibility(internship);
                    System.out.println("Visibility toggled successfully.");
                }
                case 4 -> { // Create Internship
                    if (cr.getCreatedInternships().size() >= 5) {
                        System.out.println("You have already created the maximum (5) of internship opportunities.");
                        break;
                    }

                    System.out.println("Creating Internship:");
                    System.out.println("Enter Title:");
                    String title = sc.nextLine();
                    boolean titleExist = false;
                    for (Internship internship2 : repo.getInternships()) {
                        if (internship2.getTitle().equals(title)) {
                            titleExist = true;
                            break;
                        }
                    }
                    if (titleExist) { // Check again in pending list if not found yet
                        for (Internship internship3 : repo.getPendingInternships()) {
                            if (internship3.getTitle().equals(title)) {
                                titleExist = true;
                                break;
                            }
                        }
                    }

                    if (titleExist) {
                        System.out.println("Title already exists. Please use a unique title.");
                        break;
                    }

                    System.out.println("Enter Description:");
                    String description = sc.nextLine();

                    System.out.println("Level:");
                    System.out.println("1. Basic");
                    System.out.println("2. Intermediate");
                    System.out.println("3. Advanced");
                    int levelChoice;
                    levelChoice = getValidatedChoice(sc, 1, 3);
                    if (levelChoice == -1) {
                        break;
                    }
                    
                    // --- Nested switch 2 ---
                    InternshipLevel level = switch (levelChoice) {
                        case 1 -> InternshipLevel.BASIC;
                        case 2 -> InternshipLevel.INTERMEDIATE;
                        case 3 -> InternshipLevel.ADVANCED;
                        default -> throw new IllegalStateException("Unexpected value: " + levelChoice);
                    };

                    System.out.println("Preferred Major (1 only):");
                    for (int i = 0; i < VALID_MAJORS.length; i++) {
                        System.out.println(i + 1 + ". " + VALID_MAJORS[i]);
                    }
                    int majorIndex = getValidatedChoice(sc, 1, VALID_MAJORS.length);
                    if (majorIndex == -1) {
                        break;
                    }
                    majorIndex -= 1;
                    String preferredMajors = VALID_MAJORS[majorIndex];
                    preferredMajors = preferredMajors.toLowerCase(); 

                    System.out.println("Number of Slots (1-10):");
                    int slots;
                    slots = getValidatedChoice(sc, 1, 10);
                    if (slots == -1) {
                        break;
                    }

                    System.out.println("Opening Date (YYYY-MM-DD):");
                    LocalDate openingDate = getValidatedDate(sc);
                    if (openingDate == null) {
                        break;
                    }
                    System.out.println("Closing Date (YYYY-MM-DD):");
                    LocalDate closingDate = getValidatedDate(sc);
                    if (closingDate == null) {
                        break;
                    }
                    boolean result = cr.createInternship(title, description, level, cr.getCompanyName(), cr, preferredMajors, slots, openingDate, closingDate, repo);
                    if (result) {
                        System.out.println("Internship Created Successfully! It is now pending approval.");
                    } else {
                        System.out.println("Failed to create internship.");
                    }
                }
                case 5 -> System.out.println(cr.logout(cr.getUserID()));
            }
        } while (choice != 5);
    }
}