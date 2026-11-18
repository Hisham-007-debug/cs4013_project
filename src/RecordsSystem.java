import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

public class RecordsSystem implements Serializable {
    private Set<Person> people;
    private Set<Programme> programmes;

    public RecordsSystem() {
        people = new HashSet<Person>();
        programmes = new HashSet<Programme>();
    }
}
