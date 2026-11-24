public class Semester implements Comparable<Semester> {
    public enum Terms {
        AUTUMN(0),
        SPRING(1),
        SUMMER(2);
        public final int order;

        Terms(int order) {
            this.order = order;
        }

        public static Terms fromInt(int a) {
            switch (a) {
            case 0:
                return AUTUMN;
            case 1:
                return SPRING;
            default:
                return SUMMER;
            }
        }
    }
    public enum YearStyle { ABSOLUTE, RELATIVE }

    public final int year;
    public final YearStyle style;
    public final Terms term;

    public Semester(int year, YearStyle style, Terms term) {
        this.year = year;
        this.style = style;
        this.term = term;
    }

    @Override
    public String toString() {
        String format = "";
        char sem = ' ';

        switch (style) {
        case ABSOLUTE:
            format = "SEM%c %d";
            break;
        case RELATIVE:
            format = "Y%2$d SEM%1$c";
            break;
        }

        switch (term) {
        case AUTUMN:
            sem = '1';
            break;
        case SPRING:
            sem = '2';
            break;
        case SUMMER:
            sem = 'S';
            break;
        }

        return format.formatted(sem, year);
    }

    @Override
    public int compareTo(Semester o) {
        if (year != o.year) {
            return ((Integer)year).compareTo((Integer)o.year);
        }
        return ((Integer)term.order).compareTo((Integer)o.term.order);
    }
}
