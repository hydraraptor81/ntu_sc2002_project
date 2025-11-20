package services;

import models2.*;
import repo.Repository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Collectors;

public class CCStaffService {

    /** 
     * @param rep
     * @param repo
     * @return String
     */
    public String approveCompanyRep(CR rep, Repository repo) {
        if (rep == null) {
            return "Invalid company representative";
        }
        if (repo.getPendingCompanyReps().contains(rep)) {
            rep.setApproved(true);
            repo.getPendingCompanyReps().remove(rep);
            repo.getUsers().add(rep);
            return "Company representative approved successfully";
        }
        return "Company representative was not in the pending list " +
        "or was already approved";
    }

    /** 
     * @param internship
     * @param repo
     * @return String
     */
    public String approveInternshipOpportunity(Internship internship,
    Repository repo) {
        if (internship == null) {
            return "invalid internship opportunity";
        }
        if (repo.getPendingInternships().contains(internship)) {
            internship.setStatus(Status.APPROVED);
            internship.setVisible(true);
            repo.getPendingInternships().remove(internship);
            repo.getInternships().add(internship);
            return "Internship opportunity approved successfully";
        }
        return "Internship opportunity was not in the pending list " +
        "or was already approved";
    }

    /** 
     * @param internship
     * @param repo
     * @return String
     */
    public String rejectInternshipOpportunity(Internship internship,
    Repository repo) {
        if (internship == null) {
            return "Invalid internship opportunity";
        }
        if (repo.getPendingInternships().contains(internship)) {
            internship.setStatus(Status.REJECTED);
            internship.setVisible(false);
            repo.getPendingInternships().remove(internship);
            return "Internship opportunity rejected";
        }
        return "Internship opportunity was not in the pending list";
    }

    /** 
     * @param application
     * @param repo
     * @return String
     */
    public String approveWithdrawal(InternshipApplication application,
    Repository repo) {
        if (application == null) {
            return "Invalid application";
        }
        if (repo.getWithdrawals().contains(application)) {
            if (!application.getWithdrawalRequested()) {
                return "No withdrawal request found for this application.";
            }
            application.approveWithdrawal();
            repo.getWithdrawals().remove(application);
            return "Withdrawal approved";
        }
        return "Application was not in the pending withdrawal list";
    }

    /** 
     * @param application
     * @param repo
     * @return String
     */
    public String rejectWithdrawal(InternshipApplication application,
    Repository repo) {
        if (application == null) {
            return "Invalid application";
        }
        if (repo.getWithdrawals().contains(application)) {
            application.rejectWithdrawal();
            repo.getWithdrawals().remove(application);
            return "Withdrawal request rejected";
        }
        return "Application was not in the pending withdrawal list";
    }

    /** 
     * @param repo
     * @param prefs
     * @return ArrayList<Internship>
     */
    public ArrayList<Internship> getFilteredInternships(Repository repo,
    UserPreferences prefs) {
        ArrayList<Internship> allInternships = new ArrayList<>();
        allInternships.addAll(repo.getInternships());
        allInternships.addAll(repo.getPendingInternships());

        ArrayList<Internship> filteredInternships = new ArrayList<>();
        for (Internship internship : allInternships) {
            if (prefs.passesFilters(internship)) {
                filteredInternships.add(internship);
            }
        }

        Comparator<Internship> SortBy = prefs.getComparator();
        return filteredInternships.stream()
                .sorted(prefs.isAscending() ? SortBy : SortBy.reversed())
                .collect(Collectors.toCollection(ArrayList::new));
    }

    /** 
     * @param internships
     * @return String
     */
    public String generateReport(ArrayList<Internship> internships) {
        if (internships == null || internships.isEmpty()) {
            return "No internships to report.";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Internship Report:\n");
        for (Internship i : internships) {
            sb.append(i.toString()).append(System.lineSeparator());
        }
        return sb.toString();
    }
}
