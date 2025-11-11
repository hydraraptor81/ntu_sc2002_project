package frontend;

import static utils.InputUtil.getValidatedChoice;
import static utils.InputUtil.getValidatedDate;

import java.time.LocalDate;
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
            int index;
            Internship internship;
            switch (choice){
                case 1:
                    if (cr.getCreatedInternships().isEmpty()) break;
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size()+1) - 1;
                    internship = cr.getCreatedInternships().get(index);
                    cr.viewApplications(internship);
                    if (internship.getApplications().isEmpty()) break;
                    System.out.println("Enter Application UserID to Approve/Reject:");
                    String appUserID = sc.nextLine();
                    int appChoice;
                    do {
                        System.out.println("1. Approve Application");
                        System.out.println("2. Reject Application");
                        System.out.println("3. Back to Internship Menu");
                        appChoice = getValidatedChoice(sc, 1, 3);
                        switch (appChoice) {
                            case 1:
                                cr.approveApplication(internship, appUserID);
                                break;
                            case 2:
                                cr.rejectApplication(internship, appUserID);
                                break;
                            case 3:
                                break;
                            default:
                                System.out.println("Invalid choice.");
                        }
                    } while (appChoice != 3);
                    break;

                case 2:
                    if (cr.getCreatedInternships().isEmpty()) break;
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size()+1) - 1;
                    internship = cr.getCreatedInternships().get(index);
                    System.out.println("Current slots: " + internship.getSlots());
                    System.out.println("Enter new number of slots:");
                    int newSlots;
                    newSlots = getValidatedChoice(sc, 1, 10);
                    cr.changeSlots(internship, newSlots);
                    System.out.println("Slots updated successfully.");
                    break;

                case 3:
                    if (cr.getCreatedInternships().isEmpty()) break;
                    System.out.println("Pls enter internship number");
                    index = getValidatedChoice(sc, 1, cr.getCreatedInternships().size()+1) - 1;
                    internship = cr.getCreatedInternships().get(index);
                    cr.toggleVisibility(internship);
                    System.out.println("Visibility toggled successfully.");
                    break;

                case 4:
                    System.out.println("Creating Internship:");
                    System.out.println("Enter Title:");
                    String title = sc.nextLine();

                    System.out.println("Enter Description:");
                    String description = sc.nextLine();

                    System.out.println("Enter Level:");
                    System.out.println("1. Basic");
                    System.out.println("2. Intermediate");
                    System.out.println("3. Advanced");
                    int levelChoice;
                    levelChoice = getValidatedChoice(sc, 0, 3);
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

                    System.out.println("Enter Preferred Major (1 only):");
                    String preferredMajors = sc.nextLine();
                    preferredMajors = preferredMajors.toLowerCase();

                    System.out.println("Enter Number of Slots:");
                    int slots;
                    slots = getValidatedChoice(sc, 0, 10);

                    System.out.println("Enter Opening Date (YYYY-MM-DD):");
                    LocalDate openingDate = getValidatedDate(sc);

                    System.out.println("Enter Closing Date (YYYY-MM-DD):");
                    LocalDate closingDate = getValidatedDate(sc);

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
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
    }
}
