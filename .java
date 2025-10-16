import java.util.*;

class Item {
    String name;
    int quantity;
    double price;

    Item(String name, int quantity, double price) {
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    double getTotal() {
        return quantity * price;
    }
}

public class InvoiceSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Item> items = new ArrayList<>();

        System.out.println("====== INVOICE AND TAX CALCULATION SYSTEM ======");

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            sc.nextLine(); // consume newline
            System.out.println("\nEnter details for item " + (i + 1));
            System.out.print("Item Name: ");
            String name = sc.nextLine();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            System.out.print("Unit Price: ");
            double price = sc.nextDouble();

            items.add(new Item(name, quantity, price));
        }

        double subtotal = 0;
        for (Item item : items) {
            subtotal += item.getTotal();
        }

        double taxRate = 0.15; // 15% tax
        double taxAmount = subtotal * taxRate;
        double grandTotal = subtotal + taxAmount;

        // Display Invoice
        System.out.println("\n============ INVOICE ============");
        System.out.println("Customer Name: " + customerName);
        System.out.println("---------------------------------");
        System.out.printf("%-15s %-10s %-10s %-10s\n", "Item", "Qty", "Price", "Total");
        System.out.println("---------------------------------");

        for (Item item : items) {
            System.out.printf("%-15s %-10d %-10.2f %-10.2f\n", item.name, item.quantity, item.price, item.getTotal());
        }

        System.out.println("---------------------------------");
        System.out.printf("%-25s : %.2f\n", "Subtotal", subtotal);
        System.out.printf("%-25s : %.2f\n", "Tax (15%)", taxAmount);
        System.out.printf("%-25s : %.2f\n", "Grand Total", grandTotal);
        System.out.println("=================================");
        System.out.println("Thank you for shopping with us!");
        System.out.println("=================================");

        sc.close();
    }
}
