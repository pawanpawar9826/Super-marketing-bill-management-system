import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.File;

// Class representing a product
class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
}

// Class representing a shopping cart
class ShoppingCart {
    private List<Product> items;
    private double discount;

    public ShoppingCart() {
        items = new ArrayList<>();
        discount = 0.0;
    }

    public void addItem(Product product) {
        items.add(product);
    }

    public void removeItem(int index) {
        items.remove(index);
    }

    public double calculateTotal() {
        double total = 0;
        for (Product item : items) {
            total += item.getPrice() * item.getQuantity();
        }
        total -= discount;
        return total;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void printInvoice() {
        System.out.println("----------- INVOICE -----------");
        for (int i = 0; i < items.size(); i++) {
            Product item = items.get(i);
            System.out.println(
                    (i + 1) + ". " + item.getName() + "\t$" + item.getPrice() + "\tQty: " + item.getQuantity());
        }
        System.out.println("-------------------------------");
        System.out.println("Total: $" + calculateTotal());
        System.out.println("Discount: $" + discount);
        System.out.println("-------------------------------");
    }

    public int getCartSize() {
        return items.size();
    }

    public Product getItem(int i) {
        return items.get(i);
    }

    // Save the invoice to a unique file
    public void saveInvoiceToFile() {
        String fileName = "invoice_" + System.currentTimeMillis() + ".txt";
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("----------- INVOICE -----------\n");
            for (int i = 0; i < items.size(); i++) {
                Product item = items.get(i);
                writer.write((i + 1) + ". " + item.getName() + "\t$" + item.getPrice() + "\tQty: " + item.getQuantity()
                        + "\n");
            }
            writer.write("-------------------------------\n");
            writer.write("Total: $" + calculateTotal() + "\n");
            writer.write("Discount: $" + discount + "\n");
            writer.write("-------------------------------\n");
            System.out.println("Invoice saved to file: " + new File(fileName).getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to save invoice to file: " + e.getMessage());
        }
    }
}

// Main class representing the Supermarket Billing System
public class SupermarketBillingSystem {
    private static Scanner scanner = new Scanner(System.in);
    private static ShoppingCart cart = new ShoppingCart();

    public static void main(String[] args) {
        showMenu();
    }

    private static void showMenu() {
        int choice;
        do {
            System.out.println("------ Supermarket Billing System ------");
            System.out.println("1. Add item to cart");
            System.out.println("2. Remove item from cart");
            System.out.println("3. View cart");
            System.out.println("4. Apply discount");
            System.out.println("5. Generate invoice");
            System.out.println("6. Download invoice");
            System.out.println("7. Exit");
            System.out.println("----------------------------------------");
            System.out.print("Enter your choice: ");
            choice = getIntInput();

            switch (choice) {
                case 1:
                    addItemToCart();
                    break;
                case 2:
                    removeItemFromCart();
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    applyDiscount();
                    break;
                case 5:
                    generateInvoice();
                    break;
                case 6:
                    downloadInvoice();
                    break;
                case 7:
                    System.out.println("Thank you for using the Supermarket Billing System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        } while (choice != 7);
    }

    private static void addItemToCart() {
        scanner.nextLine(); // Clear buffer
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();
        System.out.print("Enter price: ");
        double price = getDoubleInput();
        System.out.print("Enter quantity: ");
        int quantity = getIntInput();

        Product product = new Product(name, price, quantity);
        cart.addItem(product);

        System.out.println("Item added to cart!");
    }

    private static void removeItemFromCart() {
        System.out.print("Enter item number to remove: ");
        int index = getIntInput();

        if (index >= 1 && index <= cart.getCartSize()) {
            cart.removeItem(index - 1);
            System.out.println("Item removed from cart!");
        } else {
            System.out.println("Invalid item number.");
        }
    }

    private static void viewCart() {
        if (cart.getCartSize() > 0) {
            System.out.println("------ Cart Items ------");
            for (int i = 0; i < cart.getCartSize(); i++) {
                Product item = cart.getItem(i);
                System.out.println(
                        (i + 1) + ". " + item.getName() + "\t$" + item.getPrice() + "\tQty: " + item.getQuantity());
            }
            System.out.println("------------------------");
            System.out.println("Total: $" + cart.calculateTotal());
            System.out.println("------------------------");
        } else {
            System.out.println("Cart is empty.");
        }
    }

    private static void applyDiscount() {
        System.out.print("Enter discount amount: ");
        double discount = getDoubleInput();
        cart.setDiscount(discount);
        System.out.println("Discount applied!");
    }

    private static void generateInvoice() {
        if (cart.getCartSize() > 0) {
            cart.printInvoice();
        } else {
            System.out.println("Cart is empty. Cannot generate invoice.");
        }
    }

    private static void downloadInvoice() {
        if (cart.getCartSize() > 0) {
            cart.saveInvoiceToFile();
            System.out.print("Do you want to clear the cart after saving? (y/n): ");
            char choice = scanner.next().toLowerCase().charAt(0);
            if (choice == 'y') {
                cart = new ShoppingCart();
                System.out.println("Cart cleared.");
            }
        } else {
            System.out.println("Cart is empty. Cannot download invoice.");
        }
    }

    // Helper methods to safely get inputs
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    private static double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid number: ");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
