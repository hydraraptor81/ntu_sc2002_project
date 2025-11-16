package services;

import models2.Internship;
import models2.InternshipApplication;
import models2.UserPreferences;
import repo.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class StudentService {

    public ArrayList<Internship> getFilteredInternships(Repository repo, UserPreferences prefs) {
        
        ArrayList<Internship> internships = repo.getInternships();
        ArrayList<Internship> filteredInternships = new ArrayList<>();

        for (Internship internship : internships) {
            if (prefs.passesFilters(internship) && internship.isVisible() && internship.getCloseDate().isAfter(LocalDate.now()) && internship.getOpenDate().isBefore(LocalDate.now())) {
                filteredInternships.add(internship);
            }
        }

        Comparator<Internship> sortBy = prefs.getComparator();
        ArrayList<Internship> sortedList = filteredInternships.stream()
                .sorted(prefs.isAscending() ? sortBy : sortBy.reversed())
                .collect(Collectors.toCollection(ArrayList::new));

        return sortedList;
    }

    public String requestWithdrawal(InternshipApplication application, Repository repo) {
        if (application.getWithdrawalRequested()) {
            return "A withdrawal has already been requested for this application.";
        }

        if (application.isWithdrawalApproved()) {
            return "This application has already been withdrawn and cannot be modified.";
        }

        application.requestWithdrawal();
        repo.getWithdrawals().add(application);

        return "Withdrawal request submitted successfully. A CC Staff will review it.";
    }
}