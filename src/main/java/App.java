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
                        System.exit(0);
                    }
                }
            } else {
                if (currentUser instanceof Student) {
                    runStudentDashboard((Student) currentUser);
                } else if (currentUser instanceof CCStaff) {
                    runCCStaffDashboard((CCStaff) currentUser);
                } else if (currentUser instanceof CR) {
                    runCRDashboard((CR) currentUser);
                }
                
                currentUser = null; 
                System.out.println("You have been logged out.");
            }
        }
    }

    private static void loadData() {
        try {
            repository.loadStudents("students.csv");
            repository.loadCCStaff("staff.csv");
            System.out.println("Data loaded successfully.");
        } catch (Exception e) {
            System.err.println("Failed to load data: " + e.getMessage());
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
                case 3 -> {} // Handle "Apply for Internship" logic here
                case 4 -> {} // Handle "Withdraw Application" logic here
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
                case 1 -> {
                    var pendingReps = repository.getPendingCompanyReps();
                    ccStaffView.displayPendingCompanyReps(pendingReps);
                    // ... (add logic to select and approve)
                }
                case 2 -> {} // Handle "Approve Internships" logic
                case 7 -> stayLoggedIn = false;
            }
        }
    }

    private static void runCRDashboard(CR cr) {
        crView.displayDashboard(cr);
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = crMenuView.displayMenu(sc);
            switch (choice) {
                case 1 -> crView.displayCreatedInternships(cr);
                case 2 -> {} // Handle "Create Internship" logic
                case 3 -> {} // Handle "View Applications" logic
                case 4 -> stayLoggedIn = false;
            }
        }
    }
}