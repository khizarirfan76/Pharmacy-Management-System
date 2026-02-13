import java.util.Date;
import java.text.SimpleDateFormat;


public class Test {
    public static void main(String[] args) {
        // Create an instance of the PharmacyManager
        PharmacyManager pharmacyManager = new PharmacyManager();

        // Add medicines to the inventory
        pharmacyManager.addMedicine("Paracetamol", 100, 2.5, new Date());
        pharmacyManager.addMedicine("Aspirin", 50, 3.0, new Date());
        pharmacyManager.addMedicine("Ibuprofen", 75, 4.0, new Date());

        // Create a customer
        pharmacyManager.createCustomer("husnain", "1234567890");

        // Make a sale
        Medicine customer = pharmacyManager.searchMedicineByName("paracetamol");
        if (customer != null) {
            pharmacyManager.makeSale(customer, "Paracetamol", 2.5, 10);
        }

        // Generate and display a sales report
        Report salesReport = pharmacyManager.generateSalesReport();
        displaySalesReport(salesReport);

        // Display expiring medicines
        Medicine[] expiringMedicines = pharmacyManager.getExpiringMedicines();
        displayExpiringMedicines(expiringMedicines);
    }

    private static void displaySalesReport(Report salesReport) {
        System.out.println("Sales Report:");

        // Display total revenue
        System.out.println("Total Revenue: $" + salesReport.revenue);

        // Display sold medicines
        System.out.println("Sold Medicines:");
        for (OrderItem item : salesReport.getSoldMedicines()) {
            System.out.println("Medicine: " + item.medicine.getName() +
                    ", Quantity: " + item.getQuantity() +
                    ", Total Price: $" + item.getPrice());
        }
    }

    private static void displayExpiringMedicines(Medicine[] expiringMedicines) {
        System.out.println("Expiring Medicines:");

        // Display relevant information from the expiringMedicines array
        for (Medicine medicine : expiringMedicines) {
            System.out.println("Medicine: " + medicine.getName() +
                    ", Expiry Date: " + formatDate(medicine.expiryDate));
        }
    }

    // Helper method to format Date
    private static String formatDate(Date date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MM/dd/yyyy");
        return dateFormat.format(date);
    }
}
