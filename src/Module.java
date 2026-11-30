/**
 * A university {@code Module}.
 */
public class Module {
    private String code;
    private String name;
    private Professor moduleHead;
    private int credits;

    /**
     * Constructs a module with its relevant details.
     *
     * @param code the {@code Module} code, such as CS4013
     * @param name the name of the {@code module}, such as Object Oriented Development
     * @param moduleHead the head lecturer of the {@code Module}
     * @param credits how many credits the {@code Module} awards
     */
    public Module(String code, String name, Professor moduleHead, int credits) {
        this.code = code;
        this.name = name;
        this.moduleHead = moduleHead;
        this.credits = credits;
    }

    /**
     * Updates the name of the {@code Module}.
     *
     * @param name the new name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Updates the head of the {@code Module}.
     *
     * @param moduleHead the new head
     */
    public void setModuleHead(Professor moduleHead) {
        this.moduleHead = moduleHead;
    }

    /**
     * Updates the worth of the {@code Module}.
     *
     * @param credits the new value
     */
    public void setCredits(int credits) {
        this.credits = credits;
    }

    /**
     * Gets the {@code Module}'s code.
     *
     * @return the code
     */
    public String getCode() {
        return code;
    }

    /**
     * Gets the {@code Module}'s name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the {@code Module}'s head.
     *
     * @return the head
     */
    public Professor getModuleHead() {
        return moduleHead;
    }

    /**
     * Gets the {@code Module}'s credit value.
     *
     * @return the value
     */
    public int getCredits() {
        return credits;
    }

    /**
     * Returns the module as a short one-line description.
     *
     * @return the module code, name, credits and modulehead
     */
    @Override
    public String toString() {
        return "%s %s (%d credits) - Module Head: %s".formatted(code, name, credits, moduleHead);
    }
}
