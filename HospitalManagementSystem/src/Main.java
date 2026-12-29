import java.util.Locale;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Patient[] patients = new Patient[3];
    static Doctor[] doctors = new Doctor[3];
    static Department[] departments = new Department[2];
    static Appointment[] appointments = new Appointment[3];

    public static void main(String[] args) {
        scanner.useLocale(Locale.US);
        createData();
        showPolymorphism();
        showSharedReference();

        int choice = -1;
        while (choice != 0) {
            printMenu();
            if (!scanner.hasNext()) {
                break;
            }
            choice = readInt();
            switch (choice) {
                case 1 -> showPatients();
                case 2 -> showDoctors();
                case 3 -> showDepartments();
                case 4 -> showAppointments();
                case 5 -> findPerson();
                case 6 -> addCharge();
                case 7 -> payBill();
                case 8 -> updateSpecialization();
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Error: invalid menu option.");
            }
        }
    }

    static void createData() {
        patients[0] = new Patient("Aruzhan Saparova", 20, "Flu", 5000);
        patients[1] = new Patient("Daniyar Akhmetov", 45, "Migraine", 12000);
        patients[2] = new Patient();
        patients[2].setName("Alina Kim");
        patients[2].setAge(31);
        patients[2].setDiagnosis("Allergy");

        doctors[0] = new Doctor("Marat Ospanov", 50, "Cardiology", 600000);
        doctors[1] = new Doctor("Elena Petrova", 39, "Neurology", 550000);
        doctors[2] = new Doctor();
        doctors[2].setName("Timur Iskakov");
        doctors[2].setAge(34);
        doctors[2].setSpecialization("Therapy");
        doctors[2].setSalary(450000);

        departments[0] = new Department("Heart and Brain", new Doctor[]{doctors[0], doctors[1]});
        departments[1] = new Department("General Medicine", new Doctor[]{doctors[2]});

        appointments[0] = new Appointment(patients[0], doctors[2], "2027-01-11", "09:00", "101");
        appointments[1] = new Appointment(patients[1], doctors[1], "2027-01-11", "10:30", "205");
        appointments[2] = new Appointment(patients[2], doctors[0], "2027-01-12", "14:00", "310");
    }

    static void showPolymorphism() {
        System.out.println("=== All people (Person array) ===");
        Person[] people = {patients[0], patients[1], patients[2], doctors[0], doctors[1], doctors[2]};
        for (Person person : people) {
            person.displayInfo();
        }
    }

    static void showSharedReference() {
        System.out.println("\n=== Before changing specialization ===");
        appointments[0].displayInfo();
        doctors[2].setSpecialization("Family Medicine");
        System.out.println("=== After changing specialization ===");
        appointments[0].displayInfo();
    }

    static void printMenu() {
        System.out.println("\n1 - Patients   2 - Doctors   3 - Departments");
        System.out.println("4 - Appointments   5 - Find person by ID");
        System.out.println("6 - Add charge   7 - Pay bill   8 - Update specialization");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
    }


    static int readInt() {
        int value = -1;
        if (scanner.hasNextInt()) {
            value = scanner.nextInt();
        }
        skipLine();
        return value;
    }


    static double readDouble() {
        double value = -1;
        if (scanner.hasNextDouble()) {
            value = scanner.nextDouble();
        }
        skipLine();
        return value;
    }

    static void skipLine() {
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }

    static Patient findPatient(int id) {
        for (Patient patient : patients) {
            if (patient.getId() == id) {
                return patient;
            }
        }
        return null;
    }

    static Doctor findDoctor(int id) {
        for (Doctor doctor : doctors) {
            if (doctor.getId() == id) {
                return doctor;
            }
        }
        return null;
    }

    static void showPatients() {
        for (Patient patient : patients) {
            patient.displayInfo();
        }
    }

    static void showDoctors() {
        for (Doctor doctor : doctors) {
            doctor.displayInfo();
        }
    }

    static void showDepartments() {
        for (Department department : departments) {
            department.displayInfo();
        }
    }

    static void showAppointments() {
        for (Appointment appointment : appointments) {
            appointment.displayInfo();
        }
    }

    static void findPerson() {
        System.out.print("Enter ID: ");
        int id = readInt();
        Person person = findPatient(id);
        if (person == null) {
            person = findDoctor(id);
        }
        if (person == null) {
            System.out.println("Error: person not found.");
        } else {
            System.out.println(person); // calls toString()
        }
    }

    static void addCharge() {
        System.out.print("Enter patient ID: ");
        Patient patient = findPatient(readInt());
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        System.out.print("Enter amount: ");
        if (patient.addCharge(readDouble())) {
            System.out.println("Success. Balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: charge rejected.");
        }
    }

    static void payBill() {
        System.out.print("Enter patient ID: ");
        Patient patient = findPatient(readInt());
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        System.out.print("Enter amount: ");
        if (patient.payBill(readDouble())) {
            System.out.println("Success. Balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: payment rejected.");
        }
    }

    static void updateSpecialization() {
        System.out.print("Enter doctor ID: ");
        Doctor doctor = findDoctor(readInt());
        if (doctor == null) {
            System.out.println("Error: doctor not found.");
            return;
        }
        System.out.print("Enter new specialization: ");
        String text = scanner.hasNextLine() ? scanner.nextLine() : "";
        if (doctor.setSpecialization(text)) {
            System.out.println("Success. Specialization updated.");
        } else {
            System.out.println("Error: specialization cannot be blank.");
        }
    }
}