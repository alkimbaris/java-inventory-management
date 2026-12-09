public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String category;

    public Product(int id, String name, double price, int quantity, String category) {
        this.id = id;
        this.name = name;
        setPrice(price);
        setQuantity(quantity);
        this.category = category;
    }

    public Product(String name, double price) {
        this.id = 0;
        this.name = name;
        setPrice(price);
        this.quantity = 0;
        this.category = "Other";
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price >= 0) this.price = price;
        else this.price = 0;
    }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        if (quantity >= 0) this.quantity = quantity;
        else this.quantity = 0;
    }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-15s | Price: %8.2f | Qty: %4d | Cat: %s", 
                id, name, price, quantity, category);
    }
}