import java.io.*;
import java.util.Scanner;

public class FileManager {
    private static final String FILE_NAME = "inventory_data.txt";

    public static void loadFromFile(Inventory inventory) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        try (Scanner s = new Scanner(file)) {
            while (s.hasNextLine()) {
                String[] p = s.nextLine().split(",");
                if (p.length == 5) {
                    inventory.addProduct(p[1], Double.parseDouble(p[2]), Integer.parseInt(p[3]), p[4]);
                }
            }
        } catch (Exception e) {
            System.out.println("Load error.");
        }
    }

    public static void saveToFile(Inventory inventory) {
        try (PrintWriter w = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Product p : inventory.getProducts()) {
                w.println(p.getId() + "," + p.getName() + "," + p.getPrice() + "," + p.getQuantity() + "," + p.getCategory());
            }
        } catch (IOException e) {
            System.out.println("Save error.");
        }
    }
}