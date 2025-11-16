import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class App {

    private static final String STUDENT_FILE = "data/csv/sample_student_list.csv";
    private static final String STAFF_FILE = "data/csv/sample_staff_list.csv";
    private static final String CR_FILE = "data/csv/sample_company_representative_list.csv";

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
    private static FilterView filterView = new FilterView();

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
                if (choice == -1) return;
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
            repository.loadStudents(STUDENT_FILE);
            repository.loadCCStaff(STAFF_FILE);
            System.out.println("Data loaded successfully.");
        } catch (Exception e) {
            System.err.println("Failed to load data: " + e.getMessage());
        }
    }

    private static void saveData() {
        try {
            repository.saveData(STUDENT_FILE, STAFF_FILE, CR_FILE);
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

    private static void runCCStaffDashboard(CCStaff staff) {
        ccStaffView.displayDashboard(staff,
                repository.getPendingCompanyReps().size(),
                repository.getPendingInternships().size(),
                repository.getWithdrawals().size());
        
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = ccStaffMenuView.displayMenu(sc);
            if (choice == -1) return;
            switch (choice) {
                case 1 -> ccStaffView.displayApproveRepsForm(sc, ccStaffService, repository);
                case 2 -> ccStaffView.displayApproveInternshipsForm(sc, ccStaffService, repository);
                case 3 -> ccStaffView.displayApproveWithdrawalsForm(sc, ccStaffService, repository);
                case 4 -> filterView.displayFilterMenu(sc, staff.getPrefs());
                case 5 -> ccStaffView.displayInternshipReportForm(ccStaffService, repository, staff.getPrefs());
                case 6 -> ccStaffView.displayStudentList(repository);
                case 7 -> ccStaffView.displayCompanyRepList(repository);
                case 8 -> authView.displayChangePasswordForm(sc, authService, staff);
                case 9 -> stayLoggedIn = false;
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
            if (choice == -1) return;
            switch (choice) {
                case 1 -> crView.displayCreatedInternships(cr);
                case 2 -> filterView.displayFilterMenu(sc, cr.getPrefs());
                case 3 -> crView.displayCreateInternshipForm(sc, crService, cr, repository);
                case 4 -> crView.displayProcessApplicationsForm(sc, crService, cr, repository);
                case 5 -> crView.displayToggleVisibilityForm(sc, crService, cr);
                case 6 -> authView.displayChangePasswordForm(sc, authService, cr);
                case 7 -> stayLoggedIn = false;
            }
        }
    }
}