package library;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Library {
    private final Map<String, Book> booksById = new HashMap<>();
    private final Map<String, Student> studentsById = new HashMap<>();
    private final Map<String, List<Loan>> activeLoansByStudent = new HashMap<>();
    private final Map<String, List<Loan>> loansByBook = new HashMap<>();
    private final List<Loan> allLoans = new ArrayList<>();

    public void addBook(Book book) {
        Objects.requireNonNull(book, "book");
        if (booksById.containsKey(book.getId())) {
            throw new IllegalArgumentException("Book with id already exists: " + book.getId());
        }
        booksById.put(book.getId(), book);
    }

    public void registerStudent(Student student) {
        Objects.requireNonNull(student, "student");
        if (studentsById.containsKey(student.getId())) {
            throw new IllegalArgumentException("Student with id already exists: " + student.getId());
        }
        studentsById.put(student.getId(), student);
    }

    public Optional<Book> findBookById(String id) {
        return Optional.ofNullable(booksById.get(id));
    }

    public List<Book> searchBooks(String query) {
        if (query == null || query.isBlank()) return List.of();
        String q = query.toLowerCase(Locale.ROOT).trim();
        return booksById.values().stream()
                .filter(b -> b.getTitle().toLowerCase(Locale.ROOT).contains(q)
                        || b.getAuthor().toLowerCase(Locale.ROOT).contains(q))
                .sorted(Comparator.comparing(Book::getTitle))
                .collect(Collectors.toList());
    }

    public List<Book> listBooks() {
        return booksById.values().stream()
                .sorted(Comparator.comparing(Book::getTitle))
                .collect(Collectors.toList());
    }

    public List<Student> listStudents() {
        return studentsById.values().stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    public List<Loan> listActiveLoans() {
        return allLoans.stream().filter(l -> !l.isReturned()).collect(Collectors.toList());
    }

    public List<Loan> listAllLoans() { return List.copyOf(allLoans); }

    public Loan borrowBook(String studentId, String bookId, int loanDays) {
        Student student = studentsById.get(studentId);
        if (student == null) throw new IllegalArgumentException("Unknown student id: " + studentId);
        Book book = booksById.get(bookId);
        if (book == null) throw new IllegalArgumentException("Unknown book id: " + bookId);
        if (!book.isAvailable()) throw new IllegalStateException("Book has no available copies");

        int activeCount = (int) activeLoansByStudent.getOrDefault(studentId, List.of()).stream()
                .filter(l -> !l.isReturned()).count();
        if (activeCount >= student.getMaxSimultaneousLoans()) {
            throw new IllegalStateException("Student has reached max simultaneous loans");
        }

        LocalDate loanDate = LocalDate.now();
        LocalDate dueDate = loanDate.plusDays(Math.max(1, loanDays));

        book.borrowOne();
        Loan loan = new Loan(studentId, bookId, loanDate, dueDate);
        allLoans.add(loan);
        activeLoansByStudent.computeIfAbsent(studentId, k -> new ArrayList<>()).add(loan);
        loansByBook.computeIfAbsent(bookId, k -> new ArrayList<>()).add(loan);
        return loan;
    }

    public void returnBook(String loanId) {
        Loan loan = allLoans.stream().filter(l -> l.getId().equals(loanId)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown loan id: " + loanId));
        if (loan.isReturned()) throw new IllegalStateException("Loan already returned");
        Book book = booksById.get(loan.getBookId());
        loan.markReturned(LocalDate.now());
        book.returnOne();
    }

    public List<Loan> loansByStudent(String studentId) {
        return activeLoansByStudent.getOrDefault(studentId, List.of());
    }

    public List<Loan> loansByBookId(String bookId) {
        return loansByBook.getOrDefault(bookId, List.of());
    }
}
