class PaymentDetail {
    private String detailName;
    private double cost;

    public PaymentDetail(String detailName, double cost) {
        this.detailName = detailName;
        this.cost = cost;
    }

    public void showDetail() {
        System.out.println(detailName + " : Rp" + cost);
    }
}