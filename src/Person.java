/**
 * A single {@code Person}.
 */
public class Person {
    /**
     * A full name.
     */
    protected String name;
    /**
     * A Univeristy e-mail address.
     */
    protected String email;
    /**
     * A university-unique ID.
     */
    protected final int id;

    /**
     * creates a person with a name, an email address and a unique ID.
     *
     * @param name  the person's name, which must not be null or blank
     * @param email the person's email address, which must not be null or blank and must contain "@"
     * @param id    the person's unique ID
     *
     * @throws IllegalArgumentException if the name is empty or the email is not valid
     */

    Person(String name, String email, int id) throws IllegalArgumentException {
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

    /**
     * Updates the name.
     *
     * @param name the new name
     * @throws IllegalArgumentException if name is empty or null
     */
    public void setName(String name) throws IllegalArgumentException {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty.");
        }
        this.name = name;
    }

    /**
     * Updates the e-mail.
     *
     * @param email the new e-mail
     * @throws IllegalArgumentException if e-mail is invalid
     */
    public void setEmail(String email) throws IllegalArgumentException {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("This is not a valid Email Account.");
        }
        this.email = email;
    }

    /**
     * Gets this {@code Person}'s name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets this {@code Person}'s e-mail.
     *
     * @return the e-mail
     */
    public String getEmail() {
        return email;
    }

    /**
     * Gets this {@code Person}'s ID.
     *
     * @return the ID
     */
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
