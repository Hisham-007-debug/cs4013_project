import java.util.HashMap;

public class Student extends Person {
    private Programme programme;
    private int yearOfStudy;
    private HashMap<Module, Float> results;

    public Student(int id, String name, String email, int yearOfStudy) {
        super(name, email, id);
        this.yearOfStudy = yearOfStudy;
    }
}
