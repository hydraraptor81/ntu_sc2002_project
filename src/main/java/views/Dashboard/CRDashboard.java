package views.Dashboard;

import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class CRDashboard implements IUserDashboard {

    private CRMenuView crMenuView;

    public CRDashboard(CRMenuView menuView) {
        this.crMenuView = menuView;
    }

    @Override
    public void runDashboard(User user, Scanner sc, Repository repo,
                             AuthService authService, StudentService studentService,
                             CCStaffService ccStaffService, CRService crService,
                             FilterView filterView, AuthView authView,
                             StudentView studentView, CCStaffView ccStaffView,
                             CRView crView) {
        
        CR cr = (CR) user;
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
                case 2 -> filterView.displayFilterMenu(sc, cr.getPrefs());
                case 3 -> crView.displayCreateInternshipForm(sc, crService, cr, repo);
                case 4 -> crView.displayProcessApplicationsForm(sc, crService, cr, repo);
                case 5 -> crView.displayToggleVisibilityForm(sc, crService, cr);
                case 6 -> authView.displayChangePasswordForm(sc, authService, cr);
                case 7 -> stayLoggedIn = false;
            }
        }
    }
}