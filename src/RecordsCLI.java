import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.StreamCorruptedException;
import java.util.Arrays;

public class RecordsCLI {
    private static String dataFile = "record.bin";

    public static void main(String[] args) {
        if (args.length < 1) {
            printHelp();
            return;
        }

        String[] sargs = Arrays.copyOfRange(args, 1, args.length);
        String command = args[0].toLowerCase();

        RecordsSystem rs;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(dataFile))) {
            rs = (RecordsSystem) ois.readObject();
        } catch (StreamCorruptedException e) {
            printErr("%s is corrupt".formatted(dataFile));
            return;
        } catch (InvalidClassException e) {
            printErr("%s is an invalid class file (did the code update?)".formatted(dataFile));
            return;
        } catch (ClassNotFoundException | IOException e) {
            rs = new RecordsSystem();
        }

        switch (command) {
        case "add":
            try {
                rs.addPerson(new Student(Integer.parseInt(sargs[0]), sargs[1], sargs[2], sargs[3], Integer.parseInt(sargs[4])));
                break;
            }
            catch (IllegalArgumentException e)
            {
                System.out.println("Not added: " + e.getMessage());
            }


        case "list":
            var students = rs.getStudents();
            System.out.println(Arrays.toString(students.toArray()));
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
            var oos = new ObjectOutputStream(new FileOutputStream(dataFile));
            oos.writeObject(rs);
            oos.close();
        } catch (IOException e) {
            printErr("could not write to %s".formatted(dataFile));
        }
    }

    private static void printHelp() {
        System.out.println("Usage: java -jar StudentRecords.java <command> [args...]");
        System.out.println("Commands: add, list, remove, help");
    }

    private static void printErr(String e) {
        System.err.println("\033[1;31mError:\033[0;31m %s\0330m".formatted(e));
    }
}
