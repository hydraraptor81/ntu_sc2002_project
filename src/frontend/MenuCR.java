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
    public static void menuCR(repository repo, Scanner sc, CR cr){
        int choice;
        if (!cr.isApproved()){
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
            if (choice == -1){
                return;
            }
            int index;
            Internship internship;
            switch (choice){
                case 1:
                    if (cr.getCreatedInternships().isEmpty()) break;
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size());
                    if (index == -1){
                        break;
                    }
                    index -= 1;
                    internship = cr.getCreatedInternships().get(index);
                    cr.viewApplications(internship);
                    if (internship.getApplications().isEmpty()) break;
                    System.out.println("Enter Application UserID to Approve/Reject:");
                    String appUserID = getValidStudentID(sc, internship.getApplications());
                    if (appUserID == null){
                        break;
                    }
                    int appChoice;
                    System.out.println("1. Approve Application");
                    System.out.println("2. Reject Application");
                    System.out.println("3. Back to Internship Menu");
                    appChoice = getValidatedChoice(sc, 1, 3);
                    if (appChoice == -1){
                        break;
                    }   
                    switch (appChoice) {
                        case 1:
                            cr.approveApplication(internship, appUserID);
                            break;
                        case 2:
                            cr.rejectApplication(internship, appUserID);
                            break;
                        case 3:
                            break;
                    }
                    break;

                case 2:
                    if (cr.getCreatedInternships().isEmpty()) break;
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size());
                    if (index == -1){
                        break;
                    }
                    index -= 1;
                    internship = cr.getCreatedInternships().get(index);
                    System.out.println("Current slots: " + internship.getSlots());
                    System.out.println("Enter new number of slots:");
                    int newSlots;
                    newSlots = getValidatedChoice(sc, 1, 10);
                    if (newSlots == -1){
                        break;
                    }
                    cr.changeSlots(internship, newSlots);
                    System.out.println("Slots updated successfully.");
                    break;

                case 3:
                    if (cr.getCreatedInternships().isEmpty()) break;
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size());
                    if (index == -1){
                        break;
                    }
                    index -= 1;
                    internship = cr.getCreatedInternships().get(index);
                    cr.toggleVisibility(internship);
                    System.out.println("Visibility toggled successfully.");
                    break;

                case 4:
                    System.out.println("Creating Internship:");
                    System.out.println("Enter Title:");
                    String title = sc.nextLine();
                    boolean titleExist = false;
                    for (Internship internship2 : repo.getInternships()){
                        if (internship2.getTitle() == title){
                            titleExist = true;
                            break;
                        }
                    }
                    for (Internship internship3 : repo.getPendingInternships()){
                        if (internship3.getTitle() == title){
                            titleExist = true;
                            break;
                        }
                    }
                    if (titleExist){
                        System.out.println("Title alr exist");
                        break;
                    }

                    System.out.println("Enter Description:");
                    String description = sc.nextLine();

                    System.out.println("Level:");
                    System.out.println("1. Basic");
                    System.out.println("2. Intermediate");
                    System.out.println("3. Advanced");
                    int levelChoice;
                    levelChoice = getValidatedChoice(sc, 0, 3);
                    if (levelChoice == -1){
                        break;
                    }
                    InternshipLevel level = InternshipLevel.BASIC;
                    switch (levelChoice) {
                        case 1:
                            level = InternshipLevel.BASIC;
                            break;
                        case 2:
                            level = InternshipLevel.INTERMEDIATE;
                            break;
                        case 3:
                            level = InternshipLevel.ADVANCED;
                            break;
                        default:
                            System.out.println("Invalid choice. Defaulting to BASIC.");
                    }

                    
                    System.out.println("Preferred Major (1 only):");
                    for (int i = 0; i < VALID_MAJORS.length; i++){
                        System.out.println(i+1 + ". " + VALID_MAJORS[i]);
                    }
                    int majorIndex = getValidatedChoice(sc, 1, VALID_MAJORS.length);
                    if (majorIndex == -1){
                        break;
                    }
                    majorIndex -= 1;
                    String preferredMajors = VALID_MAJORS[majorIndex];
                    preferredMajors = preferredMajors.toLowerCase();

                    System.out.println("Number of Slots:");
                    int slots;
                    slots = getValidatedChoice(sc, 0, 10);
                    if (slots == -1){
                        break;
                    }

                    System.out.println("Opening Date (YYYY-MM-DD):");
                    LocalDate openingDate = getValidatedDate(sc);
                    if (openingDate == null){
                        break;
                    }
                    System.out.println("Closing Date (YYYY-MM-DD):");
                    LocalDate closingDate = getValidatedDate(sc);
                    if (closingDate == null){
                        break;
                    }
                    boolean result = cr.createInternship(title, description, level, cr.getCompanyName(), cr, preferredMajors, slots, openingDate, closingDate, repo);
                    if (result){
                    System.out.println("Internship Created Successfully!");
                    } else {
                    System.out.println("Failed to create internship.");
                    }
                    break;
                case 5:
                    System.out.println(cr.logout(cr.getUserID()));
                    break;
            }
        } while (choice != 5);
    }
}
