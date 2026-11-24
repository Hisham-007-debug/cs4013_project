import java.io.Serializable;

public class Person implements Serializable {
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
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getId() {
        return id;
    }
    @Override
    public String toString() {
        return "%s %s (ID: %08d) <%s>".formatted(getClass().getSimpleName(), name, id, email);
    }
}
