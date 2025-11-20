package views.Dashboard;

import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class CRDashboard implements IUserDashboard {

    private final Repository repo;
    private final CRMenuView crMenuView;
    private final CRView crView;
    private final CRService crService;
    private final AuthView authView;
    private final AuthService authService;
    private final FilterView filterView;

    public CRDashboard(Repository repository, CRMenuView crMenuView,
    CRView crView, CRService crService, AuthView authView,
    AuthService authService, FilterView filterView) {
        this.repo = repository;
        this.crMenuView = crMenuView;
        this.crView = crView;
        this.crService = crService;
        this.authView = authView;
        this.authService = authService;
        this.filterView = filterView;
    }

    /** 
     * @param user
     * @param sc
     */
    @Override
    public void runDashboard(User user, Scanner sc) {

        CR cr = (CR) user;
        if (!cr.isApproved()) {
            System.out.println("Your account is pending approval " +
            "by CC Staff. Please log out.");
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
                case 3 -> crView.displayCreateInternshipForm(sc, crService, cr, repo);
                case 4 -> crView.displayProcessApplicationsForm(sc, crService, cr, repo);
                case 5 -> crView.displayToggleVisibilityForm(sc, crService, cr);
                case 6 -> crView.displayChangeSlotsForm(sc, crService, cr);
                case 7 -> authView.displayChangePasswordForm(sc, authService, cr);
                case 8 -> stayLoggedIn = false;
            }
        }
    }
}
