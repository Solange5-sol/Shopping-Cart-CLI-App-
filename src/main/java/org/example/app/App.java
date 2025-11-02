package org.example.app;
import org.example.model.Product;
import org.example.service.CartService;
import java.util.Scanner;
public class App {
    private static final Scanner sc = new Scanner(System.in);
    private static final CartService cartService = new CartService();
    public static void main(String[] args) {
        System.out.println("🛒 Welcome to the Shopping Cart App!");
        boolean running = true;

        while (running) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> addProduct();
                case "2" -> removeProduct();
                case "3" -> cartService.calculateTotal();
                case "4" -> {
                    System.out.println(" Goodbye!");
                    running = false;
                }
                default -> System.out.println("⚠ Invalid option, please try again.");
            }
        }
    }
    private static void showMenu() {
        System.out.println("\n1 Add Product");
        System.out.println("2 Remove Product");
        System.out.println("3 Calculate Total");
        System.out.println("4⃣ Exit");
        System.out.print(" Choose an option: ");
    }

    private static void addProduct() {
        System.out.print(" Product name: ");
        String name = sc.nextLine();
        System.out.print(" Price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print(" Quantity: ");
        int qty = Integer.parseInt(sc.nextLine());
        cartService.addProduct(new Product(name, price, qty));
    }

    private static void removeProduct() {
        System.out.print("🗑 Enter product ID to remove: ");
        int id = Integer.parseInt(sc.nextLine());
        cartService.removeProduct(id);
    }
}