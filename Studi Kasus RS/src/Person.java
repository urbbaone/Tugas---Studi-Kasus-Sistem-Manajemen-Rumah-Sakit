abstract class Person {
    protected String name;
    protected String address;
    protected String phone;

    public Person(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    public void getInfo() {
        System.out.println("Nama : " + name);
        System.out.println("Alamat : " + address);
        System.out.println("Telepon : " + phone);
    }
}