/*
Jec Dainel D. Mojeco
BIT213L Oba
10/20/25
 */
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Pharmacy Name: ");
        String pharmacyName = sc.nextLine();

        Pharmacy pharmacy = new Pharmacy(pharmacyName);
        pharmacy.setInventory(new ArrayList<>());

        int n = 0;
        while (true) {
            System.out.print("Number of medicines: ");
            String input = sc.nextLine();
            try {
                n = Integer.parseInt(input);
                if (n > 0) {
                    break;
                } else {
                    System.out.println("Please enter a positive integer for number of medicines.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a positive integer.");
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.println("--- Medicine " + (i + 1) + " ---");

            System.out.print("Medicine Name: ");
            String medName = sc.nextLine();

            System.out.print("Category: ");
            String category = sc.nextLine();

            int quantity = 0;
            while (true) {
                System.out.print("Quantity: ");
                String qtyInput = sc.nextLine();
                try {
                    quantity = Integer.parseInt(qtyInput);
                    if (quantity >= 0) {
                        break;
                    } else {
                        System.out.println("Quantity cannot be negative. Try again.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a non-negative integer.");
                }
            }

            double price = 0.0;
            while (true) {
                System.out.print("Price: ");
                String priceInput = sc.nextLine();
                try {
                    price = Double.parseDouble(priceInput);
                    if (price >= 0) {
                        break;
                    } else {
                        System.out.println("Price cannot be negative. Try again.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a non-negative number.");
                }
            }

            String type = "";
            while (true) {
                System.out.print("Type (Prescription/OTC): ");
                type = sc.nextLine();
                if (type.equalsIgnoreCase("Prescription") || type.equalsIgnoreCase("OTC")) {
                    break;
                } else {
                    System.out.println("Invalid type. Please enter 'Prescription' or 'OTC'.");
                }
            }

            Medicine med;
            if (type.equalsIgnoreCase("Prescription")) {
                med = new PrescriptionMedicine(medName, category, quantity, price);
            } else {
                med = new OTCMedicine(medName, category, quantity, price);
            }

            pharmacy.addMedicine(med);
        }

        pharmacy.displayInventory();

        sc.close();
    }
}
