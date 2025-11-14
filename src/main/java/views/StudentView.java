package views;

import models2.Student;
import models2.Internship;
import models2.InternshipApplication;
import java.util.ArrayList;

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
        for (int i = 0; i < filteredInternships.size(); i++) {
            Internship internship = filteredInternships.get(i);
            System.out.println(i + 1 + ". Title: " + internship.getTitle() +
                    " Company: " + internship.getCompanyName() +
                    " Level: " + internship.getLevel() + 
                    " Slots: " + internship.getSlots() +
                    " Opening Date: " + internship.getOpenDate() + 
                    " Closing Date: " + internship.getCloseDate());
        }
        System.out.println();
    }
}