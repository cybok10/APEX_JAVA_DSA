import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Student {
    int id;
    String name;
    ArrayList<String> issuedBooks;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.issuedBooks = new ArrayList<>();
    }
}

public class LibraryManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static Student[] students = new Student[100]; // 1D array for students
    static int studentCount = 0;

    // HashMap for books and availability
    static HashMap<String, Boolean> books = new HashMap<>();

    public static void main(String[] args) {
        // Predefined books
        books.put("Java Basics", true);
        books.put("Data Structures", true);
        books.put("Cybersecurity", true);
        books.put("Algorithms", true);

        boolean exit = false;
        while (!exit) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Students");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    issueBook();
                    break;
                case 3:
                    returnBook();
                    break;
                case 4:
                    displayStudents();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // Function to add student
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        // Bitwise operator example: check if student ID is odd/even
        String type = (id & 1) == 0 ? "Even ID" : "Odd ID"; 
        System.out.println("Student ID type: " + type);

        students[studentCount++] = new Student(id, name);
        System.out.println("Student added successfully!");
    }

    // Function to issue book
    static void issueBook() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        Student s = findStudent(id);
        if (s != null) {
            System.out.println("Available Books: ");
            for (String book : books.keySet()) {
                if (books.get(book)) System.out.println(book);
            }
            sc.nextLine(); // consume newline
            System.out.print("Enter book name to issue: ");
            String bookName = sc.nextLine();
            if (books.containsKey(bookName) && books.get(bookName)) {
                s.issuedBooks.add(bookName);
                books.put(bookName, false); // mark as issued
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not available.");
            }
        } else {
            System.out.println("Student not found.");
        }
    }

    // Function to return book
    static void returnBook() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        Student s = findStudent(id);
        if (s != null) {
            if (s.issuedBooks.size() == 0) {
                System.out.println("No books to return.");
                return;
            }
            System.out.println("Issued Books: " + s.issuedBooks);
            sc.nextLine(); // consume newline
            System.out.print("Enter book name to return: ");
            String bookName = sc.nextLine();
            if (s.issuedBooks.contains(bookName)) {
                s.issuedBooks.remove(bookName);
                books.put(bookName, true); // mark as available
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book not found in issued list.");
            }
        } else {
            System.out.println("Student not found.");
        }
    }

    // Function to display students and their books
    static void displayStudents() {
        System.out.println("\n--- Students List ---");
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            System.out.println("ID: " + s.id + ", Name: " + s.name + ", Books: " + s.issuedBooks);
        }
    }

    // Function to find student by ID (loop + return object)
    static Student findStudent(int id) {
        for (int i = 0; i < studentCount; i++) {
            if (students[i].id == id) return students[i];
        }
        return null;
    }
}

