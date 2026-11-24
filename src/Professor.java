public class Professor extends Person {
    public Professor(String name, String email, int id) {
        super(name, email, id);
    }
    @Override
    public String toString() {
        return "Professor %s (ID: %08d) <%s>".formatted(name, id, email);
    }
}
