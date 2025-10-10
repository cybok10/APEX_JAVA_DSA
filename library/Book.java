package library;

import java.util.Objects;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private final int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, int totalCopies) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cannot be blank");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title cannot be blank");
        }
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("author cannot be blank");
        }
        if (totalCopies <= 0) {
            throw new IllegalArgumentException("totalCopies must be > 0");
        }
        this.id = id.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public boolean isAvailable() { return availableCopies > 0; }

    public void borrowOne() {
        if (availableCopies <= 0) {
            throw new IllegalStateException("No copies available to borrow");
        }
        availableCopies -= 1;
    }

    public void returnOne() {
        if (availableCopies >= totalCopies) {
            throw new IllegalStateException("All copies already returned");
        }
        availableCopies += 1;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book)) return false;
        Book book = (Book) o;
        return id.equals(book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s — %s (available %d/%d)", id, title, author, availableCopies, totalCopies);
    }
}
