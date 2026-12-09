import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Report report = new Report(inventory);
        FileManager.loadFromFile(inventory);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Inventory Management System ---");
            System.out.println("1. Add Product\n2. List All Products\n3. Search Product\n4. Stock In/Out");
            System.out.println("5. Inventory Summary\n6. Low Stock Report\n7.  Sort By Name");
            System.out.println("8. Sort By Price\n9. Save and Exit");
            System.out.print("Selection: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Name: "); String name = scanner.nextLine();
                        System.out.print("Price: "); double pr = scanner.nextDouble();
                        System.out.print("Qty: "); int q = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Category: "); String cat = scanner.nextLine();
                        inventory.addProduct(name, pr, q, cat);
                    } catch (Exception e) {
                        System.out.println("Invalid format!");
                        scanner.nextLine();
                    }
                    break;
                case 2:
                    inventory.getProducts().forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Keyword: ");
                    inventory.searchByName(scanner.nextLine()).forEach(System.out::println);
                    break;
                case 4:
                    try {
                        System.out.print("ID: "); int id = scanner.nextInt();
                        System.out.print("Amt: "); int amt = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Type (IN/OUT): "); String t = scanner.nextLine().toUpperCase();
                        inventory.recordTransaction(id, amt, t, "10/05/2026");
                    } catch (Exception e) {
                        System.out.println("Error in input!");
                        scanner.nextLine();
                    }
                    break;
                case 5: report.summaryReport(); break;
                case 6:
                    try {
                        System.out.print("Threshold: ");
                        report.lowStockReport(scanner.nextInt());
                    } catch (Exception e) {
                        System.out.println("Invalid number!");
                        scanner.nextLine();
                    }
                    break;
                case 7:
                     inventory.sortByName();
                    System.out.println("Sorted by name.");
                    break;
                   
                case 8:
                    inventory.sortByPrice();
                    System.out.println("Sorted by price.");
                    break;
                default: System.out.println("Invalid selection!");
                  
                case 9:
                     FileManager.saveToFile(inventory);
                    running = false;
                    break;
                   
            }
        }
        scanner.close();
    }
}