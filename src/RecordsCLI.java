import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class RecordsCLI {
    private String CSVFile = "Record.csv";


    public static void main(String[] args) {
        if (args.length < 1) {
            printHelp();
            return;
        }

        String command = args[0].toLowerCase();

        if (command.equals("help")) {
            printHelp();
            return;
        }
        else if (command.equals("add")){

        }
    }
    private static void printHelp() {
        System.out.println("Usage: java -jar StudentRecords.java <command> [args...]");
        System.out.println("Commands: add, list, help");
    }
}

