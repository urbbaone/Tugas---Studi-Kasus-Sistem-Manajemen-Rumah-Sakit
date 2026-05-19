import java.util.ArrayList;
class Prescription {
    private int prescriptionId;

    private ArrayList<Medicine> medicines = new ArrayList<>();

    public Prescription(int prescriptionId) {
        this.prescriptionId = prescriptionId;
    }

    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
        System.out.println("Obat berhasil ditambahkan.");
    }
}