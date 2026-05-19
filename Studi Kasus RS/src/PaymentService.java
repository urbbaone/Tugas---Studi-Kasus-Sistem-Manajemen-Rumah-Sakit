class PaymentService {

    public void processPayment(Payment payment) {
        System.out.println("Memproses pembayaran...");
        payment.pay();
    }
}