package frontend;

import java.util.Scanner;
import static utils.InputUtil.getValidatedChoice;
import utils.handleRegistration;
import repo.*;
import models.*;

public class Menu {

    // Constants for student ID validation
    private static final int STUDENT_ID_LENGTH = 9;
    private static final char STUDENT_ID_PREFIX_UPPER = 'U';
    // private static final char STUDENT_ID_PREFIX_LOWER = 'u';

    public static void main(String[] args) {
        Repository repo = new Repository();
        repo.loadCCStaff("src/main/resources/csv/sample_staff_list.csv");
        repo.loadStudents("src/main/resources/csv/sample_student_list.csv");
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Welcome to the Internship Management System!");
            System.out.println("=== Internship Placement Management System ===");
            System.out.println("1. Login");
            System.out.println("2. Register (Company Representative)");
            System.out.println("3. Change Password");
            System.out.println("0. Exit");

            choice = getValidatedChoice(sc, 0, 3);
            if (choice == -1) {
                System.out.println("Invalid input detected. Exiting system.");
                break;
            }

            switch (choice) {
                case 1 -> handleLogin(repo, sc);
                case 2 -> handleRegistration(repo, sc);
                case 3 -> handleChangePassword(repo, sc);
                case 0 -> {
                    System.out.println("Exiting the system. Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. " +
                "Please try again.");
            }
        } while (choice != 0);

        sc.close();
    }

    private static void handleLogin(Repository repo, Scanner sc) {
        System.out.println("Pls enter UserID:");
        String userID = sc.nextLine().trim();
        System.out.println("Pls enter Password:");
        String password = sc.nextLine();

        if (isStudentId(userID)) {
            handleStudentLogin(repo, userID, password, sc);
        } else {
            handleStaffOrCRLogin(repo, userID, password, sc);
        }
    }

   private static boolean isStudentId(String userID) {
        return userID.length() == STUDENT_ID_LENGTH &&
               (userID.charAt(0) == STUDENT_ID_PREFIX_UPPER);
    }

   private static void handleStudentLogin(Repository repo, String userID,
   String password, Scanner sc) {
        Student loggedInStudent = findStudent(repo, userID, password);
        if (loggedInStudent != null) {
            System.out.println("Login Successful! Welcome, " +
            loggedInStudent.getName());
            MenuStudent.menuStudent(repo, sc, loggedInStudent);
        } else {
            System.out.println("Invalid Student credentials. Please try again.");
        }
    }

   private static Student findStudent(Repository repo,
   String userID, String password) {
        for (Student student : repo.getStudents()) {
            if (student.login(userID, password)) {
                return student;
            }
        }
        return null;
    }

   private static void handleStaffOrCRLogin(Repository repo,
   String userID, String password, Scanner sc) {
        User loggedInUser = findStaff(repo, userID, password);
        if (loggedInUser == null) {
            loggedInUser = findCompanyRep(repo, userID, password);
        }

        if (loggedInUser != null) {
            if (loggedInUser instanceof CCStaff) {
                MenuCCStaff.menuCCStaff(repo, sc, (CCStaff) loggedInUser);
            } else if (loggedInUser instanceof CR) {
                MenuCR.menuCR(repo, sc, (CR) loggedInUser);
            }
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

   private static User findStaff(Repository repo,
   String userID, String password) {
        for (CCStaff staff : repo.getStaff()) {
            if (staff.login(userID, password)) {
                return staff;
            }
        }
        return null;
    }

   private static User findCompanyRep(Repository repo,
   String userID, String password) {
        for (CR rep : repo.getCompanyReps()) {
            if (rep.login(userID, password)) {
                return rep;
            }
        }
        return null;
    }

   private static void handleRegistration(Repository repo, Scanner sc) {
        boolean result = handleRegistration.registerUser(repo, sc);
    }

   private static void handleChangePassword(Repository repo, Scanner sc) {
        System.out.println("=== Change Password ===");
        System.out.println("Pls enter UserID:");
        String uid = sc.nextLine().trim();
        System.out.println("Pls enter Old Password:");
        String oldPw = sc.nextLine();
        System.out.println("Pls enter New Password:");
        String newPw = sc.nextLine();

        if (attemptPasswordChangeForStudents(repo, uid, oldPw, newPw)) {
            return;
        }
        if (attemptPasswordChangeForStaff(repo, uid, oldPw, newPw)) {
            return;
        }
        if (attemptPasswordChangeForCR(repo, uid, oldPw, newPw)) {
            return;
        }
        System.out.println("User not found or invalid old password. " +
        "Please try again.");
    }

   private static boolean attemptPasswordChangeForStudents(Repository repo,
   String uid, String oldPw, String newPw) {
        for (Student student : repo.getStudents()) {
            if (student.login(uid, oldPw)) {
                student.changePassword(uid, oldPw, newPw);
                return true;
            }
        }
        return false;
    }

   private static boolean attemptPasswordChangeForStaff(Repository repo,
   String uid, String oldPw, String newPw) {
        for (CCStaff staff : repo.getStaff()) {
            if (staff.login(uid, oldPw)) {
                staff.changePassword(uid, oldPw, newPw);
                return true;
            }
        }
        return false;
    }

   private static boolean attemptPasswordChangeForCR(Repository repo,
   String uid, String oldPw, String newPw) {
        for (CR rep : repo.getCompanyReps()) {
            if (rep.login(uid, oldPw)) {
                rep.changePassword(uid, oldPw, newPw);
                return true;
            }
        }
        return false;
    }
}

