import java.io.*;
import java.util.*;

// --- Student class ---
class Student implements Serializable {
    private String name;
    private int rollNumber;
    private String grade;

    public Student(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Roll No: " + rollNumber + ", Grade: " + grade;
    }
}

// --- Student Management System class ---
class StudentManagementSystem {
    private List<Student> students = new ArrayList<>();
    private final String FILE_NAME = "students.dat";

    public StudentManagementSystem() {
        loadFromFile();
    }

    public void addStudent(Student s) {
        for (Student st : students) {
            if (st.getRollNumber() == s.getRollNumber()) {
                System.out.println("❌ Roll number already exists!");
                return;
            }
        }
        students.add(s);
        saveToFile();
        System.out.println("✅ Student added successfully.");
    }

    public void removeStudent(int rollNumber) {
        boolean removed = students.removeIf(s -> s.getRollNumber() == rollNumber);
        if (removed) {
            saveToFile();
            System.out.println("✅ Student removed.");
        } else {
            System.out.println("❌ Student not found.");
        }
    }

    public Student searchStudent(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber() == rollNumber) {
                return s;
            }
        }
        return null;
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    public void editStudent(int rollNumber, String newName, String newGrade) {
        Student s = searchStudent(rollNumber);
        if (s != null) {
            s.setName(newName);
            s.setGrade(newGrade);
            saveToFile();
            System.out.println("✅ Student updated successfully.");
        } else {
            System.out.println("❌ Student not found.");
        }
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                students = (List<Student>) ois.readObject();
            } catch (Exception e) {
                System.out.println("Error loading data.");
            }
        }
    }
}

// --- Main class with console UI ---
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter name: ");
                    String name = sc.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("❌ Name cannot be empty!");
                        break;
                    }
                    System.out.print("Enter roll number: ");
                    int roll;
                    try {
                        roll = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid roll number!");
                        break;
                    }
                    System.out.print("Enter grade: ");
                    String grade = sc.nextLine().trim();
                    if (grade.isEmpty()) {
                        System.out.println("❌ Grade cannot be empty!");
                        break;
                    }
                    sms.addStudent(new Student(name, roll, grade));
                    break;

                case "2":
                    System.out.print("Enter roll number to edit: ");
                    int editRoll;
                    try {
                        editRoll = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid roll number!");
                        break;
                    }
                    System.out.print("Enter new name: ");
                    String newName = sc.nextLine().trim();
                    System.out.print("Enter new grade: ");
                    String newGrade = sc.nextLine().trim();
                    sms.editStudent(editRoll, newName, newGrade);
                    break;

                case "3":
                    System.out.print("Enter roll number to remove: ");
                    try {
                        int r = Integer.parseInt(sc.nextLine());
                        sms.removeStudent(r);
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid roll number!");
                    }
                    break;

                case "4":
                    System.out.print("Enter roll number to search: ");
                    try {
                        int sr = Integer.parseInt(sc.nextLine());
                        Student found = sms.searchStudent(sr);
                        if (found != null) System.out.println(found);
                        else System.out.println("❌ Student not found.");
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Invalid roll number!");
                    }
                    break;

                case "5":
                    sms.displayAll();
                    break;

                case "6":
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
