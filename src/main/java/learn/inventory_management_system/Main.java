package learn.inventory_management_system;

import java.util.Scanner;

/**
 * Main class providing command-line interface for the inventory system.
 * TODO: Implement a complete menu-driven CLI application.
 * <p>
 * Requirements:
 * - Menu with 6 options: Add, View, Sell, Stock, Statistics, Exit
 * - Input validation and error handling
 * - Sample data for testing
 * - User-friendly interface
 */
public class Main {

    // TODO: Declare class-level variables
    private static InventoryManager manager;
    private static Scanner scanner;

    /**
     * TODO: Implement main method
     */
    public static void main(String[] args) {
        // TODO: Initialize manager and scanner
        // Load sample data
        // Start main application loop

        manager = new InventoryManager();
        scanner = new Scanner(System.in);

        loadSampleData();

        // TODO: Implement main loop
         while (true) {
             showMenu();
             int choice = getChoice();
             handleChoice(choice);
         }

    }

    /**
     * TODO: Load sample data for testing
     */
    private static void loadSampleData() {
        // TODO: Add sample products for testing
        // Example: Books and Electronics with different prices
        manager.addProduct("B001", "Java Programming", "BOOK", 29.99, 10);
        manager.addProduct("B002", "Design Patterns", "BOOK", 35.50, 8);
        manager.addProduct("E001", "Laptop", "ELECTRONICS", 999.99, 5);
        manager.addProduct("E002", "Mouse", "ELECTRONICS", 25.99, 15);
    }

    /**
     * TODO: Display main menu options
     */
    private static void showMenu() {
        // TODO: Display formatted menu
        // 1. Add Product
        // 2. View Inventory
        // 3. Sell Product
        // 4. Add Stock
        // 5. View Statistics
        // 6. Exit
        System.out.println("1. Add Product");
        System.out.println("2. View Inventory");
        System.out.println("3. Sell Product");
        System.out.println("4. Add Stock");
        System.out.println("5. View Statistics");
        System.out.println("6. Exit");
        System.out.print("Enter choice: ");
    }

    /**
     * TODO: Get user choice with input validation
     *
     * @return user's menu choice
     */
    private static int getChoice() {
        while (true) {
            System.out.print("Enter your choice (1-6): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                if (choice >= 1 && choice <= 6) {
                    return choice;
                }

                System.out.println("Invalid choice. Enter 1-6.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }

    /**
     * TODO: Handle user menu choice
     *
     * @param choice - user's selected option
     */
    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                addProduct();
                break;

            case 2:
                manager.viewInventory();
                break;

            case 3:
                sellProduct();
                break;

            case 4:
                addStock();
                break;

            case 5:
                manager.viewStatistics();
                break;

            case 6:
                System.out.println("Goodbye!");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

    /**
     * TODO: Handle adding new product
     */
    private static void addProduct() {
        // TODO: Get product details from user input
        // Prompt for: id, name, type, price, quantity
        // Call manager.addProduct() with inputs
        System.out.print("ID: ");

        String id = scanner.nextLine();


        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Type (BOOK/ELECTRONICS): ");
        String type = scanner.nextLine();

        System.out.print("Price: ");
        double price = scanner.nextDouble();

        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        manager.addProduct(id, name, type, price, quantity);
    }

    /**
     * TODO: Handle selling product
     */
    private static void sellProduct() {
        // TODO: Get sale details from user input
        // Prompt for: product ID, quantity, discount type
        // Call manager.sellProduct() with inputs
        System.out.print("ID: ");
        String id = scanner.nextLine();

        System.out.print("Quantity: ");
        int Quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Discount Type (NONE/STUDENT/BULK): ");
        String discountType = scanner.nextLine();

        manager.sellProduct(id, Quantity, discountType);
    }

    /**
     * TODO: Handle adding stock
     */
    private static void addStock() {
        // TODO: Get stock details from user input
        // Prompt for: product ID, quantity to add
        // Call manager.addStock() with inputs
        System.out.print("Product ID: ");
        String id = scanner.nextLine();

        System.out.print("Quantity to add: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        manager.addStock(id, quantity);
    }

    // TODO: Add helper methods for input validation
    // private static String getStringInput(String prompt) { }
    // private static int getIntInput(String prompt) { }
    // private static double getDoubleInput(String prompt) { }
}