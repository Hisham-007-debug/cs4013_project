/**
 * A {@code Professor}.
 */
public class Professor extends Person {
    /**
     * Constructs a {@code} Professor} with the given info.
     *
     * @param name full name
     * @param email university e-mail
     * @param id unique ID
     */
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
