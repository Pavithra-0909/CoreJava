package corejava.assignments.exceptionhandling.productinventorypractice;

public class Main {

    public static void main(String[] args) throws InsufficientStockException {

        Inventory inv = new Inventory();

        try {

            Product p1 = new Product(101, "Laptop", 45000, 10);
            Product p2 = new Product(102, "Mouse", 500, 20);
            Product p3 = new Product(103, "Keyboard", 1200, 15);

            inv.addProduct(p1);

            System.out.println();

            System.out.println("Product ID: " + p1.productId);
            System.out.println("Product Name: " + p1.productName);
            System.out.println("Price: " + p1.price);
            System.out.println("Quantity: " + p1.quantity);

            System.out.println();

            inv.sellProduct(101, 3);

            System.out.println();

            try {
                inv.sellProduct(101, 10);
            }
            catch (InsufficientStockException e) {
                
            }

            inv.addProduct(p2);
            inv.addProduct(p3);

            inv.displayProducts();

        }
        catch (InvalidProductException | ProductNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}