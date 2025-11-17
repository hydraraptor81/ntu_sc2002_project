package views.Dashboard;

import java.util.Scanner;
import models2.User;
import repo.Repository;
import services.*;
import views.AuthView;
import views.CCStaffView;
import views.CRView;
import views.FilterView;
import views.StudentView;

public interface IUserDashboard {
    void runDashboard(User user, Scanner sc, Repository repo,
                      AuthService authService, StudentService studentService,
                      CCStaffService ccStaffService, CRService crService,
                      FilterView filterView, AuthView authView,
                      StudentView studentView, CCStaffView ccStaffView,
                      CRView crView);
}