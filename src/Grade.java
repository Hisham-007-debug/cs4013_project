/**
 * A {@code Grade} for a single {@link Module}.
 */
public class Grade {
    private float result; // Stores the original decimal
    private Semester sem;

    /**
     * The letter buckets a grade can fall into.
     */
    public enum LetterGrades { A1, A2, B1, B2, B3, C1, C2, C3, D1, F }

    /**
     * Constructs a {@code Grade} with the given result, and semester.
     *
     * @param result the result of the Module, as a percentage between 0.0 and 100.0 inclusive
     * @param year the year this grade is being awarded for
     * @param term the semester this grade is being awarded for
     */
    public Grade(float result, int year, Semester.Terms term) {
        if (result > 100 || result < 0) {
            throw new IllegalArgumentException("Grade must be 0 - 100 (inclusive).");
        }

        this.result = result;
        this.sem = new Semester(year, Semester.YearStyle.ABSOLUTE, term);
    }

    /**
     * Gets the percentage result as a {@link Float}.
     *
     * @return the original result
     */
    public float getResult() {
        return result;
    }

    /**
     * Returns the {@link Semester} associated with this {@code Grade}.
     *
     * @return the associated semester
     */
    public Semester getSemester() {
        return sem;
    }

    /**
     * Calculates the result rounded down to the nearest integer.
     *
     * @return the roudned result
     */
    public int getTrueResult() {
        return (int)Math.floor(result);
    }

    /**
     * Calculates the {@link LetterGrades} for this {@code Result}.
     *
     * @return the calculated {@link LetterGrades}
     */
    public LetterGrades getGrade() {
        if (result >= 80) {
            return LetterGrades.A1;
        } else if (result >= 72) {
            return LetterGrades.A2;
        } else if (result >= 64) {
            return LetterGrades.B1;
        } else if (result >= 60) {
            return LetterGrades.B2;
        } else if (result >= 56) {
            return LetterGrades.B3;
        } else if (result >= 52) {
            return LetterGrades.C1;
        } else if (result >= 48) {
            return LetterGrades.C2;
        } else if (result >= 40) {
            return LetterGrades.C3;
        } else if (result >= 35) {
            return LetterGrades.D1;
        } else {
            return LetterGrades.F;
        }
    }
    /**
     * Returns the QCA points for this grade's letter, for example A1 gives 4.0
     * and B3 gives 2.8. Any letter that is not listed (an F) gives 0.0.
     *
     * @return the QCA points for this grade, from 0.0 to 4.0
     */
    public double getQcaPoints() {
        LetterGrades grade = getGrade();
        switch (grade) {
            case A1: return 4.0;
            case A2: return 3.6;
            case B1: return 3.2;
            case B2: return 3.0;
            case B3: return 2.8;
            case C1: return 2.6;
            case C2: return 2.4;
            case C3: return 2.0;
            case D1: return 1.6;
            default: return 0.0;
        }
    }
    /**
     * Returns the Grade as a short one-line description.
     *
     * @return the grade and result
     */
    @Override
    public String toString() {
        return "%s (%d%%)".formatted(getGrade(), getTrueResult());
    }
}
