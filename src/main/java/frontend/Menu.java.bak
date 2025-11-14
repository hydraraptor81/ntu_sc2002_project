package frontend;

import java.util.ArrayList;
import java.util.Scanner;
import static utils.InputUtil.getValidatedChoice;
import utils.handleRegistration;
import repo.*;
import models.*;

public class Menu {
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
            if (choice == -1){
                return;
            }
          switch (choice) {
                case 1 ->{
                    // Handle login
                    System.out.println("Pls enter UserID:");
                    String userID = sc.nextLine().trim();
                    System.out.println("Pls enter Password:");
                    String password = sc.nextLine();
                    if (userID.length() == 9 && (userID.charAt(0) == 'U'|| userID.charAt(0) =='u')){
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
                            MenuStudent.menuStudent(repo,sc,loggedInStudent);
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
                            if (loggedInUser instanceof CCStaff){
                                MenuCCStaff.menuCCStaff(repo,sc,((CCStaff) loggedInUser));
                            } else if (loggedInUser instanceof CR){
                                MenuCR.menuCR(repo,sc,((CR) loggedInUser));
                            }
                        } else {
                            System.out.println("Invalid credentials. Please try again.");
                        }
                    }
                }
                case 2 -> {
                    // Handle registration (Company Representative)
                   boolean result = handleRegistration.registerUser(repo,sc);
                }
                case 3 ->{
                    // Handle password change
                    System.out.println("=== Change Password ===");
                    System.out.println("Pls enter UserID:");
                    String uid = sc.nextLine().trim();
                    System.out.println("Pls enter Old Password:");
                    String oldPw = sc.nextLine();
                    System.out.println("Pls enter New Password:");
                    String newPw = sc.nextLine();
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
                }
                case 0 ->{
                    System.out.println("Exiting the system. Goodbye!");
                    sc.close();
                    return;
                }
                default ->
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice !=0);
    }
}
