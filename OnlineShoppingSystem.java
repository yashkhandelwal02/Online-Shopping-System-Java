import java.util.*;

class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}

public class OnlineShoppingSystem {

    static ArrayList<Product> catalog = new ArrayList<>();
    static ArrayList<Product> cart = new ArrayList<>();
    static Stack<Product> recentlyViewed = new Stack<>();

    static void displayCatalog() {
        System.out.println("\nProduct Catalog:");
        for (Product p : catalog) {
            System.out.println(p.id + " - " + p.name + " - ₹" + p.price);
        }
    }

    static void viewProduct(int id) {
        for (Product p : catalog) {
            if (p.id == id) {
                System.out.println("Viewing: " + p.name + " ₹" + p.price);
                recentlyViewed.push(p);
                return;
            }
        }
        System.out.println("Product not found");
    }

    static void addToCart(int id) {
        for (Product p : catalog) {
            if (p.id == id) {
                cart.add(p);
                System.out.println(p.name + " added to cart.");
                return;
            }
        }
        System.out.println("Product not found.");
    }

    static void removeFromCart(int id) {
        Iterator<Product> iterator = cart.iterator();

        while (iterator.hasNext()) {
            Product p = iterator.next();
            if (p.id == id) {
                iterator.remove();
                System.out.println(p.name + " removed from cart.");
                return;
            }
        }

        System.out.println("Product not in cart.");
    }

    static void showCart() {
        double total = 0;

        System.out.println("\nShopping Cart:");

        if(cart.isEmpty()){
            System.out.println("Cart is empty.");
            return;
        }

        for (Product p : cart) {
            System.out.println(p.name + " - ₹" + p.price);
            total += p.price;
        }

        System.out.println("Total Bill = ₹" + total);
    }

    static void showRecentlyViewed() {
        System.out.println("\nRecently Viewed Products:");

        if(recentlyViewed.isEmpty()){
            System.out.println("No products viewed yet.");
            return;
        }

        for (int i = recentlyViewed.size() - 1; i >= 0; i--) {
            Product p = recentlyViewed.get(i);
            System.out.println(p.name + " - ₹" + p.price);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Product Catalog (20 Products)
        catalog.add(new Product(1, "Laptop", 60000));
        catalog.add(new Product(2, "Smartphone", 25000));
        catalog.add(new Product(3, "Headphones", 3000));
        catalog.add(new Product(4, "Smart Watch", 5000));
        catalog.add(new Product(5, "Tablet", 20000));
        catalog.add(new Product(6, "Bluetooth Speaker", 2500));
        catalog.add(new Product(7, "Gaming Mouse", 1500));
        catalog.add(new Product(8, "Keyboard", 1200));
        catalog.add(new Product(9, "Monitor", 15000));
        catalog.add(new Product(10, "External Hard Disk", 4500));
        catalog.add(new Product(11, "USB Flash Drive", 800));
        catalog.add(new Product(12, "Printer", 9000));
        catalog.add(new Product(13, "Webcam", 2000));
        catalog.add(new Product(14, "Power Bank", 1800));
        catalog.add(new Product(15, "Router", 3000));
        catalog.add(new Product(16, "Smart TV", 45000));
        catalog.add(new Product(17, "Digital Camera", 35000));
        catalog.add(new Product(18, "Gaming Console", 40000));
        catalog.add(new Product(19, "VR Headset", 22000));
        catalog.add(new Product(20, "Microphone", 3500));

        int choice;

        do {

            System.out.println("\n===== Online Shopping System =====");
            System.out.println("1. View Product Catalog");
            System.out.println("2. View Product");
            System.out.println("3. Add to Cart");
            System.out.println("4. Remove from Cart");
            System.out.println("5. Show Cart");
            System.out.println("6. Recently Viewed Products");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayCatalog();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    viewProduct(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Product ID: ");
                    addToCart(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Product ID: ");
                    removeFromCart(sc.nextInt());
                    break;

                case 5:
                    showCart();
                    break;

                case 6:
                    showRecentlyViewed();
                    break;

                case 7:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 7);
    }
}