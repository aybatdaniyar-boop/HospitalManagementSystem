public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println("Appointment: " + details);
        if (patient != null) {
            System.out.print("  ");
            patient.displayInfo();
        }
        if (doctor != null) {
            System.out.print("  ");
            doctor.displayInfo();
        }
    }
}