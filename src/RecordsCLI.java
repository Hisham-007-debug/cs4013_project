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

        String command = args[0].toLowerCase();
        RecordsSystem rs;
        try {
            var ois = new ObjectInputStream(new FileInputStream(dataFile));
            rs = (RecordsSystem)ois.readObject();
            ois.close();
        } catch (StreamCorruptedException e) {
            System.err.println("%s is corrupt".formatted(dataFile));
            return;
        } catch (InvalidClassException e) {
            System.err.println("%s is an invalid class file (did the code update?)".formatted(dataFile));
            return;
        } catch (ClassNotFoundException | IOException e) {
            rs = new RecordsSystem();
        }

        // TODO: actual implementation
        // current is just placeholder for testing (de)ser
        switch (command) {
        case "add":
            var sargs = Arrays.copyOfRange(args, 1, 4);
            rs.addPerson(new Student(Integer.parseInt(sargs[0]), sargs[1], sargs[2], null, 1));
            break;
        case "list":
            var students = rs.getStudents();
            System.out.println(Arrays.toString(students.toArray()));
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
            System.err.println("Could not write to %s!!".formatted(dataFile));
        }
    }
    private static void printHelp() {
        System.out.println("Usage: java -jar StudentRecords.java <command> [args...]");
        System.out.println("Commands: add, list, help");
    }
}
