import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class RecordsSystem implements Serializable {
    private Set<Person> people;
    private Set<Module> modules;
    private Set<Programme> programmes;

    public RecordsSystem() {
        people = new HashSet<Person>();
        programmes = new HashSet<Programme>();
    }

    public void addPerson(Person p) {
        people.add(p);
    }

    public Set<Programme> getProgrammes() {
        return programmes;
    }

    public Set<Student> getStudents() {
        return people
            .stream()                          // using streams since i'm familiar with rust's iterators
            .filter(p -> p instanceof Student) // only keeps items which satisfy the predicate
            .map(s -> (Student)s)              // casts all the items to the right type
            .collect(Collectors.toSet());      // turns stream back to set
    }

    public boolean removePerson(int id) {
        for (Person p : people) {
            if (p.getId() == id) {
                people.remove(p);
                return true;
            }
        }
        return false;
    }

    public Set<Professor> getProfessors() {
        return people // same as above
            .stream()
            .filter(p -> p instanceof Professor)
            .map(s -> (Professor)s)
            .collect(Collectors.toSet());
    }

    public void removeProgramme(int code){
        programmes.removeIf(prog -> prog.getCode() == code);
    }

    public boolean addProgramme(Programme programme){
        if (programmes.stream()
            .noneMatch(prog -> prog.getCode() == programme.getCode())) {
            return programmes.add(programme);
        }
        return false;
    }

    public Programme getProgramme(int code){
        return programmes.stream()
            .filter(prog -> prog.getCode() == code)
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("This " + code + " does not exist"));
    }

    public Set<Module> getModules() {
        return modules;
    }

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
