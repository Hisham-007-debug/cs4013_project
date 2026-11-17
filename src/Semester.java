import java.io.Serializable;

public class Semester implements Serializable {
    public enum Terms { AUTUMN, SPRING, SUMMER }

    private int year;
    private Terms term;

    public Semester(int year, Terms term) {
        this.year = year;
        this.term = term;
    }
}
