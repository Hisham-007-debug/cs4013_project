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

public class RecordsSystem {
    private Set<Person> people;
    private Set<Module> modules;
    private Set<Programme> programmes;

    public RecordsSystem() {
        people = new HashSet<>();
        programmes = new HashSet<>();
        modules = new HashSet<>();
    }

    public void addPerson(Person person) throws IllegalArgumentException {
        if (people //
                .parallelStream()
                .anyMatch(p -> p.getId() == person.getId())) {
            throw new IllegalArgumentException("duplicate person ID!");
        }
        people.add(person);
    }

    public Set<Student> getStudents() {
        return people
            .parallelStream()                  // using streams since i'm familiar with rust's iterators
            .filter(p -> p instanceof Student) // only keeps items which satisfy the predicate
            .map(s -> (Student)s)              // casts all the items to the right type
            .collect(Collectors.toSet());      // turns stream back to set
    }

    public Set<Professor> getProfessors() {
        return people //
            .parallelStream()
            .filter(p -> p instanceof Professor)
            .map(p -> (Professor)p)
            .collect(Collectors.toSet());
    }

    public Student getStudent(int id) throws IllegalArgumentException {
        return getStudents() //
            .parallelStream()
            .filter(s -> s.getId() == id)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Student %s does not exist".formatted(id)));
    }

    public Professor getProfessor(int id) throws IllegalArgumentException {
        return getProfessors() //
            .parallelStream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Professor %s does not exist".formatted(id)));
    }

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

    public void addModule(Module module) throws IllegalArgumentException {
        if (modules //
                .parallelStream()
                .anyMatch(m -> m.getCode() == module.getCode())) {
            throw new IllegalArgumentException("duplicate module code!");
        }
        modules.add(module);
    }

    public Set<Module> getModules() {
        return modules;
    }

    public Module getModule(String code) throws IllegalArgumentException {
        return modules //
            .parallelStream()
            .filter(m -> m.getCode().equals(code))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Module %s does not exist".formatted(code)));
    }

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

    public void addProgramme(Programme programme) throws IllegalArgumentException {
        if (programmes //
                .parallelStream()
                .anyMatch(prog -> prog.getCode() == programme.getCode())) {
            throw new IllegalArgumentException("duplicate programme code!");
        }
        programmes.add(programme);
    }

    public Set<Programme> getProgrammes() {
        return programmes;
    }

    public Programme getProgramme(int code) throws IllegalArgumentException {
        return programmes //
            .parallelStream()
            .filter(prog -> prog.getCode() == code)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Programme %s does not exist".formatted(code)));
    }

    public boolean removeProgramme(int code) {
        getStudents().parallelStream().forEach(s -> {
            if (s.getProgramme().getCode() == code) {
                s.enrol(null);
            }
        });
        return programmes.removeIf(prog -> prog.getCode() == code);
    }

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

    // TODO: handle some stuff being blank or non-existant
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
