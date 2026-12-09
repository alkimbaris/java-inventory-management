import java.util.ArrayList;
import java.util.Comparator;

public class Inventory {
    private ArrayList<Product> products;
    private ArrayList<Transaction> transactions;
    private ArrayList<Category> categories;
    private int nextProductId = 1;
    private int nextTransactionId = 1;

    public Inventory() {
        this.products = new ArrayList<>();
        this.transactions = new ArrayList<>();
        this.categories = new ArrayList<>();
        initializeCategories();
    }

    private void initializeCategories() {
        for (int i = 0; i < Category.CATEGORY_NAMES.length; i++) {
            categories.add(new Category(i + 1, Category.CATEGORY_NAMES[i]));
        }
    }

    public void addProduct(String name, double price, int quantity, String categoryName) {
        if (price < 0 || quantity < 0) return;
        Product p = new Product(nextProductId++, name, price, quantity, categoryName);
        products.add(p);
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(categoryName)) {
                c.addProduct(p);
            }
        }
    }

    public boolean removeProduct(int id) {
        Product p = searchById(id);
        if (p != null) {
            for (Category c : categories) {
                c.removeProduct(id);
            }
            products.remove(p);
            return true;
        }
        return false;
    }

    public Product searchById(int id) {
        for (Product p : products) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public ArrayList<Product> searchByName(String keyword) {
        ArrayList<Product> result = new ArrayList<>();
        for (Product p : products) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(p);
            }
        }
        return result;
    }

    public void recordTransaction(int productId, int qty, String type, String date) {
        if (qty <= 0) return;
        Product p = searchById(productId);
        if (p != null) {
            if (type.equals("IN")) {
                p.setQuantity(p.getQuantity() + qty);
            } else {
                if (p.getQuantity() >= qty) {
                    p.setQuantity(p.getQuantity() - qty);
                } else {
                    return;
                }
            }
            transactions.add(new Transaction(nextTransactionId++, productId, p.getName(), type, qty, qty * p.getPrice(), date));
        }
    }

    public void sortByName() { products.sort(Comparator.comparing(Product::getName)); }
    public void sortByPrice() { products.sort(Comparator.comparingDouble(Product::getPrice)); }
    public ArrayList<Product> getProducts() { return products; }
}