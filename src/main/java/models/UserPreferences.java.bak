package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import models2.InternshipLevel;
import models2.SortBy;
import models2.Status;
import repo.*;

public class UserPreferences {
    private String    majorFilter = null;
    private InternshipLevel    levelFilter = null;
    private Status    statusFilter = null;
    private LocalDate closingDateFrom= null;
    private LocalDate closingDateTo = null;
    private String    companyNameFilter = null;
    private SortBy    sortBy;
    private boolean   ascending = true;

    public void setDefault() {
        majorFilter       = null;
        levelFilter       = null;
        statusFilter      = null;
        closingDateFrom   = null;
        closingDateTo     = null;
        companyNameFilter = null;
        sortBy            = SortBy.TITLE;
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
               (levelFilter       != null)                            ||
               (statusFilter      != null)                            ||
               closingDateFrom    != null                             ||
               closingDateTo      != null                             ||
               (companyNameFilter != null && !companyNameFilter.isEmpty());
    }

    public boolean passesFilters(Internship internship) {
        if (internship == null) {
            return false;
        }

        if (majorFilter != null && !majorFilter.isEmpty()) {
            if (internship.getPreferredMajor() == null ||
            !internship.getPreferredMajor().equalsIgnoreCase(majorFilter)) {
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

        if (companyNameFilter != null &&
        !companyNameFilter.isEmpty()) {
            if (internship.getCompanyName() == null ||
            !internship.getCompanyName().equalsIgnoreCase(companyNameFilter)) {
                return false;
            }
        }
        return true;
    }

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
                    if (d1 == null && d2 == null)
                        return 0;

                    if (d1 == null)
                        return -1;

                    if (d2 == null)
                        return 1;

                    return d1.compareTo(d2);
                });

            case OPENINGDATE:
                return Comparator.comparing(Internship::getOpenDate, (d1, d2) -> {
                    if (d1 == null && d2 == null)
                        return 0;

                    if (d1 == null)
                        return -1;

                    if (d2 == null)
                        return 1;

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

    // Getters and setters
    public String getMajorFilter() {
        return majorFilter;
    }

    public void setMajorFilter(String majorFilter) {
        this.majorFilter = majorFilter;
    }

    public InternshipLevel getLevelFilter() {
        return levelFilter;
    }

    public void setLevelFilter(InternshipLevel levelFilter) {
        this.levelFilter = levelFilter;
    }

    public Status getStatusFilter() {
        return statusFilter;
    }

    public void setStatusFilter(Status statusFilter) {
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

    public SortBy getSortBy() {
        return sortBy;
    }

    public void setSortBy(SortBy sortBy) {
        this.sortBy = sortBy;
    }

    public boolean isAscending() {
        return ascending;
    }

    public void setAscending(boolean ascending) {
        this.ascending = ascending;
    }
}
