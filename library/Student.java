package library;

import java.util.Objects;

public class Student {
    private final String id;
    private final String name;
    private final int maxSimultaneousLoans;

    public Student(String id, String name, int maxSimultaneousLoans) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id cannot be blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name cannot be blank");
        }
        if (maxSimultaneousLoans <= 0) {
            throw new IllegalArgumentException("maxSimultaneousLoans must be > 0");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.maxSimultaneousLoans = maxSimultaneousLoans;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getMaxSimultaneousLoans() { return maxSimultaneousLoans; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id.equals(student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (max loans: %d)", id, name, maxSimultaneousLoans);
    }
}
