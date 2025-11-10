package src;

import java.time.LocalDate;


public class InternshipApplication {
    private Student student;
    private Internship internship;
    private String status = "Pending";  // "Pending", "Successful", "Unsuccessful","Accepted", "Rejected", "Withdrawn"
    private LocalDate applicationDate;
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
    public String getStatus() { return status; }
    public LocalDate getApplicationDate() { return applicationDate; }
    public boolean getWithdrawalRequested() { return withdrawalRequested; }

    public void setStatus(String status) { this.status = status; }
    public void setWithdrawalRequested(boolean withdrawalRequested) { this.withdrawalRequested = withdrawalRequested; }

    // ======= Functional Methods =======
    public void requestWithdrawal() {
        setWithdrawalRequested(true);
    }
    public void approveWithdrawal() {
        this.withdrawalApproved = true;
        this.status = "Withdrawn";
        
        for (int i = 0;i<internship.getApplications().size();i++ ){
            InternshipApplication application = internship.getApplications().get(i);
            if (application.getStudent().UserID == student.UserID){
                internship.getApplications().remove(i);
                return;
            }
        }
        for (int i = 0;i<internship.getPending().size();i++ ){
            InternshipApplication application = internship.getPending().get(i);
            if (application.getStudent().UserID == student.UserID){
                internship.getPending().remove(i);
                internship.changeSlots(internship.getSlots()+1);
                return;
            }
        }
        for (int i = 0;i<internship.getPending().size();i++ ){
            InternshipApplication application = internship.getAccepted().get(i);
            if (application.getStudent().UserID == student.UserID){
                internship.getAccepted().remove(i);
                internship.changeSlots(internship.getSlots()+1);
                return;
            }
        }
    }
    public void rejectWithdrawal() {
        this.withdrawalRequested = false;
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
