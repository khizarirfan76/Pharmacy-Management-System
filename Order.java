import java.util.ArrayList;

 class Order extends PharmacyManager {
    private static int idCounter = 1;
    private int id;
    private Medicine customer;
    private ArrayList<OrderItem> items;

    public Order(Medicine customer) {
        this.id = idCounter++;
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        return total;
    }

    Order()
    {

    }
}