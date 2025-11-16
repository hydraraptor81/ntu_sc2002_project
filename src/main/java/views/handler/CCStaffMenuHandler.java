package views.handler;

import java.util.Scanner;

import models2.*;
import repo.Repository;
import services.AuthService;
import services.CCStaffService;
import views.*;

public class CCStaffMenuHandler implements MenuHandler{

    private final Repository repository;
    private final CCStaffMenuView ccStaffMenuView;
    private final CCStaffView ccStaffView;
    private final CCStaffService ccStaffService;
    private final AuthView authView;
    private final AuthService authService;
    private final FilterView filterView;

    public CCStaffMenuHandler(Repository repository, CCStaffMenuView CCStaffMenuView, CCStaffView CCStaffView, CCStaffService CCStaffService, AuthView authView, AuthService authService, FilterView filterView){
        this.repository = repository;
        this.ccStaffMenuView = CCStaffMenuView;
        this.ccStaffView = CCStaffView;
        this.ccStaffService = CCStaffService;
        this.authView = authView;
        this.authService = authService;
        this.filterView = filterView;
    }

    @Override
    public void runMenu(User user, Scanner sc) {
        CCStaff ccStaff = (CCStaff) user;
        ccStaff.displayDashboard(repository);
        
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = ccStaffMenuView.displayMenu(sc);
            if (choice == -1) return;
            switch (choice) {
                case 1 -> ccStaffView.displayApproveRepsForm(sc, ccStaffService, repository);
                case 2 -> ccStaffView.displayApproveInternshipsForm(sc, ccStaffService, repository);
                case 3 -> ccStaffView.displayApproveWithdrawalsForm(sc, ccStaffService, repository);
                case 4 -> filterView.displayFilterMenu(sc, ccStaff.getPrefs());
                case 5 -> ccStaffView.displayInternshipReportForm(ccStaffService, repository, ccStaff.getPrefs());
                case 6 -> ccStaffView.displayStudentList(repository);
                case 7 -> ccStaffView.displayCompanyRepList(repository);
                case 8 -> authView.displayChangePasswordForm(sc, authService, ccStaff);
                case 9 -> stayLoggedIn = false;
            }
        }
    }
}
