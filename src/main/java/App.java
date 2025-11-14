import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class App {

    // --- Declare all services and views ---
    private static Scanner sc = new Scanner(System.in);
    private static Repository repository = new Repository();

    // Services (The "Brains")
    private static AuthService authService = new AuthService();
    private static StudentService studentService = new StudentService();
    private static CCStaffService ccStaffService = new CCStaffService();
    private static CRService crService = new CRService();

    // Data Views (The "Printers")
    private static AuthView authView = new AuthView();
    private static StudentView studentView = new StudentView();
    private static CCStaffView ccStaffView = new CCStaffView();
    private static CRView crView = new CRView();

    // Menu Views (The "Navigators")
    private static MainMenuView mainMenuView = new MainMenuView();
    private static StudentMenuView studentMenuView = new StudentMenuView();
    private static CCStaffMenuView ccStaffMenuView = new CCStaffMenuView();
    private static CRMenuView crMenuView = new CRMenuView();

    // --- Main Application ---
    public static void main(String[] args) {
        // Load initial data from files
        loadData();

        // Variable to hold the currently logged-in user
        User currentUser = null;

        // Main application loop
        while (true) {
            if (currentUser == null) {
                // --- Logged-Out State ---
                int choice = mainMenuView.displayMenu(sc);
                switch (choice) {
                    case 1:
                        currentUser = authView.displayLoginForm(sc, authService, repository);
                        break;
                    case 2:
                        authView.displayRegistrationForm(sc, authService, repository);
                        break;
                    case 3:
                        System.out.println("Exiting application. Goodbye!");
                        System.exit(0);
                        break;
                }
            } else {
                // --- Logged-In State ---
                // Route to the correct dashboard based on user type
                if (currentUser instanceof Student) {
                    runStudentDashboard((Student) currentUser);
                } else if (currentUser instanceof CCStaff) {
                    runCCStaffDashboard((CCStaff) currentUser);
                } else if (currentUser instanceof CR) {
                    runCRDashboard((CR) currentUser);
                }
                
                // When the dashboard loop ends, the user has logged out.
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

    // --- User-Specific Sub-Loops ---

    private static void runStudentDashboard(Student student) {
        studentView.displayDashboard(student);
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = studentMenuView.displayMenu(sc);
            switch (choice) {
                case 1:
                    // 1. Get filtered list from the "brain" (Service)
                    var internships = studentService.getFilteredInternships(repository, student.getPrefs());
                    // 2. Give the list to the "printer" (View)
                    studentView.displayInternshipList(internships);
                    break;
                case 2:
                    studentView.displayMyApplications(student);
                    break;
                case 3:
                    // Handle "Apply for Internship" logic here
                    break;
                case 4:
                    // Handle "Withdraw Application" logic here
                    break;
                case 5:
                    stayLoggedIn = false; // Logout
                    break;
            }
        }
    }

    private static void runCCStaffDashboard(CCStaff staff) {
        // Show dynamic dashboard data
        ccStaffView.displayDashboard(staff,
                repository.getPendingCompanyReps().size(),
                repository.getPendingInternships().size(),
                repository.getWithdrawals().size());
        
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = ccStaffMenuView.displayMenu(sc);
            switch (choice) {
                case 1:
                    // Handle "Approve CR" logic
                    var pendingReps = repository.getPendingCompanyReps();
                    ccStaffView.displayPendingCompanyReps(pendingReps);
                    // ... (add logic to select and approve)
                    break;
                case 2:
                    // Handle "Approve Internships" logic
                    break;
                // ... other cases
                case 7:
                    stayLoggedIn = false; // Logout
                    break;
            }
        }
    }

    private static void runCRDashboard(CR cr) {
        crView.displayDashboard(cr);
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = crMenuView.displayMenu(sc);
            switch (choice) {
                case 1:
                    crView.displayCreatedInternships(cr);
                    break;
                case 2:
                    // Handle "Create Internship" logic
                    break;
                case 3:
                    // Handle "View Applications" logic
                    break;
                case 4:
                    stayLoggedIn = false; // Logout
                    break;
            }
        }
    }
}