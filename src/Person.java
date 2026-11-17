public class Person {
    private String name;
    private String email;
    private final int personId;

    protected Person(String name, String email, int personId){
        this.name = name;
        this.email = email;
        this.personId = personId;
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Name must not be empty.");
        }
        if (email == null || email.isBlank() || !email.contains("@")){
            throw new IllegalArgumentException("This is not a valid Email Account.");
        }
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }

    public int getId(){
        return personId;
    }
}