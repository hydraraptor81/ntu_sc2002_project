package views.Dashboard;

import java.util.Scanner;
import models2.*;
import repo.Repository;
import services.*;
import views.*;

public class CCStaffDashboard implements IUserDashboard {

    private CCStaffMenuView ccStaffMenuView;

    public CCStaffDashboard(CCStaffMenuView menuView) {
        this.ccStaffMenuView = menuView;
    }

    @Override
    public void runDashboard(User user, Scanner sc, Repository repo,
                             AuthService authService, StudentService studentService,
                             CCStaffService ccStaffService, CRService crService,
                             FilterView filterView, AuthView authView,
                             StudentView studentView, CCStaffView ccStaffView,
                             CRView crView) {
        
        CCStaff staff = (CCStaff) user;
        ccStaffView.displayDashboard(staff,
                repo.getPendingCompanyReps().size(),
                repo.getPendingInternships().size(),
                repo.getWithdrawals().size());
        
        boolean stayLoggedIn = true;
        while (stayLoggedIn) {
            int choice = ccStaffMenuView.displayMenu(sc);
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