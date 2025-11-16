package views.handler;

import java.util.Scanner;

import models2.CR;
import models2.User;
import repo.Repository;
import services.AuthService;
import services.CRService;
import views.AuthView;
import views.CRMenuView;
import views.CRView;
import views.FilterView;

public class CRMenuHandler implements MenuHandler{
    private final Repository repository;
    private final CRMenuView crMenuView;
    private final CRView crView;
    private final CRService crService;
    private final AuthView authView;
    private final AuthService authService;
    private final FilterView filterView;

    public CRMenuHandler(Repository repository, CRMenuView crMenuView,CRView crView, CRService crService, AuthView authView, AuthService authService, FilterView filterView){
        this.repository = repository;
        this.crMenuView = crMenuView;
        this.crView = crView;
        this.crService = crService;
        this.authView = authView;
        this.authService = authService;
        this.filterView = filterView;
    }

    @Override
    public void runMenu(User user, Scanner sc) {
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
