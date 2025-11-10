package src;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
import java.util.stream.Collectors;

public class repository {
    private ArrayList<CCStaff> staff = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<CR> companyReps = new ArrayList<>();
    private ArrayList<CR> pendingCompanyReps = new ArrayList<>();
    private ArrayList<Internship> pendingInternships = new ArrayList<>();
    private ArrayList<Internship> internships = new ArrayList<>();
    private ArrayList<InternshipApplication> withdrawals = new ArrayList<>();

    public ArrayList<CCStaff> getStaff() {return staff;}
    public ArrayList<Student> getStudents() {return students;}
    public ArrayList<CR> getPendingCompanyReps() {return pendingCompanyReps;}
    public ArrayList<CR> getCompanyReps() {return companyReps;}
    public ArrayList<Internship> getPendingInternships() {return pendingInternships;}
    public ArrayList<Internship> getInternships() {return internships;}
    public ArrayList<InternshipApplication> getWithdrawals() {return withdrawals;}

    public ArrayList<CCStaff> setStaff() {return staff;}
    public ArrayList<Student> setStudents() {return students;}

    public ArrayList<ArrayList<String>> openFile(String filePath){
        ArrayList<ArrayList<String>> data = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(","); // Split by comma
                data.add(values != null ? new ArrayList<String>(java.util.Arrays.asList(values)) : new ArrayList<String>());
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filePath);
        }
        return data;
    }
    public ArrayList<CCStaff> loadCCStaff(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
            isFirstLine = false;
            continue;
            }
            try {
            CCStaff newStaff = new CCStaff(row.get(0), row.get(1), "password", row.get(3));
            staff.add(newStaff);
            } catch (IllegalArgumentException e){
                System.err.println("Error creating staff with ID " + row.get(0) + ": " + e.getMessage());
            }
        }
        return staff;
    }
    
    public void viewInternships(repository repo, UserPreferences prefs){
        ArrayList<Internship> filteredInternships = new ArrayList<>();
        for (int i = 0; i < internships.size(); i++){
            Internship internship = internships.get(i);
            if (prefs.passesFilters(internship)){
                filteredInternships.add(internship);
            }
        }
        Comparator<Internship> comparator = prefs.getComparator();
        for (int i = 0; i < filteredInternships.size(); i++){
            ;
        }
    }

    public ArrayList<Student> loadStudents(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
            isFirstLine = false;
            continue;
            }
            try {
                Student newStudent = new Student(row.get(0), row.get(1), "password", Integer.parseInt(row.get(3)), row.get(2));
                students.add(newStudent); 
            } catch (IllegalArgumentException e){
                System.err.println("Error creating student with ID " + row.get(0) + ": " + e.getMessage());
            }
        }
        return students;
    }
}
