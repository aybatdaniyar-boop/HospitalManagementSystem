public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        id = idGenerator++;
        name = "Unknown";
        age = 0;
    }

    public Person(String name, int age) {
        this();
        setName(name);
        setAge(age);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean setName(String name) {
        if (!isValidName(name)) {
            return false;
        }
        this.name = name;
        return true;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }

    private boolean isValidName(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidAge(int value) {
        return value >= 0 && value <= 120;
    }


    String getShortInfo() {
        return name + " (ID " + id + ")";
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Age: " + age;
    }
}