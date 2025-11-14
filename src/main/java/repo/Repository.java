package repo;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;
import models2.*; 

public class Repository {
    
    private ArrayList<User> users = new ArrayList<>(); 
    private ArrayList<CR> pendingCompanyReps = new ArrayList<>();
    private ArrayList<Internship> pendingInternships = new ArrayList<>();
    private ArrayList<Internship> internships = new ArrayList<>();
    private ArrayList<InternshipApplication> withdrawals = new ArrayList<>();

    public ArrayList<User> getUsers() {
        return users;
    }

    public ArrayList<Student> getStudents() {
        return users.stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<CCStaff> getStaff() {
        return users.stream()
                .filter(user -> user instanceof CCStaff)
                .map(user -> (CCStaff) user)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public ArrayList<CR> getCompanyReps() {
        return users.stream()
                .filter(user -> user instanceof CR)
                .map(user -> (CR) user)
                .collect(Collectors.toCollection(ArrayList::new));
    }
    
    public ArrayList<CR> getPendingCompanyReps() { return pendingCompanyReps; }
    public ArrayList<Internship> getPendingInternships() { return pendingInternships; }
    public ArrayList<Internship> getInternships() { return internships; }
    public ArrayList<InternshipApplication> getWithdrawals() { return withdrawals; }

    public ArrayList<ArrayList<String>> openFile(String filePath){
        ArrayList<ArrayList<String>> data = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(",");
                data.add(values != null ?
                        new ArrayList<String>(java.util.Arrays.asList(values)) :
                        new ArrayList<String>());
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found: " + filePath);
        }
        return data;
    }

    public void loadCCStaff(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            try {
                CCStaff newStaff = new CCStaff(row.get(0), row.get(1),
                        "password", row.get(3));
                users.add(newStaff); 
            } catch (IllegalArgumentException | IndexOutOfBoundsException e){
                System.err.println("Error creating staff with ID " +
                        row.get(0) + ": " + e.getMessage());
            }
        }
    }

    public void loadStudents(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            try {
                Student newStudent = new Student(row.get(0), row.get(1),
                        "password", Integer.parseInt(row.get(3)), row.get(2));
                users.add(newStudent); 
            } catch (IllegalArgumentException | IndexOutOfBoundsException e){
                System.err.println("Error creating student with ID "
                        + row.get(0) + ": " + e.getMessage());
            }
        }
    }
}