package views;

import models2.Student;
import models2.Internship;
import models2.InternshipApplication;
import repo.Repository;
import services.StudentService;
import utils.InputUtil;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentView {

    public void displayDashboard(Student student) {
        System.out.println("=== Student Dashboard ===");
        System.out.println("UserID: " + student.getUserID() + " Major: " +
                student.getMajor() + " Year of Study: " +
                student.getYearOfStudy());

        if (student.getAcceptedInternship() != null) {
            System.out.println("Accepted Internship: " +
                    student.getAcceptedInternship().getTitle() + " at " +
                    student.getAcceptedInternship().getCompanyName());
        } else {
            displayMyApplications(student);
        }
        System.out.println();
    }

    public void displayMyApplications(Student student) {
        if (student.getApplications().isEmpty()) {
            System.out.println("No applications found.");
            return;
        }
        for (int i = 0; i < student.getApplications().size(); i++) {
            InternshipApplication application = student.getApplications().get(i);
            System.out.println((i + 1) + ". " + application.toString());
        }
        System.out.println();
    }

    public void displayInternshipList(ArrayList<Internship> filteredInternships) {
        if (filteredInternships.isEmpty()) {
            System.out.println("No internships found matching your filters.");
            return;
        }
        for (int i = 0; i < filteredInternships.size(); i++) {
            Internship internship = filteredInternships.get(i);
            System.out.println(i + 1 + ". Title: " + internship.getTitle() +
                    " | Company: " + internship.getCompanyName() +
                    " | Pay: $" + internship.getMonthlyPay() +
                    "\n   Level: " + internship.getLevel() + 
                    " | Slots: " + internship.getSlots() +
                    "\n   Apply by: " + internship.getCloseDate() +
                    " | Starts: " + internship.getStartDate() +
                    " | Ends: " + internship.getEndDate());
        }
        System.out.println();
    }

    public void displayApplyForInternshipForm(Scanner sc, Student student, StudentService studentService, Repository repo) {
        System.out.println("--- Apply for Internship ---");
        ArrayList<Internship> internships = studentService.getFilteredInternships(repo, student.getPrefs());
        displayInternshipList(internships);

        if (internships.isEmpty()) {
            return;
        }

        System.out.println("Enter the internship number to apply for:");
        int choice = InputUtil.getValidatedChoice(sc, 1, internships.size());
        if (choice == -1) {
            System.out.println("Returning to menu.");
            return;
        }

        Internship selectedInternship = internships.get(choice - 1);
        String result = student.applyForInternship(selectedInternship);
        System.out.println(result);
    }

    public void displayAcceptInternshipform(Scanner sc, Student student, StudentService studentService, Repository repo){
        System.out.println("--- Accept Internship ---");
        System.out.println("--- Only successful internship can be accepted ---");
        displayMyApplications(student);

        if (student.getApplications().isEmpty()) {
            return;
        }
        System.out.println("Enter the Internship you wish to accept");
        int choice = InputUtil.getValidatedChoice(sc, 1, student.getApplications().size());

        if (choice == -1) {
            System.out.println("Returning to menu.");
            return;
        }
        Internship selectedIntern = (student.getApplications().get(choice - 1)).getInternship();
        Boolean result = student.acceptInternship(selectedIntern);
        if (result){
            System.out.println("Internship Accepted Successfully.");
        }
        else{
            System.out.println("Internship Acceptance Failed");
        }

    }

    public void displayWithdrawApplicationForm(Scanner sc, Student student, StudentService studentService, Repository repo) {
        System.out.println("--- Withdraw Application ---");
        displayMyApplications(student);
        
        if (student.getApplications().isEmpty()) {
            return;
        }

        System.out.println("Enter the application number you wish to withdraw:");
        int choice = InputUtil.getValidatedChoice(sc, 1, student.getApplications().size());

        if (choice == -1) {
            System.out.println("Returning to menu.");
            return;
        }

        InternshipApplication selectedApp = student.getApplications().get(choice - 1);
        
        String result = studentService.requestWithdrawal(selectedApp, repo);
        System.out.println(result);
    }
}