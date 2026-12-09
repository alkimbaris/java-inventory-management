import java.util.ArrayList;

public class Category {
    private int id;
    private String name;
    private ArrayList<Product> products;

    public static final String[] CATEGORY_NAMES = {
        "Electronics", "Food", "Clothing", "Stationery", "Cleaning", "Other"
    };

    public Category(int id, String name) {
        this.id = id;
        this.name = name;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product p) {
        products.add(p);
    }

    public boolean removeProduct(int productId) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == productId) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Product> getProducts() { return products; }
    public String getName() { return name; }
    public int getId() { return id; }

    @Override
    public String toString() {
        return String.format("[%d] %s (%d products)", id, name, products.size());
    }
}