import java.util.*;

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
    /**
     * Returns the programme as multi-line text. It shows the programme code and name,
     * the course head ("TBA" if none is set), the number of students enrolled, and
     * the modules listed in order, grouped by year and semester.
     *
     * @return a description of this programme, spread over several lines
     */
    @Override
    public String toString() {
        String text = code + " " + name + "\n";
        if (courseHead == null) {
            text = text + "Course Head: TBA\n";
        } else {
            text = text + "Course Head: " + courseHead + "\n";
        }
        text = text + "Students enrolled: " + students.size() + "\n";
        text = text + "Modules:\n";
        for (Semester semester : new TreeSet<>(modules.keySet())) {
            text = text + "  " + semester + ":\n";

            for (Module module : modules.get(semester)) {
                text = text + "    " + module + "\n";
            }
        }
        return text;
    }
}
