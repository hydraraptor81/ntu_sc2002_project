package src;

import java.util.List;

public class CCStaff extends User {
    private final String staffDepartment;

    public CCStaff(String userID, String name, String password, String staffDepartment) {
        super(userID, name, password);
        this.staffDepartment = staffDepartment;
    }

    public String getStaffDepartment() {
        return staffDepartment;
    }

    public String approveCompanyRep(CompanyRepresentative rep) {
        if (rep == null) {
            return "Invalid company representative";
        }

        if (!rep.isApproved()) {
            rep.setApproved(true);
            return "Company representative approved successfully";
        }

        return "Company representative was already approved";
    }

    public String approveInternshipOpportunity(Internship internship) {
        if (internship == null) {
            return "Invalid internship opportunity";
        }

        if (internship.getStatus().equalsIgnoreCase("Approved")) {
            return "Internship opportunity was already approved";
        }

        internship.setStatus("Approved");
        internship.setVisible(true);

        return "Internship opportunity approved successfully";
    }

    public String rejectInternshipOpportunity(Internship internship) {
        if (internship == null) {
            return "Invalid internship opportunity";
        }

        internship.setStatus("Rejected");
        internship.setVisible(false);

        return "Internship opportunity rejected";
    }

    public String approveWithdrawal(InternshipApplication application) {
        if (application == null) {
            return "Invalid application";
        }

        if (!application.getStatus().equalsIgnoreCase("Withdrawn")) {
            application.withdrawApplication();
            return "Withdrawal approved";
        }

        return "Application was already withdrawn";
    }

    public String rejectWithdrawal(InternshipApplication application) {
        if (application == null) {
            return "Invalid application";
        }
        
        return "Withdrawal request rejected";
    }

    public String generateReport(List<Internship> internships) {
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
