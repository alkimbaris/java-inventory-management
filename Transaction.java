public class Transaction {
    private int id;
    private int productId;
    private String productName;
    private String type;
    private int quantity;
    private double totalValue;
    private String date;
    
    public int getProductId() { return productId; }

    public Transaction(int id, int productId, String productName, String type, int quantity, double totalValue, String date) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.type = type;
        this.quantity = quantity;
        this.totalValue = totalValue;
        this.date = date;
    }

    public String getType() { return type; }
    public int getQuantity() { return quantity; }
    public double getTotalValue() { return totalValue; }

    @Override
    public String toString() {
        return String.format("[%d] %s | Product: %-15s | Qty: %4d | Total: %8.2f | Date: %s",
                id, type, productName, quantity, totalValue, date);
    }
}