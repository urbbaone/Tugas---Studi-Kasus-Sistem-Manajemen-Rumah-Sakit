import java.util.ArrayList;

class Payment {
    private int paymentId;
    private String paymentDate;
    private double totalPayment;
    private String paymentStatus;

    private ArrayList<PaymentDetail> paymentDetails = new ArrayList<>();

    public Payment(int paymentId, String paymentDate,
                   double totalPayment, String paymentStatus) {

        this.paymentId = paymentId;
        this.paymentDate = paymentDate;
        this.totalPayment = totalPayment;
        this.paymentStatus = paymentStatus;
    }

    public void addPaymentDetail(PaymentDetail detail) {
        paymentDetails.add(detail);
    }

    public void pay() {
        System.out.println("Pembayaran sebesar Rp" + totalPayment + " berhasil.");
    }
}