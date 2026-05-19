class Medicine {
    private String medicineName;
    private String dosage;

    public Medicine(String medicineName, String dosage) {
        this.medicineName = medicineName;
        this.dosage = dosage;
    }

    public void showMedicine() {
        System.out.println("Obat : " + medicineName);
        System.out.println("Dosis : " + dosage);
    }
}