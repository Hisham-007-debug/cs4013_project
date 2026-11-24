import java.io.Serializable;

public class Semester implements Serializable {
    public enum Terms { AUTUMN, SPRING, SUMMER }

    private int year;
    private Terms term;

    public Semester(int year, Terms term) {
        this.year = year;
        this.term = term;
    }
    @Override
    public String toString() {
        String name = term.name().charAt(0) + term.name().substring(1).toLowerCase();
        return "%s %d".formatted(name, year);
    }
}
