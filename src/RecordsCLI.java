import java.io.IOException;
import java.util.Arrays;

public class RecordsCLI {
    public static void main(String[] args) {
        if (args.length < 1) {
            printHelp();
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

        // TODO: actual implementation
        // current is just placeholder for testing (de)ser
        switch (command) {
        case "add":
            rs.addPerson(new Student(Integer.parseInt(sargs[0]), sargs[1], sargs[2], null, Integer.parseInt(sargs[4])));
            break;
        case "list":
            System.out.println(Arrays.toString(rs.getStudents().toArray()));
            System.out.println(Arrays.toString(rs.getProfessors().toArray()));
            System.out.println(Arrays.toString(rs.getModules().toArray()));
            System.out.println(Arrays.toString(rs.getProgrammes().toArray()));
            break;

        case "remove":
            if (sargs.length < 1) {
                System.out.println("Usage: remove <id>");
                break;
            }
            try {
                int id = Integer.parseInt(sargs[0]);
                boolean removed = rs.removePerson(id);
                if (removed) {
                    System.out.println("Student with ID " + id + " removed.");
                } else {
                    System.out.println("No person found with ID " + id + ".");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Not removed: " + e.getMessage());
            }
            break;


        default: // includes "help" implicitilly
            printHelp();
            break;
        }

        try {
            rs.serialize();
        } catch (IOException e) {
            printErr("could not write to file!\n" + e);
        }
    }

    private static void printHelp() {
        System.out.println("Usage: java -jar StudentRecords.java <command> [args...]");
        System.out.println("Commands: add, list, remove, help");
    }

    private static void printErr(String e) {
        System.err.println("\033[1;31mError:\033[0;31m %s\033[0m".formatted(e));
    }
}
