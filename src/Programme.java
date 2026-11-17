import java.util.List;

public class Programme {
    private int code;
    private String name;

    private List<Student> students;
    private List<List<Module>> modules;
    private Professor courseHead;

    public Programme(int code, String name, List<Student> students, List<List<Module>> modules) {
        this.code = code;
        this.name = name;
        this.students = students;
        this.modules = modules;
    }
}
