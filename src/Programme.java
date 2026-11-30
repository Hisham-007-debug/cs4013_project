import java.util.*;

/**
 * A university course, or {@code Programme}.
 */
public class Programme {
    private int code;
    private String name;

    private Set<Student> students;
    private Map<Semester, Set<Module>> modules;
    private Professor courseHead;

    /**
     * Constructs a {@code Programme} with the given info.
     *
     * @param code the code of the Programme
     * @param name the name of the Programme
     * @param courseHead the course head
     */
    public Programme(int code, String name, Professor courseHead) {
        this.code = code;
        this.name = name;
        this.courseHead = courseHead;
        students = new HashSet<>();
        modules = new HashMap<>();
    }

    /**
     * Updates the name.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the course head.
     *
     * @param courseHead the new course had
     */
    public void setCourseHead(Professor courseHead) {
        this.courseHead = courseHead;
    }

    /**
     * Gets the course code.
     *
     * @return the code
     */
    public int getCode() {
        return code;
    }

    /**
     * Gets the course name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the course head.
     *
     * @return the course head
     */
    public Professor getCourseHead() {
        return courseHead;
    }

    /**
     * Gets the enrolled students.
     *
     * @return a set of enrolled students
     */
    public Set<Student> getStudents() {
        return students;
    }

    /**
     * Remves a student from the course.
     *
     * @param student the student to remove
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }

    /**
     * Enrols a student to the course.
     *
     * @param student the student to enrol
     */
    public void enrol(Student student) {
        students.add(student);
    }

    /**
     * Adds a {@link Module} to the course.
     *
     * @param year the relative year it is offered
     * @param term the term it is offered
     * @param mod the module
     */
    public void addModule(int year, Semester.Terms term, Module mod) {
        var sem = new Semester(year, Semester.YearStyle.ABSOLUTE, term);
        modules.putIfAbsent(sem, new HashSet<>());
        modules.get(sem).add(mod);
    }

    /**
     * Removes a module from the course.
     *
     * @param code the module's code
     * @return if the removal succeded
     */
    public boolean removeModule(String code) {
        return modules //
            .values()
            .parallelStream()
            .map(ms -> ms.removeIf(m -> m.getCode().equals(code)))
            .anyMatch(b -> b);
    }

    /**
     * Returns the {@code Programme}'s {@link Module}s.
     *
     * The map divides {@link Module}s by relative {@link Semester},
     * and the inner {@link Set} contains the {@link Module}s themself.
     *
     * @return a map containing sets of Modules, divided by Semester
     */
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
