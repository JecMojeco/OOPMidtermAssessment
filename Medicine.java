import java.lang.reflect.Constructor;

public abstract class Medicine implements Sellable, Trackable {
    private String medicineName;
    private String category;
    private int quantity;
    private double price;

    //Constructor
    public Medicine(String medicineName, String category, int quantity, double price) {
        setMedicineName(medicineName);
        setCategory(category);
        setQuantity(quantity);
        setPrice(price);
    }

    public Medicine(String medicineName, String category) {
        setMedicineName(medicineName);
        setCategory(category);
        setQuantity(0);
        setPrice(0);
    }

    //Abstract Methods
    public abstract double computeTotalValue();


    //Concrete Methods
    public String getStockStatus() {
        return "Stock Status: " + quantity;
    }

    @Override
    public boolean isLowStock() {
        return quantity <= 10;
    }

    @Override
    public void restock(int amount) {
        if (amount > 0) {
            quantity += amount;
        }
    }

    @Override
    public String toString() {
        return "Medicine Name: " + getMedicineName() +
                ", Category: " + getCategory() +
                ", Quantity: " + getQuantity() +
                ", Price: " + getPrice() +
                "total with discount: " + computeTotalValue() +
                ", stock status: " + getStockStatus();
    }



    //Getters and Setters

    public String getMedicineName() {
        return medicineName;
    }

    public void setMedicineName(String medicineName) {
        if (medicineName == null || medicineName.isEmpty()) {
            throw new IllegalArgumentException("Medicine name cannot be empty");
        } else {
            this.medicineName = medicineName;
        }
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        if (category == null || category.isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        } else {
            this.category = category;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        } else {
            this.quantity = quantity;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        } else {
            this.price = price;
        }
    }

}
