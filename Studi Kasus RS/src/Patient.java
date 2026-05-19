class Patient extends Person {
    private String patientNumber;

    public Patient(String name, String address, String phone, String patientNumber) {
        super(name, address, phone);
        this.patientNumber = patientNumber;
    }

    public void makeAppointment() {
        System.out.println(name + " membuat janji pemeriksaan.");
    }
}