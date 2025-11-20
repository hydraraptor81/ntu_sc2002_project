package utils;
import java.util.Scanner;
import repo.*;
import models2.*;

public class handleRegistration {
    private static Repository repo;
    /** 
     * @param repository
     * @param sc
     * @return boolean
     */
    public static boolean registerUser(Repository repository, Scanner sc) {
        repo = repository;
        System.out.println("=== Company Representative Registration ===");
        System.out.println("Pls enter Company Email:");
        String companyEmail = sc.next().trim();
        if (!isValidEmail(companyEmail)) {
            System.out.println("Email already exists. Registration failed.");
            return false;
        }
        System.out.println("Pls enter Name:");
        String name = sc.next().trim();
        boolean dontMatch = true;
        String pw = "";
        while (dontMatch){
            System.out.println("Pls enter Password:");
            pw = sc.next();
            System.out.println("Pls confirm Password:");
            String confirmPw = sc.next();
            if (!pw.equals(confirmPw)){
                System.out.println("Passwords do not match. " +
                "Registration failed.");
                continue;
            } else {
                dontMatch = false;
            }}
        System.out.println("Pls enter Company Name:");
        String companyName = sc.next().trim();
        System.out.println("Pls enter Department:");
        String department = sc.next().trim();
        System.out.println("Pls enter Position:");
        String position = sc.next().trim();
        CR newCR = new CR(companyEmail, name,companyName,department,
        position, false,pw);
        repo.getPendingCompanyReps().add(newCR);
        System.out.println("Registration Successful! " +
        "Your account is pending approval by CC Staff.");
        return true;
    }

    /** 
     * @param email
     * @return boolean
     */
    public static boolean isValidEmail(String email) {
        for (CR cr : repo.getCompanyReps()) {
            if (cr.getUserID().equalsIgnoreCase(email)) {
                return false; // Email already exists
            }
        }
        return true; // Email is valid
    }
}
