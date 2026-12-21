abstract class HospitalPatient {
    final int patientId;
    String patientName;
    HospitalPatient(int patientId, String patientName) {
        this.patientId = patientId;
        this.patientName = patientName;
    }
    abstract double calculateTreatmentCharge();
    void displayPatientDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Treatment Charge: " + calculateTreatmentCharge());
    }
}
class InpatientRecord extends HospitalPatient {
    int days;
    double dailyCharge;
    InpatientRecord(int id, String name, int days, double dailyCharge) {
        super(id, name);
        this.days = days;
        this.dailyCharge = dailyCharge;
    }
    @Override
    double calculateTreatmentCharge() {
        return days * dailyCharge;
    }
}
class OutpatientRecord extends HospitalPatient {
    double consultationFee;
    double medicineCharge;
    OutpatientRecord(int id, String name, double consultationFee, double medicineCharge) {
        super(id, name);
        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }
    @Override
    double calculateTreatmentCharge() {
        return consultationFee + medicineCharge;
    }
}
public class HospitalDemo {
    public static void main(String[] args) {
        InpatientRecord in = new InpatientRecord(101, "Arun", 3, 2000);
        System.out.println("INPATIENT DETAILS");
        in.displayPatientDetails();
        System.out.println();
        OutpatientRecord out = new OutpatientRecord(102, "Kumar", 500, 300);
        System.out.println("OUTPATIENT DETAILS");
        out.displayPatientDetails();
    }
}
