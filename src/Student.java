import java.util.List;
import java.util.HashMap;

public class Student extends Person {
    private Programme programme;
    private int yearOfStudy;
    private HashMap<Module, Grade> results;

    public Student(int id, String name, String email, Programme programme, int yearOfStudy) {
        super(name, email, id);
        this.programme = programme;
        if (programme != null) {
            programme.enrol(this);
        }
        this.yearOfStudy = yearOfStudy;
        results = new HashMap<>();
    }

    public void setProgramme(Programme programme) {
        enrol(programme);
    }

    public void setYearOfStudy(int yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }

    // force-overwrite an existing grade
    public boolean updateResult(Module module, float grade) {
        if (!results.containsKey(module)) {
            return false;
        }
        var g = results.get(module);
        results.put(module, new Grade(grade, g.getSemester().year, g.getSemester().term));
        return true;
    }

    public Programme getProgramme() {
        return programme;
    }

    public int getYearOfStudy() {
        return yearOfStudy;
    }

    public void addResult(Module module, Grade grade) {
        results.putIfAbsent(module, grade);
    }

    public HashMap<Module, Grade> getResults() {
        return results;
    }

    public boolean removeResult(Module module) {
        return results.remove(module) != null;
    }

    public void enrol(Programme programme) {
        if (this.programme != null) {
            this.programme.removeStudent(this);
        }
        this.programme = programme;
        if (programme != null) {
            programme.enrol(this);
        }
    }

    @Override
    public String toString() {
        // TODO: replace this placeholder
        return "%08d %s <%s>".formatted(id, name, email);
    }
    /**
     * Works out the student's overall QCA across every module they have a grade for.
     * Each grade's points are weighted by the module's credits, so a module worth more
     * credits counts for more.
     *
     * @return the overall QCA, or 0 if the student has no results
     */
    public double calculateQca(){
        double totalPoints = 0;
        int totalCredits = 0;
        for (Module module : results.keySet()) {
            Grade grade = results.get(module);
            int credits = module.getCredits();
            double gradePoints = grade.getQcaPoints();
            totalPoints = totalPoints + credits * gradePoints;
            totalCredits = totalCredits + credits;
        }
        if (totalCredits == 0) {
            return 0;
        }
        return totalPoints / totalCredits;
    }
    /**
     * Works out the student's QCA for one semester, using only the modules given.
     * Modules the student has no grade for are skipped.
     *
     * @param semesterModules the modules that belong to the semester
     * @return the QCA for those modules, or 0 if the student has no grades in them
     */
    public double calculateSemesterQca(List<Module> semesterModules){
        double totalPoints = 0;
        int totalCredits = 0;
        for (Module module: semesterModules) {
            Grade grade = results.get(module);
            if(grade != null){
                int credits = module.getCredits();
                double gradePoints = grade.getQcaPoints();
                totalPoints = totalPoints + credits * gradePoints;
                totalCredits = totalCredits + credits;
            }
        }
        if (totalCredits == 0) {
            return 0;
        }
        return totalPoints / totalCredits;
    }
    /**
     * Decides whether the student can progress, based on their overall QCA.
     * A QCA of 2.0 or more means "Progress", anything lower means "Repeat".
     *
     * @return "Progress", "Repeat", or "No results" if the student has no grades yet
     */
    public String getProgressionStatus(){
        if(results.isEmpty()){
            return "No results";
        }
        double qca = calculateQca();

        if(qca >= 2.0){
            return "Progress";
        }else{
            return "Repeat";
        }
    }
}
