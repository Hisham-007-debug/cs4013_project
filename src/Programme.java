import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Programme {
    private int code;
    private String name;

    private Set<Student> students;
    private Map<Semester, Set<Module>> modules;
    private Professor courseHead;

    public Programme(int code, String name, Professor courseHead) {
        this.code = code;
        this.name = name;
        this.courseHead = courseHead;
        students = new HashSet<>();
        modules = new HashMap<>();
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourseHead(Professor courseHead) {
        this.courseHead = courseHead;
    }

    public int getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Professor getCourseHead() {
        return courseHead;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public void enrol(Student student) {
        students.add(student);
    }

    public void addModule(int year, Semester.Terms term, Module mod) {
        var sem = new Semester(year, Semester.YearStyle.ABSOLUTE, term);
        modules.putIfAbsent(sem, new HashSet<>());
        modules.get(sem).add(mod);
    }

    public boolean removeModule(String code) {
        return modules //
            .values()
            .parallelStream()
            .map(ms -> ms.removeIf(m -> m.getCode().equals(code)))
            .anyMatch(b -> b);
    }

    public Map<Semester, Set<Module>> getModules() {
        return modules;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("%d %s%n".formatted(code, name));
        sb.append("Course Head: ").append(courseHead == null ? "TBA" : courseHead).append('\n');
        sb.append("Students enrolled: ").append(students.size()).append('\n');
        sb.append("Modules:\n");

        modules.entrySet().stream().sorted((e1, e2) -> e1.getKey().compareTo(e2.getKey())).forEachOrdered(e -> {
            sb.append("  ").append(e.getKey()).append(":\n");
            e.getValue().forEach(m -> sb.append("    ").append(m).append('\n'));
        });
        return sb.toString();
    }
}
