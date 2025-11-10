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
<<<<<<< HEAD
            if (isFirstLine) {
            isFirstLine = false;
            continue;
            }
=======
            try {
            System.out.println(row.get(0) +" "+ row.get(1)+ " password "+ row.get(3));
>>>>>>> 8f1b3668395bb198db1460ea2597efc990fb4b6a
            CCStaff newStaff = new CCStaff(row.get(0), row.get(1), "password", row.get(3));
            staff.add(newStaff);
            } catch (IllegalArgumentException e){
                System.err.println("Error creating staff with ID " + row.get(0) + ": " + e.getMessage());
            }
        }
        return staff;
    }

    public void viewInternships(){
        for (int i = 0; i < internships.size(); i++){
            Internship internship = internships.get(i);
        }
    }

    public ArrayList<Student> loadStudents(String filePath){
        ArrayList<ArrayList<String>> data = openFile(filePath);
<<<<<<< HEAD
        boolean isFirstLine = true;
        for (ArrayList<String> row : data){
            if (isFirstLine) {
            isFirstLine = false;
            continue;
            }
            Student newStudent = new Student(row.get(0), row.get(1), "password", Integer.parseInt(row.get(3)), row.get(2));
            students.add(newStudent);
=======
        if (!data.isEmpty() && data.get(0).get(0).equalsIgnoreCase("UserID")){
            data.remove(0); // Remove header row if present
        }
        for (ArrayList<String> row : data){
            try {
                System.out.println(row.get(0) +" "+ row.get(1) + " password " + Integer.parseInt(row.get(3)) + " "+ row.get(2));
                Student newStudent = new Student(row.get(0), row.get(1), "password", Integer.parseInt(row.get(3)), row.get(2));
                students.add(newStudent); 
            } catch (IllegalArgumentException e){
                System.err.println("Error creating student with ID " + row.get(0) + ": " + e.getMessage());
            }
>>>>>>> 8f1b3668395bb198db1460ea2597efc990fb4b6a
        }
        return students;
    }
    public ArrayList<Internship> sortDefault(ArrayList<Internship> unsorted){
        ArrayList<Internship> sorted = unsorted.stream().sorted().collect(java.util.stream.Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> sortBySlots(ArrayList<Internship> unsorted){
        ArrayList<Internship> sorted = unsorted.stream().sorted(Comparator.comparing(Internship::getSlots)).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> sortByOpeningDate(ArrayList<Internship> unsorted){
        ArrayList<Internship> sorted = unsorted.stream().sorted(Comparator.comparing(Internship::getOpenDate)).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> sortByClosingDate(ArrayList<Internship> unsorted){
        ArrayList<Internship> sorted = unsorted.stream().sorted(Comparator.comparing(Internship::getCloseDate)).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> sortByCompanyName(ArrayList<Internship> unsorted){
        ArrayList<Internship> sorted = unsorted.stream().sorted(Comparator.comparing(Internship::getCompanyName)).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> sortByLevel(ArrayList<Internship> unsorted){
        ArrayList<Internship> sorted = unsorted.stream().sorted(Comparator.comparing(Internship::getLevel)).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> sortByCompanyName(ArrayList<Internship> unsorted, String major){
        ArrayList<Internship> sorted = unsorted.stream().sorted(Comparator.comparing(Internship::getCompanyName)).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> filterByPreferedMajors(ArrayList<Internship> unsorted, String major){
        ArrayList<Internship> sorted = unsorted.stream().filter(internship -> internship.getPreferredMajor().contains(major)).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
    public ArrayList<Internship> filterByVisibility(ArrayList<Internship> unsorted){
        ArrayList<Internship> sorted = unsorted.stream().filter(Internship::isVisible).collect(Collectors.toCollection(ArrayList::new));
        return sorted;
    }
}
