
import java.util.ArrayList;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }

    void display() {
        System.out.println(name + "  " + price + "  " + quantity
                + "  " + getTotal());
    }
}

public class Main1 {

    static ArrayList<Product> cart = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add product
    static void addProduct() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        Product p = new Product(name, price, quantity);
        cart.add(p);

        System.out.println("Product added successfully!");
    }

    // Display cart
    static void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\nProduct  Price  Quantity  Total");
        double total = 0;

        for (Product p : cart) {
            p.display();
            total += p.getTotal();
        }

        System.out.println("------------------------------");
        System.out.println("Total Cart Amount: " + total);
    }

    // Remove product
    static void removeProduct() {
        System.out.print("Enter product name to remove: ");
        String name = sc.nextLine();

        boolean found = false;

        for (int i = 0; i < cart.size(); i++) {
            if (cart.get(i).name.equalsIgnoreCase(name)) {
                cart.remove(i);
                found = true;
                System.out.println("Product removed successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }

    // Update quantity
    static void updateQuantity() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        boolean found = false;

        for (Product p : cart) {
            if (p.name.equalsIgnoreCase(name)) {
                System.out.print("Enter new quantity: ");
                p.quantity = sc.nextInt();
                sc.nextLine();

                found = true;
                System.out.println("Quantity updated successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found.");
        }
    }

    // Calculate total amount
    static void calculateTotal() {
        double total = 0;

        for (Product p : cart) {
            total += p.getTotal();
        }

        System.out.println("Total Cart Amount: " + total);
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== SHOPPING CART =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Quantity");
            System.out.println("4. Calculate Total");
            System.out.println("5. Display Cart");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    removeProduct();
                    break;

                case 3:
                    updateQuantity();
                    break;

                case 4:
                    calculateTotal();
                    break;

                case 5:
                    displayCart();
                    break;

                case 6:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
