class Appointment {
    private int appointmentId;
    private String date;
    private String complaint;
    private String status;

    private Doctor doctor;
    private Patient patient;

    public Appointment(int appointmentId, String date,
                       String complaint, String status,
                       Doctor doctor, Patient patient) {
        this.appointmentId = appointmentId;
        this.date = date;
        this.complaint = complaint;
        this.status = status;
        this.doctor = doctor;
        this.patient = patient;
    }

    public void checkStatus() {
        System.out.println("Status pemeriksaan : " + status);
    }
}