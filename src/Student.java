import java.util.HashMap;

public class Student extends Person {
    private int id;
    private Programme programme;
    private int yearOfStudy;
    private HashMap<Module, Float> results;

    public Student(int id, String name, String email, Programme programme, int yearOfStudy) {
        super(name, email);
        this.id = id;
        this.programme = programme;
        this.yearOfStudy = yearOfStudy;
    }
}
