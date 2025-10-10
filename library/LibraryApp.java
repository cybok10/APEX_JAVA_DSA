package library;

import java.util.Scanner;

public class LibraryApp {
    private final Library library = new Library();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new LibraryApp().run();
    }

    private void seed() {
        library.addBook(new Book("B001", "Clean Code", "Robert C. Martin", 3));
        library.addBook(new Book("B002", "Effective Java", "Joshua Bloch", 2));
        library.addBook(new Book("B003", "Intro to Algorithms", "CLRS", 1));
        library.registerStudent(new Student("S001", "Alice", 3));
        library.registerStudent(new Student("S002", "Bob", 2));
    }

    private void run() {
        seed();
        boolean keepRunning = true;
        while (keepRunning) {
            printMenu();
            String choice = prompt("Choose option: ");
            try {
                switch (choice) {
                    case "1": listBooks(); break;
                    case "2": listStudents(); break;
                    case "3": searchBooks(); break;
                    case "4": borrowBook(); break;
                    case "5": returnBook(); break;
                    case "6": listLoans(); break;
                    case "0": keepRunning = false; break;
                    default: System.out.println("Invalid choice");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println("==== Student Library Management ====");
        System.out.println("1) List all books");
        System.out.println("2) List all students");
        System.out.println("3) Search books");
        System.out.println("4) Borrow book");
        System.out.println("5) Return book");
        System.out.println("6) List loans");
        System.out.println("0) Exit");
    }

    private String prompt(String label) {
        System.out.print(label);
        return scanner.nextLine().trim();
    }

    private void listBooks() {
        library.listBooks().forEach(System.out::println);
    }

    private void listStudents() {
        library.listStudents().forEach(System.out::println);
    }

    private void searchBooks() {
        String q = prompt("Enter search text: ");
        library.searchBooks(q).forEach(System.out::println);
    }

    private void borrowBook() {
        String studentId = prompt("Student ID: ");
        String bookId = prompt("Book ID: ");
        String daysStr = prompt("Days (default 14): ");
        int days = 14;
        if (!daysStr.isBlank()) {
            try { days = Integer.parseInt(daysStr); } catch (NumberFormatException ignored) {}
        }
        var loan = library.borrowBook(studentId, bookId, days);
        System.out.println("Borrowed: " + loan);
    }

    private void returnBook() {
        String loanId = prompt("Loan ID: ");
        library.returnBook(loanId);
        System.out.println("Returned.");
    }

    private void listLoans() {
        System.out.println("Active loans:");
        library.listActiveLoans().forEach(System.out::println);
        System.out.println("\nAll loans:");
        library.listAllLoans().forEach(System.out::println);
    }
}
