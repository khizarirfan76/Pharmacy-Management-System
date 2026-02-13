import java.util.Date;

 class Medicine extends PharmacyManager {
    private static int idCounter = 1;
    private int id;
    private String name;
    private int quantity;
    private double purchasedPrice;
    protected Date expiryDate;

    public Medicine(String name, int quantity, double purchasedPrice, Date expiryDate) {
        this.id = idCounter++;
        this.name = name;
        this.quantity = quantity;
        this.purchasedPrice = purchasedPrice;
        this.expiryDate = expiryDate;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void reduceQuantity(int amount) {
        if (amount <= quantity) {
            quantity -= amount;
        } else {
            System.out.println("Not enough quantity available for reduction.");
        }
    }

     public boolean isExpiringSoon() {
         // Assuming "soon" means within the next 30 days
         int daysThreshold = 30;

         // Get the current date
         Date currentDate = new Date();

         // Calculate the difference in milliseconds between the expiration date and the current date
         long timeDifference = expiryDate.getTime() - currentDate.getTime();

         // Convert the difference from milliseconds to days
         int daysDifference = (int) (timeDifference / (24 * 60 * 60 * 1000));

         // Check if the medicine is expiring soon
         return daysDifference <= daysThreshold && daysDifference >= 0;
     }
}
