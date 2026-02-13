import java.util.ArrayList;

 class Report extends PharmacyManager {
    private ArrayList<OrderItem> soldMedicines;
    protected double revenue;
    private Medicine[] remainingStock;

    public void setSoldMedicines(ArrayList<OrderItem> soldMedicines) {
        this.soldMedicines = soldMedicines;
    }



     public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public void setRemainingStock(Medicine[] remainingStock) {
        this.remainingStock = remainingStock;
    }
}
