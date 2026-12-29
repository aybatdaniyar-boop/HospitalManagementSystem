public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = "Not assigned";
        setSpecialization(specialization);
        setSalary(salary);
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSpecialization(String specialization) {
        if (specialization == null || specialization.isBlank()) {
            return false;
        }
        this.specialization = specialization;
        return true;
    }

    public boolean setSalary(double salary) {
        if (!isValidSalary(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    private boolean isValidSalary(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Specialization: " + specialization + ", Salary: " + salary);
    }

    @Override
    public String toString() {
        return "Doctor - " + super.toString() + ", Specialization: " + specialization
                + ", Salary: " + salary;
    }
}