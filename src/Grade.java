import java.io.Serializable;

public class Grade implements Serializable {
    private float result; // Stores the original decimal

    public enum LetterGrades { A1, A2, B1, B2, B3, C1, C2, C3, D1, F }

    Grade(float result) {
        if (result > 100 || result < 0) {
            throw new IllegalArgumentException("Grade must be 0 - 100 (inclusive).");
        }

        this.result = result;
    }

    // Returns the original float
    public float getResult() {
        return result;
    }

    // Returns the new int
    public int getTrueResult() {
        return (int)Math.floor(result);
    }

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
    @Override
    public String toString() {
        return "%s (%d%%)".formatted(getGrade(), getTrueResult());
    }
}
