import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * Student Record Management System
 * Features:
 * - Persistent storage using File Handling
 * - Loads from students.txt on start and saves on exit
 * - Uses ArrayList + HashMap for student storage
 * - Sorting using Comparator (by marks)
 * - Displaying using Iterator
 * - Demonstrates File attributes
 * - Demonstrates RandomAccessFile for random read
 */

class Student {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getMarks() { return marks; }

    @Override
    public String toString() {
        return id + "," + name + "," + marks;
    }
}

public class StudentRecordManagementSystem {

    private static final String FILE_NAME = "students.txt";
    private static final Map<Integer, Student> studentMap = new HashMap<>();
    private static final List<Student> studentList = new ArrayList<>();

    public static void main(String[] args) {
        loadFromFile();
        showFileAttributes();

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n===== Student Record Management System =====");
            System.out.println("1. View All Students");
            System.out.println("2. Sort by Marks");
            System.out.println("3. Add Student");
            System.out.println("4. Random Read using RandomAccessFile");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            switch (sc.nextLine()) {
                case "1":
                    viewAllStudents();
                    break;
                case "2":
                    sortByMarks();
                    break;
                case "3":
                    addStudent(sc);
                    break;
                case "4":
                    randomRead();
                    break;
                case "0":
                    saveToFile();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        System.out.println("Exiting system...");
        sc.close();
    }

    // ---------------------------------------------------------------
    // Load records from file
    // ---------------------------------------------------------------
    private static void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                file.createNewFile();
                return;
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                if (line.trim().length() == 0) continue;
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                double marks = Double.parseDouble(parts[2].trim());

                Student s = new Student(id, name, marks);
                studentMap.put(id, s);
                studentList.add(s);
            }

            br.close();
            System.out.println("Loaded " + studentList.size() + " records.");

        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    // Save records on exit
    // ---------------------------------------------------------------
    private static void saveToFile() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));
            for (Student s : studentList) {
                bw.write(s.toString());
                bw.newLine();
            }
            bw.close();
            System.out.println("Saved records successfully.");

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    // View Students using Iterator
    // ---------------------------------------------------------------
    private static void viewAllStudents() {
        System.out.println("\n--- Student Records ---");
        Iterator<Student> it = studentList.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    // ---------------------------------------------------------------
    // Sorting using Comparator
    // ---------------------------------------------------------------
    private static void sortByMarks() {
        studentList.sort(Comparator.comparingDouble(Student::getMarks));
        System.out.println("Students sorted by marks.");
    }

    // ---------------------------------------------------------------
    // Add Student
    // ---------------------------------------------------------------
    private static void addStudent(Scanner sc) {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            Student s = new Student(id, name, marks);
            studentList.add(s);
            studentMap.put(id, s);

            System.out.println("Student added successfully.");
        } catch (Exception e) {
            System.out.println("Invalid input! " + e.getMessage());
        }
    }

    // ---------------------------------------------------------------
    // File Attributes using File class
    // ---------------------------------------------------------------
    private static void showFileAttributes() {
        try {
            File file = new File(FILE_NAME);
            System.out.println("\n--- File Attributes ---");
            System.out.println("Path: " + file.getAbsolutePath());
            System.out.println("Readable: " + file.canRead());
            System.out.println("Writable: " + file.canWrite());
            System.out.println("Size: " + file.length() + " bytes");
        } catch (Exception e) {
            System.out.println("Error reading file attributes.");
        }
    }

    // ---------------------------------------------------------------
    // RandomAccessFile example
    // ---------------------------------------------------------------
    private static void randomRead() {
        try {
            RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "r");
            System.out.println("\n--- RandomAccessFile Read ---");

            long position = 0; // read from start
            raf.seek(position);

            String line = raf.readLine();
            if (line != null) {
                System.out.println("Record at position " + position + ": " + line);
            } else {
                System.out.println("No data found.");
            }
            raf.close();
        } catch (Exception e) {
            System.out.println("Error using RandomAccessFile: " + e.getMessage());
        }
    }
}
