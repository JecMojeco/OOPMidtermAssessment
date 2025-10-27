public class OTCMedicine extends Medicine implements Discountable{
    protected String medicineName;
    protected String category;
    protected int quantity;
    protected double price;

    public OTCMedicine(String medicineName, String category, int quantity, double price){
        super(medicineName, category, quantity,price);
        this.setMedicineName(medicineName);
        this.setCategory(category);
        this.setQuantity(quantity);
        this.setPrice(price);
    }

    public OTCMedicine(String medicineName, String category){
        super(medicineName, category);
        this.setMedicineName(medicineName);
        this.setCategory(category);
        this.setQuantity(1);
        this.setPrice(0.0);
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


    @Override
    public double applyDiscount() {
        if (getQuantity() > 100) {
            return getPrice() * 0.90;
        } else if (getQuantity() >= 51) {
            return getPrice() * 0.95;
        } else {
            return getPrice();
        }
    }


    @Override
    public String getMedicineName() {
        return medicineName;
    }

    @Override
    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    @Override
    public String getCategory() {
        return category;
    }

    @Override
    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public int getQuantity() {
        return quantity;
    }

    @Override
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void setPrice(double price) {
        this.price = price;
    }
}
