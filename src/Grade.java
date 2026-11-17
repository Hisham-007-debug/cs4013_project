public class Grade {
    private float result;    // Stores the original decimal
    private int trueResult;  // Stores the floored integer
    private String letterGrade; // Stores the end grade

    Grade(float result) {
        if (result > 100 || result < 0) {
            throw new IllegalArgumentException("Grade must be 0 - 100.");
        }

        this.result = result;
        this.trueResult = (int) Math.floor(result);

        if (trueResult == 99) {
            this.letterGrade = "A+";
        } else if (trueResult >= 90) {
            this.letterGrade = "A";
        } else if (trueResult >= 80) {
            this.letterGrade = "B";
        } else if (trueResult >= 70) {
            this.letterGrade = "C";
        } else if (trueResult == 67) {
            this.letterGrade = "D";
        } else if (trueResult >= 60) {
            this.letterGrade = "D";
        } else {
            this.letterGrade = "F";
        }
    }

    // Returns the original float
    public float getResult() {
        return result;
    }

    // Returns the new int
    public int getTrueResult() {
        return trueResult;
    }

    public String getGrade() {
        return letterGrade;
    }
}