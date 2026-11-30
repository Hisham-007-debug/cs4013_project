import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

/**
 * A system for storing records for a university.
 */
public class RecordsSystem {
    private Set<Person> people;
    private Set<Module> modules;
    private Set<Programme> programmes;

    /**
     * Constructs a new, blank, {@code RecordsSystem}.
     */
    public RecordsSystem() {
        people = new HashSet<>();
        programmes = new HashSet<>();
        modules = new HashSet<>();
    }

    /**
     * Adds a {@link Person} to the system.
     *
     * @param person the person to add
     * @throws IllegalArgumentException if the ID is already used
     */
    public void addPerson(Person person) throws IllegalArgumentException {
        if (people //
                .parallelStream()
                .anyMatch(p -> p.getId() == person.getId())) {
            throw new IllegalArgumentException("duplicate person ID!");
        }
        people.add(person);
    }

    /**
     * Filters all the {@link Person}s in the system for {@link Student}s.
     *
     * @return the set of all Students.
     */
    public Set<Student> getStudents() {
        return people
            .parallelStream()                  // using streams since i'm familiar with rust's iterators
            .filter(p -> p instanceof Student) // only keeps items which satisfy the predicate
            .map(s -> (Student)s)              // casts all the items to the right type
            .collect(Collectors.toSet());      // turns stream back to set
    }

    /**
     * Filters all the {@link Person}s in the system for {@link Professor}s.
     *
     * @return the set of all Professors.
     */
    public Set<Professor> getProfessors() {
        return people //
            .parallelStream()
            .filter(p -> p instanceof Professor)
            .map(p -> (Professor)p)
            .collect(Collectors.toSet());
    }

    /**
     * Finds a {@link Student} with a given ID
     *
     * @param id the ID to find
     * @return the matching Student
     * @throws IllegalArgumentException if no such Student exists
     */
    public Student getStudent(int id) throws IllegalArgumentException {
        return getStudents() //
            .parallelStream()
            .filter(s -> s.getId() == id)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Student %s does not exist".formatted(id)));
    }

    /**
     * Finds a {@link Professor} with a given ID
     *
     * @param id the ID to find
     * @return the matching Professor
     * @throws IllegalArgumentException if no such Professor exists
     */
    public Professor getProfessor(int id) throws IllegalArgumentException {
        return getProfessors() //
            .parallelStream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Professor %s does not exist".formatted(id)));
    }

    /**
     * Removes a {@link Person} from the system.
     *
     * This also removes them from any {@link Programme}s or {@link Module}s
     * that reference them.
     *
     * @param id the ID of the person to remove
     * @return if the removal succeded
     */
    public boolean removePerson(int id) {
        for (Person p : people) {
            if (p.getId() == id) {
                if (p instanceof Student) {
                    programmes.parallelStream().forEach(pr -> pr.removeStudent((Student)p));
                } else {
                    programmes.parallelStream().filter(pr -> pr.getCourseHead().getId() == id).forEach(pr -> pr.setCourseHead(null));
                    modules.parallelStream().filter(m -> m.getModuleHead().getId() == id).forEach(m -> m.setModuleHead(null));
                }
                people.remove(p);
                return true;
            }
        }
        return false;
    }

    /**
     * Adds a {@link Module} to the system.
     *
     * @param module the Module to add
     * @throws IllegalArgumentException if the code is already used
     */
    public void addModule(Module module) throws IllegalArgumentException {
        if (modules //
                .parallelStream()
                .anyMatch(m -> m.getCode() == module.getCode())) {
            throw new IllegalArgumentException("duplicate module code!");
        }
        modules.add(module);
    }

    /**
     * Returns all the {@link Module}s in the system.
     *
     * @return the set of all Modules
     */
    public Set<Module> getModules() {
        return modules;
    }

    /**
     * Finds a {@link Module} by its code.
     *
     * @param code the code to find
     * @return the matching Module
     * @throws IllegalArgumentException if no such Module exists
     */
    public Module getModule(String code) throws IllegalArgumentException {
        return modules //
            .parallelStream()
            .filter(m -> m.getCode().equals(code))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Module %s does not exist".formatted(code)));
    }

    /**
     * Removes a {@link Module}.
     *
     * This also remves it from all {@link Programme}s and {@link Student} grades!
     *
     * @param code the code of the module to remove
     * @return if the removal succeded
     */
    public boolean removeModule(String code) {
        try {
            var mod = getModule(code);
            programmes.parallelStream().forEach(p -> p.removeModule(code));
            getStudents().parallelStream().forEach(s -> s.removeResult(mod));
            return modules.remove(mod);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Adds a {@link Programme} to the system.
     *
     * @param programme the Programme to add
     * @throws IllegalArgumentException if the code is already used
     */
    public void addProgramme(Programme programme) throws IllegalArgumentException {
        if (programmes //
                .parallelStream()
                .anyMatch(prog -> prog.getCode() == programme.getCode())) {
            throw new IllegalArgumentException("duplicate programme code!");
        }
        programmes.add(programme);
    }

    /**
     * Returns all the {@link Programme}s in the system.
     *
     * @return the set of all Programmes
     */
    public Set<Programme> getProgrammes() {
        return programmes;
    }

    /**
     * Finds a {@link Programme} by its code.
     *
     * @param code the code to find
     * @return the matching Programme
     * @throws IllegalArgumentException if no such Programme exists
     */
    public Programme getProgramme(int code) throws IllegalArgumentException {
        return programmes //
            .parallelStream()
            .filter(prog -> prog.getCode() == code)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Programme %s does not exist".formatted(code)));
    }

    /**
     * Removes a {@link Programme}.
     *
     * This also remves it from all {@link Student}s!
     *
     * @param code the code of the module to remove
     * @return if the removal succeded
     */
    public boolean removeProgramme(int code) {
        getStudents().parallelStream().forEach(s -> {
            if (s.getProgramme().getCode() == code) {
                s.enrol(null);
            }
        });
        return programmes.removeIf(prog -> prog.getCode() == code);
    }

    /**
     * Serializes the {@code RecordsSystem} into a set of CSV files under {@code ./data/}
     *
     * @throws IOException if the underlying {@link CSVPrinter} and {@link File} calls fail
     */
    public void serialize() throws IOException {
        Files.createDirectories(Paths.get("data"));
        // basic files
        serialize_helper("data/professors.csv", new String[] {"id", "name", "email"}, getProfessors(), p -> new Object[] {p.getId(), p.getName(), p.getEmail()});
        serialize_helper("data/modules.csv",
                         new String[] {"code", "name", "moduleHead", "credits"},
                         modules,
                         m -> new Object[] {m.getCode(), m.getName(), m.getModuleHead().getId(), m.getCredits()});
        serialize_helper(
            "data/programmes.csv", new String[] {"code", "name", "courseHead"}, programmes, p -> new Object[] {p.getCode(), p.getName(), p.getCourseHead().getId()});
        serialize_helper("data/students.csv",
                         new String[] {"id", "name", "email", "programme", "year"},
                         getStudents(),
                         s -> new Object[] {s.getId(), s.getName(), s.getEmail(), s.getProgramme() == null ? null : s.getProgramme().getCode(), s.getYearOfStudy()});

        // relations
        serialize_helper("data/grades.csv",
                         new String[] {"student", "module", "result", "year", "semester"},
                         getStudents()
                             .parallelStream()
                             .flatMap(s -> s.getResults().entrySet().parallelStream().map(e -> Map.entry(s, e))) // Map entries are the closest i have to tuples
                             .collect(Collectors.toSet()),
                         e
                         -> new Object[] {e.getKey().getId(),
                                          e.getValue().getKey().getCode(),
                                          e.getValue().getValue().getResult(),
                                          e.getValue().getValue().getSemester().year,
                                          e.getValue().getValue().getSemester().term.order}); // why can't java just have tuples
        serialize_helper(
            "data/programme_modules.csv",
            new String[] {"programme", "module", "year", "semester"},
            getProgrammes() //
                .parallelStream()
                .flatMap(p -> p.getModules().entrySet().parallelStream().flatMap(e -> e.getValue().parallelStream().map(m -> Map.entry(p, Map.entry(e.getKey(), m)))))
                .collect(Collectors.toSet()),
            e -> new Object[] {e.getKey().getCode(), e.getValue().getValue().getCode(), e.getValue().getKey().year, e.getValue().getKey().term.order});
    }

    private <T> void serialize_helper(String file, String[] headers, Iterable<T> data, Function<T, Object[]> map) throws IOException {
        var format = CSVFormat.DEFAULT.builder().setHeader(headers).build();
        var printer = new CSVPrinter(new FileWriter(file), format);
        for (T obj : data) {
            printer.printRecord(map.apply(obj));
        }
        printer.close();
    }

    /**
     * Deserializes and constructs a {@code RecordsSystem}, based on the format of serialize().
     *
     * @return the new {@code RecordsSystem}
     * @throws IOException if the underlying {@link CSVFormat} and {@link File} calls fail
     */
    public static RecordsSystem deserialize() throws IOException {
        var rs = new RecordsSystem();
        // basic
        deserialize_helper(
            "data/professors.csv", new String[] {"id", "name", "email"}, r -> rs.addPerson(new Professor(r.get("name"), r.get("email"), Integer.parseInt(r.get("id")))));
        deserialize_helper(
            "data/modules.csv",
            new String[] {"code", "name", "moduleHead", "credits"},
            r -> rs.addModule(new Module(r.get("code"), r.get("name"), rs.getProfessor(Integer.parseInt(r.get("moduleHead"))), Integer.parseInt(r.get("credits")))));
        deserialize_helper("data/programmes.csv",
                           new String[] {"code", "name", "courseHead"},
                           r -> rs.addProgramme(new Programme(Integer.parseInt(r.get("code")), r.get("name"), rs.getProfessor(Integer.parseInt(r.get("courseHead"))))));
        deserialize_helper("data/students.csv",
                           new String[] {"id", "name", "email", "programme", "year"},
                           r
                           -> rs.addPerson(new Student(Integer.parseInt(r.get("id")),
                                                       r.get("name"),
                                                       r.get("email"),
                                                       r.get("programme").isEmpty() ? null : rs.getProgramme(Integer.parseInt(r.get("programme"))),
                                                       Integer.parseInt(r.get("year")))));

        // relational
        deserialize_helper(
            "data/grades.csv",
            new String[] {"student", "module", "result", "year", "semester"},
            r
            -> rs.getStudent(Integer.parseInt(r.get("student")))
                   .addResult(rs.getModule(r.get("module")),
                              new Grade(Float.parseFloat(r.get("result")), Integer.parseInt(r.get("year")), Semester.Terms.fromInt(Integer.parseInt(r.get("semester"))))));
        deserialize_helper("data/programme_modules.csv",
                           new String[] {"programme", "module", "year", "semester"},
                           r
                           -> rs.getProgramme(Integer.parseInt(r.get("programme")))
                                  .addModule(Integer.parseInt(r.get("year")), Semester.Terms.fromInt(Integer.parseInt(r.get("semester"))), rs.getModule(r.get("module"))));

        return rs;
    }

    private static void deserialize_helper(String file, String[] headers, Consumer<CSVRecord> map) throws IOException {
        if (!new File(file).exists()) {
            return;
        }
        var format = CSVFormat.DEFAULT.builder().setHeader(headers).setSkipHeaderRecord(true).build();

        for (CSVRecord r : format.parse(new FileReader(file))) {
            map.accept(r);
        }
    }
    /**
     * Returns the RecordsSystem as a short one-line description.
     *
     * @return the size for Students, Professors and Programmes from the hashset
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Records System\n");

        sb.append("Students (").append(getStudents().size()).append("):\n");
        getStudents().forEach(s -> sb.append("  ").append(s).append('\n'));

        sb.append("Professors (").append(getProfessors().size()).append("):\n");
        getProfessors().forEach(p -> sb.append("  ").append(p).append('\n'));

        sb.append("Programmes (").append(programmes.size()).append("):\n");
        programmes.forEach(p -> sb.append("  ").append(p).append('\n'));

        return sb.toString();
    }
}
