package views.Dashboard;

import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class CCStaffDashboard implements IUserDashboard {

    private final Repository repo;
    private final CCStaffMenuView ccStaffMenuView;
    private final CCStaffService ccStaffService;
    private final CCStaffView ccStaffView;
    private final FilterView filterView;
    private final AuthService authService;
    private final AuthView authView;

    public CCStaffDashboard(Repository repository, CCStaffMenuView
    ccStaffMenuView, CCStaffView CCStaffView, CCStaffService
    CCStaffService, AuthView authView, AuthService authService,
    FilterView filterView) {
        this.ccStaffMenuView = ccStaffMenuView;
        this.repo = repository;
        this.ccStaffView = CCStaffView;
        this.ccStaffService = CCStaffService;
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

        CCStaff staff = (CCStaff) user;
        ccStaffView.displayDashboard(staff,
                repo.getPendingCompanyReps().size(),
                repo.getPendingInternships().size(),
                repo.getWithdrawals().size());

        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = ccStaffMenuView.displayMenu(sc);
            if (choice == -1) return;
            switch (choice) {
                case 1 -> ccStaffView.displayApproveRepsForm(sc, ccStaffService, repo);
                case 2 -> ccStaffView.displayApproveInternshipsForm(sc, ccStaffService, repo);
                case 3 -> ccStaffView.displayApproveWithdrawalsForm(sc, ccStaffService, repo);
                case 4 -> filterView.displayFilterMenu(sc, staff.getPrefs());
                case 5 -> ccStaffView.displayInternshipReportForm(ccStaffService, repo, staff.getPrefs());
                case 6 -> ccStaffView.displayStudentList(repo);
                case 7 -> ccStaffView.displayCompanyRepList(repo);
                case 8 -> authView.displayChangePasswordForm(sc, authService, staff);
                case 9 -> stayLoggedIn = false;
            }
        }
    }
}
