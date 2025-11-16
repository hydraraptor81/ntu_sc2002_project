package views.handler;

import models2.*;
import repo.Repository;
import services.AuthService;
import services.StudentService;
import views.AuthView;
import views.FilterView;
import views.StudentMenuView;
import views.StudentView;

import java.util.Scanner;

public class StudentHandler implements MenuHandler{
    private final Repository repository;
    private final StudentMenuView studentMenuView;
    private final StudentView studentView;
    private final StudentService studentService;
    private final AuthView authView;
    private final AuthService authService;
    private final FilterView filterView;

    public StudentHandler(Repository repository,StudentMenuView studentMenuView,StudentView studentView, StudentService studentService, AuthView authView, AuthService authService, FilterView filterView){
        this.repository = repository;
        this.studentMenuView = studentMenuView;
        this.studentView = studentView;
        this.studentService = studentService;
        this.authView = authView;
        this.authService = authService;
        this.filterView = filterView;
    }

    @Override
    public void runMenu(User user,Scanner sc) {
        Student student = (Student) user;
        user.displayDashboard();
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = studentMenuView.displayMenu(sc);
            if (choice == -1) return;
            switch (choice) {
                case 1 -> {
                    var internships = studentService.getFilteredInternships(repository, student.getPrefs());
                    studentView.displayInternshipList(internships);
                }
                case 2 -> studentView.displayMyApplications(student);
                case 3 -> studentView.displayApplyForInternshipForm(sc, student, studentService, repository);
                case 4 -> studentView.displayAcceptInternshipform(sc, student, studentService, repository);
                case 5 -> studentView.displayWithdrawApplicationForm(sc, student, studentService, repository);
                case 6 -> filterView.displayFilterMenu(sc, student.getPrefs());
                case 7 -> authView.displayChangePasswordForm(sc, authService, student);
                case 8 -> stayLoggedIn = false;
            }
        }
    }
}
