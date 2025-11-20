package views.Dashboard;

import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class StudentDashboard implements IUserDashboard {

    private final Repository repo;
    private final StudentMenuView studentMenuView;
    private final StudentView studentView;
    private final StudentService studentService;
    private final AuthView authView;
    private final AuthService authService;
    private final FilterView filterView;

    public StudentDashboard(Repository repository,
    StudentMenuView studentMenuView, StudentView studentView,
    StudentService studentService, AuthView authView,
    AuthService authService, FilterView filterView) {
        this.repo = repository;
        this.studentMenuView = studentMenuView;
        this.studentView = studentView;
        this.studentService = studentService;
        this.authView = authView;
        this.authService = authService;
        this.filterView = filterView;
    }

    /** 
     * @param user
     * @param sc
     */
    public void runDashboard(User user, Scanner sc) {

        Student student = (Student) user;
        studentView.displayDashboard(student);
        boolean stayLoggedIn = true;

        while (stayLoggedIn) {
            int choice = studentMenuView.displayMenu(sc);
            if (choice == -1) return;
            switch (choice) {
                case 1 -> {
                    var internships = studentService
                    .getFilteredInternships(repo, student.getPrefs());
                    studentView.displayInternshipList(internships);
                }
                case 2 -> studentView.displayMyApplications(student);
                case 3 -> studentView.displayApplyForInternshipForm(sc, student, studentService, repo);
                case 4 -> studentView.displayWithdrawApplicationForm(sc, student, studentService, repo);
                case 5 -> studentView.displayAcceptInternshipForm(sc, student, studentService);
                case 6 -> filterView.displayFilterMenu(sc, student.getPrefs());
                case 7 -> authView.displayChangePasswordForm(sc, authService, student);
                case 8 -> stayLoggedIn = false;
            }
        }
    }
}
