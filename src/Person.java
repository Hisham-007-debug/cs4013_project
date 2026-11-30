public class Person {
    protected String name;
    protected String email;
    protected final int id;

    public Person(String name, String email, int id) {
        this.name = name;
        this.email = email;
        this.id = id;
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty.");
        }
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("This is not a valid Email Account.");
        }
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty.");
        }
        this.name = name;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("This is not a valid Email Account.");
        }
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }
    /**
     * Returns the person as text, in the form
     * {@code ClassName Name (ID: 00001234) <email>}.
     *
     * @return a one-line description of this person
     */
    @Override
    public String toString() {
        return "%s %s (ID: %08d) <%s>".formatted(getClass().getSimpleName(), name, id, email);
    }
}
