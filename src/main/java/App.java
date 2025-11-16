import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class App {

    private static Scanner sc = new Scanner(System.in);
    private static Repository repository = new Repository();

    private static AuthService authService = new AuthService();
    private static StudentService studentService = new StudentService();
    private static CCStaffService ccStaffService = new CCStaffService();
    private static CRService crService = new CRService();

    private static AuthView authView = new AuthView();
    private static StudentView studentView = new StudentView();
    private static CCStaffView ccStaffView = new CCStaffView();
    private static CRView crView = new CRView();

    private static MainMenuView mainMenuView = new MainMenuView();
    private static StudentMenuView studentMenuView = new StudentMenuView();
    private static CCStaffMenuView ccStaffMenuView = new CCStaffMenuView();
    private static CRMenuView crMenuView = new CRMenuView();

    public static void main(String[] args) {
        loadData();
        User currentUser = null;

        while (true) {
            if (currentUser == null) {
                int choice = mainMenuView.displayMenu(sc);
                switch (choice) {
                    case 1 -> currentUser = authView.displayLoginForm(sc, authService, repository);
                    case 2 -> authView.displayRegistrationForm(sc, authService, repository);
                    case 3 -> {
                        System.out.println("Exiting application. Goodbye!");
                        saveData();
                        System.exit(0);
                    }
                }
            } else {
                if (currentUser instanceof Student student) {
                    runStudentDashboard(student);
                } else if (currentUser instanceof CCStaff staff) {
                    runCCStaffDashboard(staff);
                } else if (currentUser instanceof CR cr) {
                    runCRDashboard(cr);
                }
                
                currentUser = null; 
                System.out.println("You have been logged out.");
            }
        }
    }

    private static void loadData() {
        try {
            repository.loadStudents("src/main/resources/csv/sample_student_list.csv");
            repository.loadCCStaff("src/main/resources/csv/sample_staff_list.csv");
            System.out.println("Data loaded successfully.");
        } catch (Exception e) {
            System.err.println("Failed to load data: " + e.getMessage());
        }
    }

    private static void saveData() {
        try {
            repository.saveData("students.csv", "staff.csv", "companyreps.csv");
            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }

    private static void runStudentDashboard(Student student) {
        studentView.displayDashboard(student);
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = studentMenuView.displayMenu(sc);
            switch (choice) {
                case 1 -> {
                    var internships = studentService.getFilteredInternships(repository, student.getPrefs());
                    studentView.displayInternshipList(internships);
                }
                case 2 -> studentView.displayMyApplications(student);
                case 3 -> studentView.displayApplyForInternshipForm(sc, studentService, repository, student);
                case 4 -> studentView.displayWithdrawApplicationForm(sc, student, studentService, repository);
                case 5 -> stayLoggedIn = false;
            }
        }
    }

    private static void runCCStaffDashboard(CCStaff staff) {
        ccStaffView.displayDashboard(staff,
                repository.getPendingCompanyReps().size(),
                repository.getPendingInternships().size(),
                repository.getWithdrawals().size());
        
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = ccStaffMenuView.displayMenu(sc);
            switch (choice) {
                case 1 -> ccStaffView.displayApproveRepsForm(sc, ccStaffService, repository);
                case 2 -> ccStaffView.displayApproveInternshipsForm(sc, ccStaffService, repository);
                case 3 -> ccStaffView.displayApproveWithdrawalsForm(sc, ccStaffService, repository);
                case 4 -> ccStaffView.displayInternshipReportForm(ccStaffService, repository, staff.getPrefs());
                case 5 -> ccStaffView.displayStudentList(repository);
                case 6 -> ccStaffView.displayCompanyRepList(repository);
                case 7 -> stayLoggedIn = false;
            }
        }
    }

    private static void runCRDashboard(CR cr) {
        if (!cr.isApproved()) {
            System.out.println("Your account is pending approval by CC Staff. Please log out.");
            crView.displayDashboard(cr);
            return;
        }
        
        crView.displayDashboard(cr);
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = crMenuView.displayMenu(sc);
            switch (choice) {
                case 1 -> crView.displayCreatedInternships(cr);
                case 2 -> crView.displayCreateInternshipForm(sc, crService, cr, repository);
                case 3 -> crView.displayProcessApplicationsForm(sc, crService, cr, repository);
                case 4 -> stayLoggedIn = false;
            }
        }
    }
}