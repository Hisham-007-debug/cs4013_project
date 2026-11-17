public class Grade {
    private float result;

    Grade(float result) {
        if (result > 100 || result < 0) {
            throw new IllegalArgumentException("Grade must be 0 - 100 (inclusive).");
        }
        this.result = result;
    }

    public float getResult() { return result; }
}
