import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;
import views.handler.CCStaffMenuHandler;
import views.handler.CRMenuHandler;
import views.handler.StudentHandler;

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
        StudentHandler studentHandler  = new StudentHandler(repository, studentMenuView,studentView,studentService,authView,authService,filterView);
        CCStaffMenuHandler ccStaffMenuHandler = new CCStaffMenuHandler(repository, ccStaffMenuView, ccStaffView, ccStaffService, authView, authService, filterView);
        CRMenuHandler crMenuHandler = new CRMenuHandler(repository, crMenuView, crView, crService, authView, authService, filterView);
        Student.initHandler(studentHandler);
        CCStaff.initHandler(ccStaffMenuHandler);
        CR.initHandler(crMenuHandler);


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
                views.handler.MenuHandler menuHandler = currentUser.getMenuHandler();
                menuHandler.runMenu(currentUser, sc);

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

}