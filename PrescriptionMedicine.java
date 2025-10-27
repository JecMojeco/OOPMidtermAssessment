public class PrescriptionMedicine extends Medicine{
    protected String medicineName;
    protected String category;
    protected int quantity;
    protected double price;

    public PrescriptionMedicine(String medicineName, String category, int quantity, double price){
        super(medicineName, category, quantity,price);
        this.setMedicineName(medicineName);
        this.setCategory(category);
        this.setQuantity(quantity);
        this.setPrice(price);
    }

    @Override
    public double computeTotalValue() {
        return quantity * price;
    }
    @Override
    public String toString() {
        return super.toString();
    }
    @Override
    public String getStockStatus() {
        return "Stock Status: " + getQuantity();
    }


    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
