import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Programme implements Serializable {
    private int code;
    private String name;

    private List<Student> students;
    private List<List<Module>> modules;
    private Professor courseHead;

    public Programme(int code, String name, List<List<Module>> modules) {
        this.code = code;
        this.name = name;
        students = new ArrayList<Student>();
        this.modules = modules;
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public void enrol(Student student) {
        students.add(student);
    }
}
