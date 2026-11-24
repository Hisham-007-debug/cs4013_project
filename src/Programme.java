import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.SortedSet;

public class Programme implements Serializable {
    private int code;
    private String name;

    private Set<Student> students;
    private SortedSet<Set<Module>> modules;
    private Professor courseHead;

    public Programme(int code, String name, SortedSet<Set<Module>> modules) {
        this.code = code;
        this.name = name;
        students = new HashSet<Student>();
        this.modules = modules;
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public void enrol(Student student) {
        students.add(student);
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("%d %s%n".formatted(code, name));
        sb.append("Course Head: ").append(courseHead == null ? "TBA" : courseHead).append('\n');
        sb.append("Students enrolled: ").append(students.size()).append('\n');
        sb.append("Modules:\n");

        int group = 1;
        for (Set<Module> modSet : modules) {
            sb.append("  Group ").append(group++).append(":\n");
            modSet.forEach(m -> sb.append("    ").append(m).append('\n'));
        }
        return sb.toString();
    }
}
