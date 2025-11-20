package services;

import models2.*;
import repo.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class StudentService {

    /** 
     * @param repo
     * @param prefs
     * @return ArrayList<Internship>
     */
    public ArrayList<Internship> getFilteredInternships(Repository repo,
    UserPreferences prefs) {

        ArrayList<Internship> internships = repo.getInternships();
        ArrayList<Internship> filteredInternships = new ArrayList<>();

        for (Internship internship : internships) {
            if (prefs.passesFilters(internship) && internship.isVisible() &&
            internship.getCloseDate().isAfter(LocalDate.now()) &&
            internship.getOpenDate().isBefore(LocalDate.now())) {
                filteredInternships.add(internship);
            }
        }

        Comparator<Internship> sortBy = prefs.getComparator();
        ArrayList<Internship> sortedList = filteredInternships.stream()
                .sorted(prefs.isAscending() ? sortBy : sortBy.reversed())
                .collect(Collectors.toCollection(ArrayList::new));

        return sortedList;
    }

    /** 
     * @param application
     * @param repo
     * @return String
     */
    public String requestWithdrawal(InternshipApplication application,
    Repository repo) {
        if (application.getWithdrawalRequested()) {
            return "A withdrawal has already been requested " +
            "for this application.";
        }

        if (application.isWithdrawalApproved()) {
            return "This application has already been withdrawn " +
            "and cannot be modified.";
        }

        application.requestWithdrawal();
        repo.getWithdrawals().add(application);

        return "Withdrawal request submitted successfully. " +
        "A CC Staff will review it.";
    }

    /** 
     * @param student
     * @param internship
     * @return String
     */
    public String applyForInternship(Student student, Internship internship) {
        if (student.getApplications().size() >= 3) {
            return "You have reached the cap of 3 internship applications. " +
                    "You are not allowed to apply for more internships.";
        }
        if (student.getYearOfStudy() < 3 &&
        internship.getLevel() != InternshipLevel.BASIC) {
            return "You are not eligible for this internship, only " +
                    "basic internships are allowed for year 1 and 2s.";
        }
        if (internship.getPreferredMajor() != null &&
                !internship.getPreferredMajor()
                .equalsIgnoreCase(student.getMajor())) {
            return "You are not eligible for this internship; " +
                    "not preferred major";
        }
        if (student.getAcceptedInternship() != null) {
            return "You have already accepted an internship.";
        }
        for (InternshipApplication app : student.getApplications()) {
            if (app.getInternship().equals(internship)) {
                return "You have already applied for this internship, " +
                        "so unable to apply again.";
            }
        }
        if (internship.isOpenForApplications()) {
            InternshipApplication application = new InternshipApplication(student,
                    internship);
            student.getApplications().add(application);
            internship.addApplication(application);
            return "Application Submitted Successfully";
        } else {
            return "Application failed";
        }
    }

    /** 
     * @param student
     * @param internship
     * @return boolean
     */
    public boolean acceptInternship(Student student,Internship internship) {
        Internship acceptedInternship = student.getAcceptedInternship();
        ArrayList<InternshipApplication> applications = student.getApplications();
        if (acceptedInternship != null) {
            return false;
        }
        int index = -1;
        for (int i = 0; i < applications.size(); i++) {
            InternshipApplication app = applications.get(i);
            if (app.getInternship().equals(internship)) {
                index = i;
                if (app.getApplicationStatus() != ApplicationStatus.SUCCESSFUL) {
                    return false;
                }
                break;
            }
        }
        if (index != -1) {
            for (int j = 0; j < applications.size(); j++) {
                InternshipApplication application = applications.get(j);
                if (j != index) {
                    application.getInternship().reject(application.getStudent().getUserID());
                    if (application.getApplicationStatus() == ApplicationStatus.SUCCESSFUL){
                        application.getInternship().rejectPending(application.getStudent().getUserID());
                    }
                    else{
                        application.getInternship().reject(application.getStudent().getUserID());
                    }
                    application.setApplicationStatus(ApplicationStatus.UNSUCCESSFUL);
                } else {
                    application.setApplicationStatus(ApplicationStatus.ACCEPTED);
                    application.getInternship().accept(student.getUserID());
                    acceptedInternship = application.getInternship();
                }
            }
            return true;
        }
        return false;
    }


}
