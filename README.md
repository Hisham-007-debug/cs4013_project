# cs4013_project
## Building
To build the project, run `mvn package`. On machines without Maven installed,
you can use mvn instead (with `./mvnw package` on Unix, and `mvnw.cmd package` on Windows).

The compiled Jar file will be placed at `target/StudentRecords.jar`.

## Running
The system is operated using command line arguments.

A help menu is displayed if either no arguments, or "help" is passed in.
```bash
java -jar target/StudentRecords.jar help
```

Further help for certain commands can be found by appending the relevant command to help.
```bash
java -jar target/StudentRecords.jar help add
```

Some example commands are:
```bash
java -jar target/StudentRecords.jar add student 26457288 "Brandon McAuley" 26457288@studentmail.ul.ie 121 2
java -jar target/StudentRecords.jar add professor 2 "Michael English" Michael.English@ul.ie
java -jar target/StudentRecords.jar update student 25449052 "Anton Śnieć" 25449052@studentmail.ul.ie 121 3
java -jar target/StudentRecords.jar list professor
java -jar target/StudentRecords.jar remove student 25439812
```
