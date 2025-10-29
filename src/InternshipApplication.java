package src;

import java.time.LocalDate;


public class InternshipApplication {
    private Student student;
    private Internship internship;
    private String status;  // "Pending", "Successful", "Unsuccessful", "Withdrawn"
    private LocalDate applicationDate;

    public InternshipApplication(Student student, Internship internship) {
        this.student = student;
        this.internship = internship;
        this.status = "Pending";
        this.applicationDate = LocalDate.now();
    }

    // ======= Getters and Setters =======
    public Student getStudent() { return student; }
    public Internship getInternship() { return internship; }
    public String getStatus() { return status; }
    public LocalDate getApplicationDate() { return applicationDate; }

    public void setStatus(String status) { this.status = status; }

    // ======= Functional Methods =======
    public void approveApplication() {
        if (internship.hasAvailableSlot()) {
            this.status = "Successful";
            internship.updateFilledStatus();
        } else {
            this.status = "Unsuccessful";
        }
    }

    public void rejectApplication() {
        this.status = "Unsuccessful";
    }

    public void withdrawApplication() {
        this.status = "Withdrawn";
    }

    @Override
    public String toString() {
        return "Application{" +
                "student=" + student.getName() +
                ", internship=" + internship.getTitle() +
                ", status='" + status + '\'' +
                ", date=" + applicationDate +
                '}';
    }
}
