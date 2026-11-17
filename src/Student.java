import java.util.HashMap;

public class Student extends Person {
    private int personId;
    private Programme programme;
    private int yearOfStudy;
    private HashMap<Module, Float> results;

    public Student(int personId, String name, String email, int yearOfStudy){
        super(name, email, personId);
        this.personId = personId;
        this.yearOfStudy = yearOfStudy;
    }
}
