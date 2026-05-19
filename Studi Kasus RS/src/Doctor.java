class Doctor extends Person implements MedicalAction {
    private String specialization;

    public Doctor(String name, String address, String phone, String specialization) {
        super(name, address, phone);
        this.specialization = specialization;
    }

    @Override
    public void diagnose() {
        System.out.println(name + " sedang mendiagnosis pasien.");
    }

    @Override
    public void createPrescription() {
        System.out.println(name + " membuat resep obat.");
    }
}