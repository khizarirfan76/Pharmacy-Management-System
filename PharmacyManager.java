import java.util.ArrayList;
import java.util.Date;

public class PharmacyManager {
    private ArrayList<Medicine> inventory;
    private ArrayList<Customer> customers;
    private ArrayList<Order> sales;

    public PharmacyManager() {
        inventory = new ArrayList<>();
        customers = new ArrayList<>();
        sales = new ArrayList<>();
    }

    public void addMedicine(String name, int quantity, double purchasedPrice, Date expiryDate) {
        Medicine medicine = new Medicine(name, quantity, purchasedPrice, expiryDate);
        inventory.add(medicine);
        System.out.println("Medicine added to inventory: " + medicine.getName());
    }

    public void createCustomer(String name, String phone) {
        Customer customer = new Customer(name, phone);
        customers.add(customer);
        System.out.println("Customer created: " + customer.getName());
    }

    public void makeSale(Medicine customer, String medicineName, double price, int quantity) {
        Order order = new Order(customer);
        Medicine medicine = searchMedicineByName(medicineName);
        if (medicine != null && medicine.getQuantity() >= quantity) {
            OrderItem item = new OrderItem(medicine, quantity, price);
            order.addItem(item);
            sales.add(order);
            // Update inventory
            medicine.reduceQuantity(quantity);
            System.out.println("Sale successful. Total: $" + order.calculateTotal());
        } else {
            System.out.println("Medicine not available in the required quantity.");
        }
    }

    public ArrayList<OrderItem> getSoldMedicines() {
        // Implement logic to fetch and return sold medicines data
        // Assuming you have a list of sales records with associated order items
        ArrayList<OrderItem> soldMedicines = new ArrayList<>();
        for (Order sale : sales) {
            soldMedicines.addAll(sale.getItems());
        }
        return soldMedicines;
    }

    private double calculateTotalRevenue(ArrayList<OrderItem> soldMedicines) {
        double totalRevenue = 0;
        for (OrderItem item : soldMedicines) {
            totalRevenue += item.getPrice() * item.getQuantity();
        }
        return totalRevenue;
    }
    public Report generateSalesReport() {
        // Logic to get sold medicines
        ArrayList<OrderItem> soldMedicines = getSoldMedicines();

        // Logic to calculate total revenue from sold medicines
        double revenue = calculateTotalRevenue(soldMedicines);

        // Get the remaining stock of expiring medicines
        Medicine[] expiringMedicines = getExpiringMedicines();

        // Create and populate the sales report
        Report report = new Report();
        report.setSoldMedicines(soldMedicines);
        report.setRevenue(revenue);
        report.setRemainingStock(expiringMedicines);

        return report;
    }
    public void saveCustomerRecord(Customer customer) {
        // Implement logic to save customer records
        System.out.println("Customer record saved: " + customer.getName());
    }

    public void saveSalesRecord(Order order) {
        // Implement logic to save sales records
        System.out.println("Sales record saved. Order ID: " + order.getId());
    }

    public Medicine[] getExpiringMedicines() {
        // Implement logic to return expiring medicines
        ArrayList<Medicine> expiringMedicines = new ArrayList<>();
        for (Medicine medicine : inventory) {
            if (medicine.isExpiringSoon()) {
                expiringMedicines.add(medicine);
            }
        }
        return expiringMedicines.toArray(new Medicine[0]);
    }

    public Medicine searchMedicineByName(String name) {
        // Implement logic to search for medicine by name
        for (Medicine medicine : inventory) {
            if (medicine.getName().equalsIgnoreCase(name)) {
                return medicine;
            }
        }
        return null; // Not found
    }
}
