package models;

import java.time.LocalDate;

import models2.ApplicationStatus;
import models2.Status;
import repo.*;

public class InternshipApplication {
    private Student student;
    private Internship internship;
    private LocalDate applicationDate;
    private ApplicationStatus applicationStatus = ApplicationStatus.PENDING;
    private boolean withdrawalRequested = false;
    private boolean withdrawalApproved = false;

    public InternshipApplication(Student student, Internship internship) {
        this.student = student;
        this.internship = internship;
        this.applicationDate = LocalDate.now();
    }

    // ======= Getters and Setters =======
    public Student getStudent() { return student; }
    public Internship getInternship() { return internship; }
    public ApplicationStatus getApplicationStatus() { return applicationStatus; }
    public LocalDate getApplicationDate() { return applicationDate; }
    public boolean getWithdrawalRequested() { return withdrawalRequested; }
    public boolean isWithdrawalApproved() { return withdrawalApproved; }
    public void setApplicationStatus(ApplicationStatus status){
        this.applicationStatus = status;
    }
    public void setWithdrawalRequested(boolean withdrawalRequested){
        this.withdrawalRequested = withdrawalRequested;
    }

    // ======= Functional Methods =======
    public void requestWithdrawal() {
        setWithdrawalRequested(true);
    }
    public void approveWithdrawal() {
        this.withdrawalApproved = true;
        if (applicationStatus == ApplicationStatus.PENDING) {
            internship.getPending().remove(this);
        } else if (applicationStatus == ApplicationStatus.ACCEPTED) {
            internship.getAccepted().remove(this);
            internship.changeSlots(internship.getSlots() + 1);
            if (internship.getStatus() == Status.FILLED){
                internship.setStatus(Status.APPROVED);
            }
        }
        internship.getApplications().remove(this);
        student.getApplications().remove(this);
        if (student.getAcceptedInternship() != null &&
        student.getAcceptedInternship().equals(internship)){
            student.setAcceptedInternship(null);
        }
        System.out.println("Withdrawal approved");

    }
    public void rejectWithdrawal() {
        this.withdrawalRequested = false;
    }
    @Override
    public String toString() {
        return "Application{" +
                "student=" + student.getName() +
                ", internship=" + internship.getTitle() +
                ", status='" + applicationStatus + '\'' +
                ", date=" + applicationDate +
                '}';
    }
}
