import java.io.Serializable;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Programme implements Serializable {
    private int code;
    private String name;

    private Set<Student> students;
    private Map<Semester, Set<Module>> modules;
    private Professor courseHead;

    public Programme(int code, String name, Map<Semester, Set<Module>> modules) {
        this.code = code;
        this.name = name;
        students = new HashSet<Student>();
        this.modules = modules;
    }

    public int getCode(){
        return code;
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public void enrol(Student student) {
        students.add(student);
    }

    public void addModule(int year, Semester.Terms term, Module mod) {
        var sem = new Semester(year, Semester.YearStyle.ABSOLUTE, term);
        modules.putIfAbsent(sem, new HashSet<Module>());
        modules.get(sem).add(mod);
    }

    public void removeModule(String code) {
        modules //
            .values()
            .parallelStream()
            .forEach(ms -> ms.removeIf(m -> m.getCode().equals(code)));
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

        modules
            .entrySet()
            .stream()
            .sorted((e1, e2) -> e1.getKey().compareTo(e2.getKey()))
            .forEachOrdered(e -> {
                sb.append("  ").append(e.getKey()).append(":\n");
                e.getValue().forEach(m -> sb.append("    ").append(m).append('\n'));
            });
        return sb.toString();
    }
}
