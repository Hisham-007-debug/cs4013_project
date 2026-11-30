

public class Module {
    private String code;
    private String name;
    private Professor moduleHead;
    private int credits;

    public Module(String code, String name, Professor moduleHead, int credits) {
        this.code = code;
        this.name = name;
        this.moduleHead = moduleHead;
        this.credits = credits;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setModuleHead(Professor moduleHead) {
        this.moduleHead = moduleHead;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Professor getModuleHead() {
        return moduleHead;
    }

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
