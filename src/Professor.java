public class Professor extends Person {
    public Professor(String name, String email, int id) {
        super(name, email, id);
    }
    /**
     * Returns the person as text, in the form
     * {@code ClassName Name (ID: 00001234) <email>}.
     *
     * @return a one-line description of this person
     */
    @Override
    public String toString() {
        return "Professor %s (ID: %08d) <%s>".formatted(name, id, email);
    }
}
