package views;

import models2.Student;
import models2.ApplicationStatus;
import models2.Internship;
import models2.InternshipApplication;
import repo.Repository;
import services.StudentService;
import utils.InputUtil;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentView {

    /** 
     * @param student
     */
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

    /** 
     * @param student
     */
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

    /** 
     * @param filteredInternships
     */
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

    /** 
     * @param sc
     * @param student
     * @param studentService
     * @param repo
     */
    public void displayApplyForInternshipForm(Scanner sc, Student student,
    StudentService studentService, Repository repo) {
        System.out.println("--- Apply for Internship ---");
        ArrayList<Internship> internships = studentService
        .getFilteredInternships(repo, student.getPrefs());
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
        String result = studentService.applyForInternship(student,selectedInternship);
        System.out.println(result);
    }

    /** 
     * @param sc
     * @param student
     * @param studentService
     * @param repo
     */
    public void displayWithdrawApplicationForm(Scanner sc, Student student,
                            StudentService studentService, Repository repo) {
        System.out.println("--- Withdraw Application ---");
        displayMyApplications(student);

        if (student.getApplications().isEmpty()) {
            return;
        }

        System.out.println("Enter the application " +
                            "number you wish to withdraw:");
        int choice = InputUtil.getValidatedChoice(sc, 1,
        student.getApplications().size());

        if (choice == -1) {
            System.out.println("Returning to menu.");
            return;
        }

        InternshipApplication selectedApp = student.getApplications().get(choice - 1);

        String result = studentService.requestWithdrawal(selectedApp, repo);
        System.out.println(result);
    }

    /** 
     * @param sc
     * @param student
     * @param studentService
     */
    public void displayAcceptInternshipForm(Scanner sc, Student student,
                                        StudentService studentService) {
        System.out.println("--- Accept Internship Offer ---");
        displayMyApplications(student);

        if (student.getApplications().isEmpty()) {
            System.out.println("You have no applications to accept.");
            return;
        }

        System.out.println("Enter the application number to accept:");
        int choice = InputUtil.getValidatedChoice(sc, 1,
                                        student.getApplications().size());
        if (choice == -1) return;

        InternshipApplication appToAccept = student.getApplications()
        .get(choice - 1);

        if (appToAccept.getApplicationStatus() != ApplicationStatus.SUCCESSFUL) {
            System.out.println("You can only accept applications " +
                                "with a 'SUCCESSFUL' status.");
            return;
        }

        boolean result = studentService
        .acceptInternship(student,appToAccept.getInternship());
        if (result) {
            System.out.println("Internship accepted successfully. " +
            "All other applications have been withdrawn.");
        } else {
            System.out.println("Acceptance failed. " +
            "You may have already accepted another offer.");
        }
    }
}
