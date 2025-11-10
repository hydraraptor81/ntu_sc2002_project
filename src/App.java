package src;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        repository repo = new repository();
        repo.loadCCStaff("src/csv/sample_staff_list.csv");
        repo.loadStudents("src/csv/sample_student_list.csv");
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Internship Management System!");
        int choice;
        do{
            System.out.println("=== Internship Placement Management System ===");
            System.out.println("1. Login");
            System.out.println("2. Register (Company Representative)");
            System.out.println("3. Change Password");
            System.out.println("0. Exit");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    // Handle login
                    System.out.println("Pls enter UserID:");
                    String userID = sc.next().trim();
                    System.out.println("Pls enter Password:");
                    String password = sc.next();
                    if (userID.length() == 9 && userID.charAt(0) == 'U'){
                        // Student login
                        Student loggedInStudent = null;
                        for (Student student : repo.getStudents()){
                            if (student.login(userID,password)){
                                loggedInStudent = student;
                                break;
                            }
                        }
                        if (loggedInStudent != null){
                            System.out.println("Login Successful! Welcome, " + loggedInStudent.getName());
                            loggedInStudent.menuStudent(repo);
                        } else {
                            System.out.println("Invalid Student credentials. Please try again.");
                        }
                    } else {
                        // CCStaff or CR login
                        User loggedInUser = null;
                        for (CCStaff staff : repo.getStaff()){
                            if (staff.login(userID,password)){
                                loggedInUser = staff;
                                break;
                            }
                        }
                        if (loggedInUser == null){
                            for (CR rep : repo.getCompanyReps()){
                                if (rep.login(userID,password)){
                                    loggedInUser = rep;
                                    break;
                                }
                            }
                        }
                        if (loggedInUser != null){
                            System.out.println("Login Successful! Welcome, " + loggedInUser.getName());
                            if (loggedInUser instanceof CCStaff){
                                ((CCStaff) loggedInUser).menuCCStaff(repo);
                            } else if (loggedInUser instanceof CR){
                                ((CR) loggedInUser).menuCR(repo);
                            }
                        } else {
                            System.out.println("Invalid credentials. Please try again.");
                        }
                    }
                    break;
                case 2:
                    // Handle registration (Company Representative)
                    System.out.println("=== Company Representative Registration ===");
                    System.out.println("Pls enter Company Email:");
                    String companyEmail = sc.next().trim();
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
                            System.out.println("Passwords do not match. Registration failed.");
                            continue;
                        } else {
                            dontMatch = false;
                        }
                    }
                    System.out.println("Pls enter Company Name:");
                    String companyName = sc.next().trim();
                    System.out.println("Pls enter Department:");
                    String department = sc.next().trim();
                    System.out.println("Pls enter Position:");
                    String position = sc.next().trim();
                    CR newCR = new CR(companyEmail, name,pw,companyName,department,position);
                    repo.getPendingCompanyReps().add(newCR);
                    System.out.println("Registration Successful! Your account is pending approval by CC Staff.");
                    break;
                case 3:
                    // Handle password change
                    System.out.println("=== Change Password ===");
                    System.out.println("Pls enter UserID:");
                    String uid = sc.next().trim();
                    System.out.println("Pls enter Old Password:");
                    String oldPw = sc.next();
                    System.out.println("Pls enter New Password:");
                    String newPw = sc.next();
                    User loggedInUser = null;
                    for (Student student : repo.getStudents()){
                        if (student.login(uid,oldPw)){
                            loggedInUser = student;
                            student.changePassword(uid, oldPw, newPw);
                            break;
                        }
                    }
                    if (loggedInUser == null){
                        for (CCStaff staff : repo.getStaff()){
                            if (staff.login(uid,oldPw)){
                                loggedInUser = staff;
                                staff.changePassword(uid, oldPw, newPw);
                                break;
                            }
                        }
                    }
                    if (loggedInUser == null){
                        for (CR rep : repo.getCompanyReps()){
                            if (rep.login(uid,oldPw)){
                                loggedInUser = rep;
                                rep.changePassword(uid, oldPw, newPw);
                                break;
                            }
                        }
                    }
                case 0:
                    System.out.println("Exiting the system. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }}while (choice != 0);

    }
    
}
