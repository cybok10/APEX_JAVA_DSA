package library;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Loan {
    private final String id;
    private final String studentId;
    private final String bookId;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LocalDate returnedDate;

    public Loan(String studentId, String bookId, LocalDate loanDate, LocalDate dueDate) {
        if (studentId == null || studentId.isBlank()) {
            throw new IllegalArgumentException("studentId cannot be blank");
        }
        if (bookId == null || bookId.isBlank()) {
            throw new IllegalArgumentException("bookId cannot be blank");
        }
        if (loanDate == null || dueDate == null) {
            throw new IllegalArgumentException("loanDate and dueDate are required");
        }
        this.id = UUID.randomUUID().toString();
        this.studentId = studentId.trim();
        this.bookId = bookId.trim();
        this.loanDate = loanDate;
        this.dueDate = dueDate;
    }

    public String getId() { return id; }
    public String getStudentId() { return studentId; }
    public String getBookId() { return bookId; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LocalDate getReturnedDate() { return returnedDate; }

    public boolean isReturned() { return returnedDate != null; }

    public void markReturned(LocalDate returnDate) {
        if (isReturned()) {
            throw new IllegalStateException("Loan already returned");
        }
        this.returnedDate = returnDate != null ? returnDate : LocalDate.now();
    }

    public boolean isOverdue(LocalDate asOfDate) {
        LocalDate reference = asOfDate != null ? asOfDate : LocalDate.now();
        return !isReturned() && dueDate.isBefore(reference);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Loan)) return false;
        Loan loan = (Loan) o;
        return id.equals(loan.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        String status = isReturned() ? ("returned on " + returnedDate) : ("due " + dueDate + (isOverdue(LocalDate.now()) ? " (OVERDUE)" : ""));
        return String.format("Loan[%s] student=%s book=%s loaned=%s %s", id, studentId, bookId, loanDate, status);
    }
}
