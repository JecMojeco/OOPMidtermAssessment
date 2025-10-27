import java.util.ArrayList;

public class Pharmacy {
    private String pharmacyName;
    private ArrayList<Medicine> inventory;

    //constructor
    public Pharmacy(String pharmacyName) {
        setPharmacyName(pharmacyName);
    }

    //Methods
    public void addMedicine(Medicine med) {
        inventory.add(med);
    }

    public double computeInventoryValue() {
        double total = 0.0;
        for (Medicine medicine : inventory) {
            total += medicine.computeTotalValue();
        }
        return total;
    }


    public double computeDiscountedInventoryValue() {
        double total = 0.0;
        for (Medicine medicine : inventory) {
            if (medicine instanceof Discountable) {
                total += ((Discountable)medicine).applyDiscount();
            } else {
                total += medicine.getPrice();
            }
        }
        return total;
    }

    public double averagePricePrescription() {
        double average = 0.0;
        for (Medicine medicine : inventory) {
            if (medicine instanceof PrescriptionMedicine)
                average += medicine.getPrice();
        } return average / inventory.size();
    }

    public double averagePriceOTC() {
        double average = 0.0;
        for (Medicine medicine : inventory) {
            if (medicine instanceof OTCMedicine)
                average += medicine.getPrice();
        } return average / inventory.size();
    }



    public void displayInventory() {
        System.out.println("------PHARMACY INVENTORY SUMMARY------");
        System.out.println("Pharmacy: " + getPharmacyName());
        System.out.println("Medicine Name  |  Category  |  Qty  |  Price  |  Total value  |  Stock Status  | ");
        System.out.println("--------------------------------------------------");

        for (Medicine medicine : inventory) {
            System.out.println(medicine.toString());
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Total Inventory Value (raw): " + computeInventoryValue());
        System.out.println("Total Inventory Value (Discounted): " + computeDiscountedInventoryValue());
        System.out.println("Average Prescription Price:" + averagePricePrescription());
        System.out.println("Average Price OTC:" + averagePriceOTC());
    }


    public String getPharmacyName() {
        return pharmacyName;
    }

    public void setPharmacyName(String pharmacyName) {
        this.pharmacyName = pharmacyName;
    }

    public ArrayList<Medicine> getInventory() {
        return inventory;
    }

    public void setInventory(ArrayList<Medicine> inventory) {
        this.inventory = inventory;
    }
}
