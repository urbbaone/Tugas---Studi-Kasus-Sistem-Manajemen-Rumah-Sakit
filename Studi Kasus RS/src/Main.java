public class Main {
    public static void main(String[] args) {

        Doctor doctor = new Doctor(
                "Dr. Yudhistira ",
                "Surabaya",
                "085921509140",
                "Penyakit Dalam"
        );

        Patient patient = new Patient(
                "Ciko Alfaduta",
                "Banten",
                "08987653213",
                "P001"
        );

        Appointment appointment = new Appointment(
                1,
                "18 Mei 2026",
                "Demam",
                "Selesai",
                doctor,
                patient
        );

        Medicine medicine1 = new Medicine("Paracetamol", "3x1");
        Medicine medicine2 = new Medicine("Vitamin C", "1x1");

        Prescription prescription = new Prescription(101);
        prescription.addMedicine(medicine1);
        prescription.addMedicine(medicine2);

        Payment payment = new Payment(
                201,
                "18 Mei 2026",
                250000,
                "Lunas"
        );

        PaymentDetail detail1 = new PaymentDetail("Biaya Dokter", 150000);
        PaymentDetail detail2 = new PaymentDetail("Biaya Obat", 100000);

        payment.addPaymentDetail(detail1);
        payment.addPaymentDetail(detail2);

        PaymentService service = new PaymentService();

        doctor.getInfo();
        doctor.diagnose();
        doctor.createPrescription();

        patient.makeAppointment();

        appointment.checkStatus();

        medicine1.showMedicine();
        medicine2.showMedicine();

        detail1.showDetail();
        detail2.showDetail();

        service.processPayment(payment);
    }
}