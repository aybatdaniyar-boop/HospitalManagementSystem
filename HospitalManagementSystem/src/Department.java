public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name == null || name.isBlank()) {
            this.name = "Unknown";
        } else {
            this.name = name;
        }
        if (doctors == null) {
            this.doctors = new Doctor[0];
        } else {
            this.doctors = doctors;
        }
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                System.out.println("  " + doctor.getShortInfo() + ", " + doctor.getSpecialization());
            }
        }
    }
}