import java.util.ArrayList;

public class Report {
    private Inventory inventory;

    public Report(Inventory inventory) {
        this.inventory = inventory;
    }

    public void summaryReport() {
        ArrayList<Product> products = inventory.getProducts();
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        double totalValue = 0;
        int totalStock = 0;
        for (Product p : products) {
            totalStock += p.getQuantity();
            totalValue += p.getPrice() * p.getQuantity();
        }

        double averagePrice = (totalStock > 0) ? totalValue / totalStock : 0;

        System.out.println("\n--- Inventory Summary ---");
        System.out.println("Total Products: " + products.size());
        System.out.println("Total Units: " + totalStock);
        System.out.printf("Total Value: %.2f\n", totalValue);
        System.out.printf("Average Price: %.2f\n", averagePrice);
    }

    public void lowStockReport(int threshold) {
        System.out.println("\n--- Low Stock Report ---");
        for (Product p : inventory.getProducts()) {
            if (p.getQuantity() <= threshold) System.out.println(p);
        }
    }
}