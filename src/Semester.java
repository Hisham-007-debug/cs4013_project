/**
 * A university {@code Semester}, including its year.
 */
public class Semester implements Comparable<Semester> {
    /**
     * Which time of the year this {@link Semester} takes place.
     */
    public enum Terms {
        /**
         * The term running between September and December.
         */
        AUTUMN(0),
        /**
         * The term running between January and June.
         */
        SPRING(1),
        /**
         * The term running over the summer, that most students don't do.
         */
        SUMMER(2);
        /**
         * The relative order of this term to the others.
         */
        public final int order;

        Terms(int order) {
            this.order = order;
        }

        /**
         * Converts an {@link Integer} into a term, meant as an inverse to the {@code order}.
         *
         * Note: unexpected values will fall back to SUMMER.
         *
         * @param a the integer to convert
         * @return the associated term
         */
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
    /**
     * How the year of this {@link Semester} should be parsed.
     */
    public enum YearStyle {
        /**
         * A specific year in the local calendar, such as 2026.
         */
        ABSOLUTE,
        /**
         * A relative year in the course.
         *
         * For example, 2 would mean 2nd year.
         */
        RELATIVE
    }

    /**
     * The year this {@code Semester} takes place.
     */
    public final int year;
    /**
     * The {@link YearStyle} of this {@code Semester}'s year.
     */
    public final YearStyle style;
    /**
     * The term this {@code Semester} takes place.
     */
    public final Terms term;

    /**
     * Constructs a {@code Semester} with the given info.
     *
     * @param year the year this Semester takes place
     * @param style whether the year is relative or absolute
     * @param term the term this Semester takes place
     */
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
