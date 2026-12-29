public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double balance) {
        super(name, age);
        this.diagnosis = "Not assigned";
        setDiagnosis(diagnosis);
        if (isValidBalance(balance)) {
            outstandingBalance = balance;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (diagnosis == null || diagnosis.isBlank()) {
            return false;
        }
        this.diagnosis = diagnosis;
        return true;
    }

    private boolean isValidBalance(double value) {
        return Double.isFinite(value) && value >= 0;
    }

    private boolean isValidAmount(double amount) {
        return Double.isFinite(amount) && amount > 0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        double newBalance = outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) {
            return false;
        }
        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidAmount(amount) || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance = outstandingBalance - amount;
        return true;
    }

    @Override
    public void displayInfo() {

        System.out.println("Patient ID: " + id + ", Name: " + getName() + ", Age: " + getAge()
                + ", Diagnosis: " + diagnosis + ", Balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient - " + super.toString() + ", Diagnosis: " + diagnosis
                + ", Balance: " + outstandingBalance;
    }
}