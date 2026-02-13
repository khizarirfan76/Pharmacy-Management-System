class Customer extends PharmacyManager {
    private static int idCounter = 1;
    private int id;
    private String name;
    private String phone;

    public Customer(String name, String phone) {
        this.id = idCounter++;
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }
}
