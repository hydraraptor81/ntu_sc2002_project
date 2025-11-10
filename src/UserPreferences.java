package src;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class UserPreferences {
    private String    majorFilter;
    private String    levelFilter;
    private String    statusFilter;
    private LocalDate closingDateFrom;
    private LocalDate closingDateTo;
    private String    companyNameFilter;
    private String    sortBy = "title";
    private boolean   ascending = true;

    public void setDefault() {
        majorFilter       = null;
        levelFilter       = null;
        statusFilter      = null;
        closingDateFrom   = null;
        closingDateTo     = null;
        companyNameFilter = null;
        sortBy            = "title";
        ascending         = true;
    }

    public List<Internship> applyTo(List<Internship> all) {
        if (all == null) {
            return new ArrayList<>();
        }

        Comparator<Internship> comparator = getComparator();

        return all.stream()
                .filter(this::passesFilters)
                .sorted(ascending ? comparator : comparator.reversed())
                .collect(java.util.stream.Collectors.toList());
    }

    public boolean hasFilters() {
        return (majorFilter       != null && !majorFilter.isEmpty())  ||
               (levelFilter       != null && !levelFilter.isEmpty())  ||
               (statusFilter      != null && !statusFilter.isEmpty()) ||
               closingDateFrom    != null                             ||
               closingDateTo      != null                             ||
               (companyNameFilter != null && !companyNameFilter.isEmpty());
    }

    private boolean passesFilters(Internship internship) {
        if (internship == null) {
            return false;
        }

        if (majorFilter != null && !majorFilter.isEmpty()) {
            if (internship.getPreferredMajor() == null || !internship.getPreferredMajor().equalsIgnoreCase(majorFilter)) {
                return false;
            }
        }

        if (levelFilter != null && !levelFilter.isEmpty()) {
            if (internship.getLevel() == null || !internship.getLevel().name().equalsIgnoreCase(levelFilter)) {
                return false;
            }
        }

        if (statusFilter != null && !statusFilter.isEmpty()) {
            if (internship.getStatus() == null || !internship.getStatus().name().equalsIgnoreCase(statusFilter)) {
                return false;
            }
        }

        if (closingDateFrom != null) {
            if (internship.getCloseDate() == null || internship.getCloseDate().isBefore(closingDateFrom)) {
                return false;
            }
        }

        if (closingDateTo != null) {
            if (internship.getCloseDate() == null || internship.getCloseDate().isAfter(closingDateTo)) {
                return false;
            }
        }

        if (companyNameFilter != null && !companyNameFilter.isEmpty()) {
            if (internship.getCompanyName() == null || !internship.getCompanyName().equalsIgnoreCase(companyNameFilter)) {
                return false;
            }
        }
        return true;
    }

    private Comparator<Internship> getComparator() {
        if (sortBy == null) {
            sortBy = "title";
        }
        switch (sortBy.toLowerCase()) {
            case "company":
            case "companyname":
                return Comparator.comparing(i -> {
                    String comp = i.getCompanyName();
                    return comp == null ? "" : comp.toLowerCase();
                });

            case "closingdate":
                return Comparator.comparing(Internship::getCloseDate, (d1, d2) -> {
                    if (d1 == null && d2 == null)
                        return 0;

                    if (d1 == null)
                        return -1;

                    if (d2 == null)
                        return 1;

                    return d1.compareTo(d2);
                });

            case "openingdate":
                return Comparator.comparing(Internship::getOpenDate, (d1, d2) -> {
                    if (d1 == null && d2 == null)
                        return 0;

                    if (d1 == null)
                        return -1;

                    if (d2 == null)
                        return 1;

                    return d1.compareTo(d2);
                });

            case "level":
                return Comparator.comparing(i -> {
                    String level = i.getLevel().name();
                    return level == null ? "" : level.toLowerCase();
                });

            case "title":
            default:
                return Comparator.comparing(i -> {
                    String title = i.getTitle();
                    return title == null ? "" : title.toLowerCase();
                });
        }
    }

    // Getters and setters
    public String getMajorFilter() {
        return majorFilter;
    }

    public void setMajorFilter(String majorFilter) {
        this.majorFilter = majorFilter;
    }

    public String getLevelFilter() {
        return levelFilter;
    }

    public void setLevelFilter(String levelFilter) {
        this.levelFilter = levelFilter;
    }

    public String getStatusFilter() {
        return statusFilter;
    }

    public void setStatusFilter(String statusFilter) {
        this.statusFilter = statusFilter;
    }

    public LocalDate getClosingDateFrom() {
        return closingDateFrom;
    }

    public void setClosingDateFrom(LocalDate closingDateFrom) {
        this.closingDateFrom = closingDateFrom;
    }

    public LocalDate getClosingDateTo() {
        return closingDateTo;
    }

    public void setClosingDateTo(LocalDate closingDateTo) {
        this.closingDateTo = closingDateTo;
    }

    public String getCompanyNameFilter() {
        return companyNameFilter;
    }

    public void setCompanyNameFilter(String companyNameFilter) {
        this.companyNameFilter = companyNameFilter;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public boolean isAscending() {
        return ascending;
    }

    public void setAscending(boolean ascending) {
        this.ascending = ascending;
    }
}
