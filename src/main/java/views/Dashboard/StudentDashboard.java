package views.Dashboard;

import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class StudentDashboard implements IUserDashboard {
    
    private StudentMenuView studentMenuView;

    public StudentDashboard(StudentMenuView menuView) {
        this.studentMenuView = menuView;
    }

    public void runDashboard(User user, Scanner sc, Repository repo,
                             AuthService authService, StudentService studentService,
                             CCStaffService ccStaffService, CRService crService,
                             FilterView filterView, AuthView authView,
                             StudentView studentView, CCStaffView ccStaffView,
                             CRView crView) {
        
        Student student = (Student) user;
        studentView.displayDashboard(student);
        boolean stayLoggedIn = true;
        
        while (stayLoggedIn) {
            int choice = studentMenuView.displayMenu(sc);
            switch (choice) {
                case 1 -> {
                    var internships = studentService.getFilteredInternships(repo, student.getPrefs());
                    studentView.displayInternshipList(internships);
                }
                case 2 -> studentView.displayMyApplications(student);
                case 3 -> studentView.displayApplyForInternshipForm(sc, student, studentService, repo);
                case 4 -> studentView.displayWithdrawApplicationForm(sc, student, studentService, repo);
                case 5 -> studentView.displayAcceptInternshipForm(sc, student); 
                case 6 -> filterView.displayFilterMenu(sc, student.getPrefs());
                case 7 -> authView.displayChangePasswordForm(sc, authService, student);
                case 8 -> stayLoggedIn = false;
            }
        }
    }
}