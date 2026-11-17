import java.util.HashMap;

public class Student extends Person {
    private Programme programme;
    private int yearOfStudy;
    private HashMap<Module, Float> results;

    public Student(int id, String name, String email, Programme programme, int yearOfStudy) {
        super(name, email, id);
        this.programme = programme;
        if (programme != null) {
            programme.enrol(this);
        }
        this.yearOfStudy = yearOfStudy;
    }

    public Programme getProgramme() {
        return programme;
    }

    public void enrol(Programme programme) {
        if (this.programme != null) {
            this.programme.removeStudent(this);
        }
        this.programme = programme;
        if (programme != null) {
            programme.enrol(this);
        }
    }
}
