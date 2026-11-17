public class Semester {
    public enum Terms {
        AUTUMN,
        SPRING,
        SUMMER
    }

    private int year;
    private Terms term;

    public Semester(int year, Terms term) {
        this.year = year;
        this.term = term;
    }
}
