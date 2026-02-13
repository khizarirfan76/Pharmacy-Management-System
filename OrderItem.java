public class OrderItem extends Order{
    private static int idCounter = 1;
    private int id;
    protected Medicine medicine;
    private int quantity;
    private double price;

    public OrderItem(Medicine medicine, int quantity, double price) {
        this.id = idCounter++;
        this.medicine = medicine;
        this.quantity = quantity;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}
