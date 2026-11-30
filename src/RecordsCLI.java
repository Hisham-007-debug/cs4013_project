import java.io.IOException;
import java.util.Arrays;
import java.util.Optional;

/**
 * The main entry class of the system.
 */
public class RecordsCLI {
    private RecordsCLI() {}

    /**
     * Runs the main CLI.
     *
     * @param args the raw command line; {@code args[0]} is the command name
     *             (add/update/list/remove/help) and the rest are its arguments.
     *             An empty array prints help.
     */
    public static void main(String[] args) {
        if (args.length < 1) {
            printHelp(args);
            return;
        }

        String[] sargs = Arrays.copyOfRange(args, 1, args.length);
        String command = args[0].toLowerCase();

        RecordsSystem rs;

        try {
            rs = RecordsSystem.deserialize();
        } catch (IOException e) {
            printErr("could not read from file!\n" + e);
            return;
        }

        switch (command) {
        case "add":
            try {
                String scommand = sargs[0].toLowerCase();
                String[] ssargs = Arrays.copyOfRange(sargs, 1, sargs.length);
                switch (scommand) {
                case "student":
                    if (ssargs.length != 5) {
                        printHelp(args);
                        break;
                    }
                    rs.addPerson(new Student(Integer.parseInt(ssargs[0]),
                                             ssargs[1],
                                             ssargs[2],
                                             ssargs[3].toLowerCase().equals("null") ? null : rs.getProgramme(Integer.parseInt(ssargs[3])),
                                             Integer.parseInt(ssargs[4])));
                    break;
                case "professor":
                    if (ssargs.length != 3) {
                        printHelp(args);
                        break;
                    }
                    rs.addPerson(new Professor(ssargs[1], ssargs[2], Integer.parseInt(ssargs[0])));
                    break;
                case "programme":
                    if (tryGet(ssargs, 0).orElse("").toLowerCase().equals("module")) {
                        if (ssargs.length != 5) {
                            printHelp(args);
                            break;
                        }
                        rs.getProgramme(Integer.parseInt(ssargs[1]))
                            .addModule(Integer.parseInt(ssargs[3]), Semester.Terms.fromInt(Integer.parseInt(ssargs[4])), rs.getModule(ssargs[2]));
                        break;
                    }
                    if (ssargs.length != 3) {
                        printHelp(args);
                        break;
                    }
                    rs.addProgramme(new Programme(Integer.parseInt(ssargs[0]), ssargs[1], rs.getProfessor(Integer.parseInt(ssargs[2]))));
                    break;
                case "module":
                    if (ssargs.length != 4) {
                        printHelp(args);
                        break;
                    }
                    rs.addModule(new Module(ssargs[0], ssargs[1], rs.getProfessor(Integer.parseInt(ssargs[2])), Integer.parseInt(ssargs[3])));
                    break;
                case "grade":
                    if (ssargs.length != 5) {
                        printHelp(args);
                        break;
                    }
                    rs.getStudent(Integer.parseInt(ssargs[0]))
                        .addResult(rs.getModule(ssargs[1]),
                                   new Grade(Float.parseFloat(ssargs[2]), Integer.parseInt(ssargs[3]), Semester.Terms.fromInt(Integer.parseInt(ssargs[4]))));
                    break;
                default:
                    printHelp(args);
                    break;
                }
            } catch (IndexOutOfBoundsException e) {
                printHelp(args);
            }
            break;
        case "list":
            if (sargs.length == 0) {
                for (Student s : rs.getStudents()) {
                    System.out.println(s);
                }
                for (Professor p : rs.getProfessors()) {
                    System.out.println(p);
                }
                for (Module m : rs.getModules()) {
                    System.out.println(m);
                }
                for (Programme p : rs.getProgrammes()) {
                    System.out.println(p.getCode() + " " + p.getName());
                }
                break;
            }

            /**
             * sargs is args without the first word, so for "list student" it holds just "student".
             * listType is the first word left in sargs, lowercased, and decides which case runs.
             * listArgs is anything typed after the type, and should be empty for list.
             */

            String listType = sargs[0].toLowerCase();
            String[] listArgs = Arrays.copyOfRange(sargs, 1, sargs.length);
            switch (listType) {

                /**
                 * handles "list student".
                 * if anything extra is typed after "student", the help text is printed instead.
                 * otherwise, every student is printed on its own line.
                 */
                case "student":

                if (listArgs.length != 0) {
                    printHelp(args);
                    break;
                }

                for (Student s : rs.getStudents()) {
                    System.out.println(s);
                }
                break;

                /**
                 * handles "list programme".
                 * if anything extra is typed after "programme", the help text is printed instead.
                 * otherwise, every programme is printed using its toString, which spans several lines.
                 */

            case "programme":

                if (listArgs.length != 0) {
                    printHelp(args);
                    break;
                }

                for (Programme p : rs.getProgrammes()) {
                    System.out.println(p);
                }
                break;

                /**
                 * handles "list module".
                 * if anything extra is typed after "module", the help text is printed instead.
                 * otherwise, every module is printed on its own line.
                 */

            case "module":

                if (listArgs.length != 0) {
                    printHelp(args);
                    break;
                }

                for (Module m : rs.getModules()) {
                    System.out.println(m);
                }
                break;

                /**
                 * handles "list professor".
                 * if anything extra is typed after "professor", the help text is printed instead.
                 * otherwise, every professor is printed on its own line.
                 */

            case "professor":

                if (listArgs.length != 0) {
                    printHelp(args);
                    break;
                }

                for (Professor p : rs.getProfessors()) {
                    System.out.println(p);
                }
                break;
            default:
                printHelp(args);
                break;
            }
            break;
        case "update":
            try {
                String scommand = sargs[0].toLowerCase();
                String[] ssargs = Arrays.copyOfRange(sargs, 1, sargs.length);
                switch (scommand) {
                case "student":
                    if (ssargs.length != 5) {
                        printHelp(args);
                        break;
                    }
                    try {
                        Student st = rs.getStudent(Integer.parseInt(ssargs[0]));
                        st.setName(ssargs[1]);
                        st.setEmail(ssargs[2]);
                        st.enrol(ssargs[3].toLowerCase().equals("null") ? null : rs.getProgramme(Integer.parseInt(ssargs[3])));
                        st.setYearOfStudy(Integer.parseInt(ssargs[4]));
                    } catch (IllegalArgumentException e) {
                        printErr(e.getMessage());
                    }
                    break;
                case "professor":
                    if (ssargs.length != 3) {
                        printHelp(args);
                        break;
                    }
                    try {
                        Professor p = rs.getProfessor(Integer.parseInt(ssargs[0]));
                        p.setName(ssargs[1]);
                        p.setEmail(ssargs[2]);
                    } catch (IllegalArgumentException e) {
                        printErr(e.getMessage());
                    }
                    break;
                case "programme":
                    if (ssargs.length != 3) {
                        printHelp(args);
                        break;
                    }
                    try {
                        Programme prog = rs.getProgramme(Integer.parseInt(ssargs[0]));
                        prog.setName(ssargs[1]);
                        prog.setCourseHead(rs.getProfessor(Integer.parseInt(ssargs[2])));
                    } catch (IllegalArgumentException e) {
                        printErr(e.getMessage());
                    }
                    break;
                case "module":
                    if (ssargs.length != 4) {
                        printHelp(args);
                        break;
                    }
                    try {
                        Module m = rs.getModule(ssargs[0]);
                        m.setName(ssargs[1]);
                        m.setModuleHead(rs.getProfessor(Integer.parseInt(ssargs[2])));
                        m.setCredits(Integer.parseInt(ssargs[3]));
                    } catch (IllegalArgumentException e) {
                        printErr(e.getMessage());
                    }
                    break;
                case "grade":
                    if (ssargs.length != 3) {
                        printHelp(args);
                        break;
                    }
                    try {
                        Student st = rs.getStudent(Integer.parseInt(ssargs[0]));
                        Module m = rs.getModule(ssargs[1]);
                        st.updateResult(m, Float.parseFloat(ssargs[2]));
                    } catch (IllegalArgumentException e) {
                        printErr(e.getMessage());
                    }
                    break;
                default:
                    printHelp(args);
                    break;
                }
            } catch (IndexOutOfBoundsException e) {
                printHelp(args);
            }
            break;

        case "remove":
            try {
                String scommand = sargs[0].toLowerCase();
                String[] ssargs = Arrays.copyOfRange(sargs, 1, sargs.length);
                switch (scommand) {
                case "student":
                    if (ssargs.length != 1) {
                        printHelp(args);
                        break;
                    }
                    try {
                        rs.getStudent(Integer.parseInt(ssargs[0]));
                    } catch (IllegalArgumentException e) {
                        printErr("Student does not exist");
                        break;
                    }
                    rs.removePerson(Integer.parseInt(ssargs[0]));
                    break;
                case "professor":
                    if (ssargs.length != 1) {
                        printHelp(args);
                        break;
                    }
                    try {
                        rs.getProfessor(Integer.parseInt(ssargs[0]));
                    } catch (IllegalArgumentException e) {
                        printErr("Professor does not exist");
                        break;
                    }
                    rs.removePerson(Integer.parseInt(ssargs[0]));
                    break;
                case "programme":
                    if (tryGet(ssargs, 0).orElse("").toLowerCase().equals("module")) {
                        if (ssargs.length != 3) {
                            printHelp(args);
                            break;
                        }
                        try {
                            rs.getProgramme(Integer.parseInt(ssargs[1]));
                        } catch (IllegalArgumentException e) {
                            printErr("Programme does not exist");
                            break;
                        }
                        if (!rs.getProgramme(Integer.parseInt(ssargs[1])).removeModule(ssargs[2])) {
                            printErr("Module not in programme");
                        }
                        break;
                    }
                    if (ssargs.length != 1) {
                        printHelp(args);
                        break;
                    }
                    if (!rs.removeProgramme(Integer.parseInt(ssargs[0]))) {
                        printErr("Programme does not exist");
                    }
                    break;
                case "module":
                    if (ssargs.length != 1) {
                        printHelp(args);
                        break;
                    }
                    if (!rs.removeModule(ssargs[0])) {
                        printErr("Module does not exist");
                    }
                    break;
                case "grade":
                    if (ssargs.length != 2) {
                        printHelp(args);
                        break;
                    }
                    Student s;
                    Module m;
                    try {
                        s = rs.getStudent(Integer.parseInt(ssargs[0]));
                    } catch (IllegalArgumentException e) {
                        printErr("Student does not exist");
                        break;
                    }
                    try {
                        m = rs.getModule(ssargs[0]);
                    } catch (IllegalArgumentException e) {
                        printErr("Student does not exist");
                        break;
                    }
                    if (!s.removeResult(m)) {
                        printErr("Student did not have result in module");
                    }
                    break;
                default:
                    printHelp(args);
                    break;
                }
            } catch (IndexOutOfBoundsException e) {
                printHelp(args);
            }
            break;
        case "help":
            printHelp(sargs);
            break;
        default:
            printHelp(args);
            break;
        }

        try {
            rs.serialize();
        } catch (IOException e) {
            printErr("could not write to file!\n" + e);
        }
    }

    private static <T> Optional<T> tryGet(T[] arr, int i) {
        return i < 0 || i >= arr.length ? Optional.empty() : Optional.of(arr[i]);
    }

    private static void printHelp(String[] command) {
        switch (tryGet(command, 0).orElse("").toLowerCase()) {
        case "add":
            switch (tryGet(command, 1).orElse("").toLowerCase()) {
            case "student":
                System.out.println("Usage: add student <id> <name> <email> <programme code> <year of study>");
                System.out.println("Programme code can be left out by typing \"null\"");
                System.out.println("Example: add student 12345678 \"John Doe\" 12345678@studentmail.ul.ie null 4");
                break;
            case "professor":
                System.out.println("Usage: add professor <id> <name> <email>");
                System.out.println("Example: add professor 1234 \"Jane Doe\" jane.doe@ul.ie");
                break;
            case "programme":
                System.out.println("Usage: add programme <code> <name> <course head id>");
                System.out.println("       add programme module <course code> <module code> <year> <semester>");
                System.out.println();
                System.out.println("The semesters are: 1 for Autumn, 2 for Spring, 3 for Summer");
                System.out.println();
                System.out.println("Examples: add programme 121 \"Computer Science\" 1234");
                System.out.println("          add programme module 121 CS4004 2 1");
                break;
            case "module":
                System.out.println("Usage: add module <code> <name> <module head id> <credits>");
                System.out.println("Example: add module CS4004 \"Object Oriented Development\" 1234 6");
                break;
            case "grade":
                System.out.println("Usage: add grade <student id> <module code> <grade %> <year> <semester>");
                System.out.println("Example: add grade 12345678 CS4004 71.99");
                break;
            default:
                System.out.println("Usage: add <student/professor/programme [module]/module/grade> <details...>");
                System.out.println("Try: \"help add <type>\" for more info");
                break;
            }
            break;
        case "list":
            System.out.println("Usage: list");
            System.out.println("       list <student/professor/programme/module>");
            System.out.println();
            System.out.println("With no argument, lists every student, professor, module and programme.");
            System.out.println("With a type argument, lists only records of that type.");
            System.out.println();
            System.out.println("Note: the type argument is case-insensitive and must be singular");
            System.out.println("      (\"list student\", not \"list students\").");
            System.out.println();
            System.out.println("Examples: list");
            System.out.println("          list student");
            System.out.println("          list module");
            break;
        case "remove":
            System.out.println("Usage: remove <student/professor/programme/module> <id>");
            System.out.println("       remove programme module <course code> <module code>");
            System.out.println("       remove grade <student id> <module code>");
            System.out.println();
            System.out.println("WARNING: removing programmes or modules will remove ALL references, including past grades");
            System.out.println("         if a module is no longer offered, remove \"programme module\" specifically");
            System.out.println();
            System.out.println("Examples: remove student 12345678");
            System.out.println("          remove grade 12345678 CS4004");
            break;
        case "update":
            System.out.println("Usage: update student <id> <name> <email> <programme code> <year of study>");
            System.out.println("       update professor <id> <name> <email>");
            System.out.println("       update programme <code> <name> <course head id>");
            System.out.println("       update module <code> <name> <module head id> <credits>");
            System.out.println("       update grade <student id> <module code> <grade %>");
            System.out.println();
            System.out.println("The record is identified by its id/code (which cannot be changed).");
            System.out.println("Programme code can be set to \"null\" to unenrol the student.");
            System.out.println();
            System.out.println("Examples: update student 12345678 \"John Smith\" 12345678@studentmail.ul.ie 121 3");
            System.out.println("          update grade 12345678 CS4004 82.5");
            break;
        default:
            System.out.println("Usage: java -jar StudentRecords.java <command> [args...]");
            System.out.println("Commands:");
            System.out.println(" add    - Add new data");
            System.out.println(" update - Update existing data");
            System.out.println(" list   - List data");
            System.out.println(" remove - Remove data");
            System.out.println(" help   - Help for commands");
            System.out.println("Try: \"help add\" for help about the add command");
            break;
        }
    }

    private static void printErr(String e) {
        System.err.println("\033[1;31mError:\033[0;31m %s\033[0m".formatted(e));
    }
}
