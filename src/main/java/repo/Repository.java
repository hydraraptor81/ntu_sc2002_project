package repo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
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

    /** 
     * @return ArrayList<User>
     */
    public ArrayList<User> getUsers() {
        return users;
    }

    /** 
     * @return ArrayList<Student>
     */
    public ArrayList<Student> getStudents() {
        return users.stream()
                .filter(user -> user instanceof Student)
                .map(user -> (Student) user)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    /** 
     * @return ArrayList<CCStaff>
     */
    public ArrayList<CCStaff> getStaff() {
        return users.stream()
                .filter(user -> user instanceof CCStaff)
                .map(user -> (CCStaff) user)
                .collect(Collectors.toCollection(ArrayList::new));
    }

    /** 
     * @return ArrayList<CR>
     */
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

    /** 
     * @param filePath
     * @return ArrayList<ArrayList<String>>
     */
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

    /** 
     * @param filePath
     */
    public void loadCCStaff(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            String password;
            try {
                password = row.get(5);
            }
            catch (Exception e){
                password = "password";
            }
            try {
                CCStaff newStaff = new CCStaff(row.get(0), row.get(1),
                        row.get(2), row.get(3),row.get(4), password);
                users.add(newStaff);
            } catch (IllegalArgumentException | IndexOutOfBoundsException e){
                System.err.println("Error creating staff with ID " +
                        row.get(0) + ": " + e.getMessage());
            }
        }
    }

    /** 
     * @param filePath
     */
    public void loadStudents(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            String password;
            try {
                password = row.get(5);
            }
            catch (Exception e){
                password = "password";
            }
            try {
                Student newStudent = new Student(row.get(0), row.get(1),
                        row.get(2), Integer.parseInt(row.get(3)),
                        row.get(4),password);
                users.add(newStudent);
            } catch (IllegalArgumentException | IndexOutOfBoundsException e){
                System.err.println("Error creating student with ID "
                        + row.get(0) + ": " + e.getMessage());
            }
        }
    }

    /** 
     * @param filePath
     */
    public void loadCR(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            String password;
            boolean status = row.get(6).equalsIgnoreCase("true") ? true : false;
            try {
                password = row.get(7);
            }
            catch (Exception e){
                password = "password";
            }
            try {
                CR cr = new CR(row.get(0), row.get(1),
                        row.get(2),row.get(3), row.get(4),true,  password);
                if (status){
                users.add(cr);
                }
                else{
                pendingCompanyReps.add(cr);
                }
            } catch (IllegalArgumentException | IndexOutOfBoundsException e){
                System.err.println("Error creating student with ID "
                        + row.get(0) + ": " + e.getMessage());
            }
        }
    }

    /** 
     * @param studentsPath
     * @param staffPath
     * @param crPath
     */
    public void saveData(String studentsPath, String staffPath, String crPath) {
        saveToFile(studentsPath, Student.class,
        "StudentID,Name,Major,Year,Email,Password");
        saveToFile(staffPath, CCStaff.class,
        "StaffID,Name,Role,Department,Email,Password");
        saveToFile(crPath, CR.class,
        "CompanyRepID,Name,CompanyName,Department,Position,Email,Status,Password");
    }

    /** 
     * @param filePath
     * @param type
     * @param header
     */
    private <T extends User & ISaveable> void saveToFile(String filePath,
    Class<T> type, String header) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println(header);

            for (User user : this.users) {
                if (type.isInstance(user)) {
                    writer.println(((ISaveable) user).toCsvString());
                }
            }
            if (type == CR.class){
                for (CR rep : pendingCompanyReps){
                    writer.println(((ISaveable) rep).toCsvString());
                }
            }
        } catch (IOException e) {
            System.err.println("Error saving file to " + filePath +
            ": " + e.getMessage());
        }
    }
}
