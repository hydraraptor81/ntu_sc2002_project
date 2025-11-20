package views;

import java.util.Scanner;
import services.AuthService;
import repo.Repository;
import models2.User;

public class AuthView {

    /** 
     * @param sc
     * @param authService
     * @param repo
     * @return User
     */
    public User displayLoginForm(Scanner sc, AuthService authService, Repository repo) {
        System.out.println("=== Login ===");
        System.out.println("Enter UserID (Email):");
        String userID = sc.next().trim();
        System.out.println("Enter Password:");
        String password = sc.next();
        sc.nextLine();

        User loggedInUser = authService.login(repo, userID, password);

        if (loggedInUser != null) {
            System.out.println("Login Successful! Welcome, " +
            loggedInUser.getName());
            return loggedInUser;
        } else {
            System.out.println("Invalid UserID or Password. Login Failed.");
            return null;
        }
    }

    /** 
     * @param sc
     * @param authService
     * @param repo
     */
    public void displayRegistrationForm(Scanner sc, AuthService authService,
                                        Repository repo) {
        System.out.println("=== Company Representative Registration ===");

        System.out.println("Pls enter Company Email:");
        String companyEmail = sc.next().trim();

        System.out.println("Pls enter Name:");
        String name = sc.next().trim();
        sc.nextLine();

        String pw = "";
        while (true) {
            System.out.println("Pls enter Password:");
            pw = sc.next();
            System.out.println("Pls confirm Password:");
            String confirmPw = sc.next();
            if (pw.equals(confirmPw)) {
                sc.nextLine();
                break;
            } else {
                System.out.println("Passwords do not match. Please try again.");
            }
        }

        System.out.println("Pls enter Company Name:");
        String companyName = sc.nextLine().trim();
        System.out.println("Pls enter Department:");
        String department = sc.nextLine().trim();
        System.out.println("Pls enter Position:");
        String position = sc.nextLine().trim();

        String message = authService.registerCR(repo, companyEmail, name,
                                        pw, companyName, department, position);

        System.out.println(message);
    }

    /** 
     * @param sc
     * @param authService
     * @param currentUser
     */
    public void displayChangePasswordForm(Scanner sc, AuthService authService,
                                        User currentUser) {
        System.out.println("=== Change Password ===");
        System.out.println("Enter Old Password:");
        String oldPw = sc.nextLine().trim();

        System.out.println("Enter New Password:");
        String newPw = sc.nextLine().trim();

        System.out.println("Confirm New Password:");
        String confirmPw = sc.nextLine().trim();

        if (!newPw.equals(confirmPw)) {
            System.out.println("New passwords do not match. " +
            "Password change failed.");
            return;
        }

        String result = authService.changePassword(currentUser, oldPw, newPw);
        System.out.println(result);
    }
}
