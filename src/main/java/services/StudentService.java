package services;

import models2.Internship;
import models2.UserPreferences;
import repo.Repository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class StudentService {

    public ArrayList<Internship> getFilteredInternships(Repository repo, UserPreferences prefs) {
        
        ArrayList<Internship> internships = repo.getInternships();
        ArrayList<Internship> filteredInternships = new ArrayList<>();

        for (Internship internship : internships) {
            if (prefs.passesFilters(internship) && internship.isVisible()) {
                filteredInternships.add(internship);
            }
        }

        Comparator<Internship> sortBy = prefs.getComparator();
        ArrayList<Internship> sortedList = filteredInternships.stream()
                .sorted(prefs.isAscending() ? sortBy : sortBy.reversed())
                .collect(Collectors.toCollection(ArrayList::new));

        return sortedList;
    }
}