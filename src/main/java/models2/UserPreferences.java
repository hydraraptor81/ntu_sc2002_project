package models2;

import java.time.LocalDate;
import java.util.Comparator;

public class UserPreferences {
    private String majorFilter = null;
    private InternshipLevel levelFilter = null;
    private Status statusFilter = null;
    private LocalDate closingDateFrom = null;
    private LocalDate closingDateTo = null;
    private LocalDate startDateFrom = null;
    private LocalDate startDateTo = null;
    private LocalDate endDateFrom = null;
    private LocalDate endDateTo = null;
    private String companyNameFilter = null;
    private SortBy sortBy;
    private boolean ascending = true;

    public void setDefault() {
        majorFilter = null;
        levelFilter = null;
        statusFilter = null;
        closingDateFrom = null;
        closingDateTo = null;
        startDateFrom = null;
        startDateTo = null;
        endDateFrom = null;
        endDateTo = null;
        companyNameFilter = null;
        sortBy = SortBy.TITLE;
        ascending = true;
    }

    /** 
     * @param internship
     * @return boolean
     */
    public boolean passesFilters(Internship internship) {
        if (internship == null) {
            return false;
        }

        if (majorFilter != null && !majorFilter.isEmpty()) {
            if (internship.getPreferredMajor() == null ||
                    !internship.getPreferredMajor()
                    .equalsIgnoreCase(majorFilter)) {
                return false;
            }
        }

        if (levelFilter != null) {
            if (internship.getLevel() == null ||
                    !(internship.getLevel() == (levelFilter))) {
                return false;
            }
        }

        if (statusFilter != null) {
            if (internship.getStatus() == null ||
                    !(internship.getStatus() == (statusFilter))) {
                return false;
            }
        }

        if (closingDateFrom != null) {
            if (internship.getCloseDate() == null ||
                    internship.getCloseDate().isBefore(closingDateFrom)) {
                return false;
            }
        }

        if (closingDateTo != null) {
            if (internship.getCloseDate() == null ||
                    internship.getCloseDate().isAfter(closingDateTo)) {
                return false;
            }
        }

        if (startDateFrom != null) {
            if (internship.getStartDate() == null ||
                    internship.getStartDate().isBefore(startDateFrom)) {
                return false;
            }
        }

        if (startDateTo != null) {
            if (internship.getStartDate() == null ||
                    internship.getStartDate().isAfter(startDateTo)) {
                return false;
            }
        }

        if (endDateFrom != null) {
            if (internship.getEndDate() == null ||
                    internship.getEndDate().isBefore(endDateFrom)) {
                return false;
            }
        }

        if (endDateTo != null) {
            if (internship.getEndDate() == null ||
                    internship.getEndDate().isAfter(endDateTo)) {
                return false;
            }
        }

        if (companyNameFilter != null &&
                !companyNameFilter.isEmpty()) {
            if (internship.getCompanyName() == null ||
                    !internship.getCompanyName()
                    .equalsIgnoreCase(companyNameFilter)) {
                return false;
            }
        }
        return true;
    }

    /** 
     * @return Comparator<Internship>
     */
    public Comparator<Internship> getComparator() {
        if (sortBy == null) {
            sortBy = SortBy.TITLE;
        }
        switch (sortBy) {
            case COMPANYNAME:
                return Comparator.comparing(i -> {
                    String comp = i.getCompanyName();
                    return comp == null ? "" : comp.toLowerCase();
                });
            case CLOSINGDATE:
                return Comparator.comparing(Internship::getCloseDate, (d1, d2) -> {
                    if (d1 == null && d2 == null) return 0;
                    if (d1 == null) return -1;
                    if (d2 == null) return 1;
                    return d1.compareTo(d2);
                });
            case OPENINGDATE:
                return Comparator.comparing(Internship::getOpenDate, (d1, d2) -> {
                    if (d1 == null && d2 == null) return 0;
                    if (d1 == null) return -1;
                    if (d2 == null) return 1;
                    return d1.compareTo(d2);
                });
            case LEVEL:
                return Comparator.comparing(Internship::getLevel);
            case TITLE:
            default:
                return Comparator.comparing(i -> {
                    String title = i.getTitle();
                    return title == null ? "" : title.toLowerCase();
                });
        }
    }

    public String getMajorFilter() { return majorFilter; }
    public void setMajorFilter(String majorFilter) { this.majorFilter = majorFilter; }
    public InternshipLevel getLevelFilter() { return levelFilter; }
    public void setLevelFilter(InternshipLevel levelFilter) { this.levelFilter = levelFilter; }
    public Status getStatusFilter() { return statusFilter; }
    public void setStatusFilter(Status statusFilter) { this.statusFilter = statusFilter; }
    public LocalDate getClosingDateFrom() { return closingDateFrom; }
    public void setClosingDateFrom(LocalDate closingDateFrom) { this.closingDateFrom = closingDateFrom; }
    public LocalDate getClosingDateTo() { return closingDateTo; }
    public void setClosingDateTo(LocalDate closingDateTo) { this.closingDateTo = closingDateTo; }
    public LocalDate getStartDateFrom() { return startDateFrom; }
    public void setStartDateFrom(LocalDate startDateFrom) { this.startDateFrom = startDateFrom; }
    public LocalDate getStartDateTo() { return startDateTo; }
    public void setStartDateTo(LocalDate startDateTo) { this.startDateTo = startDateTo; }
    public LocalDate getEndDateFrom() { return endDateFrom; }
    public void setEndDateFrom(LocalDate endDateFrom) { this.endDateFrom = endDateFrom; }
    public LocalDate getEndDateTo() { return endDateTo; }
    public void setEndDateTo(LocalDate endDateTo) { this.endDateTo = endDateTo; }
    public String getCompanyNameFilter() { return companyNameFilter; }
    public void setCompanyNameFilter(String companyNameFilter) { this.companyNameFilter = companyNameFilter; }
    public SortBy getSortBy() { return sortBy; }
    public void setSortBy(SortBy sortBy) { this.sortBy = sortBy; }
    public boolean isAscending() { return ascending; }
    public void setAscending(boolean ascending) { this.ascending = ascending; }
}
