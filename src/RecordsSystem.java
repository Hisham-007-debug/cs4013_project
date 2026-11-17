import java.io.Serializable;
import java.util.List;

public class RecordsSystem implements Serializable {
    private List<Person> people;
    private List<Programme> programmes;

    public RecordsSystem(List<Person> people, List<Programme> programmes) {
        this.people = people;
        this.programmes = programmes;
    }
}
