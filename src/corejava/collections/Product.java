package corejava.collections;

public class Product implements Comparable<Product> {

    int productId;
    String productName;
    String category;
    double price;

    public Product(int productId, String productName,
                   String category, double price) {

        this.productId = productId;
        this.productName = productName;
        this.category = category;
        this.price = price;
    }

    // Sorting based on Product ID
    @Override
    public int compareTo(Product p) {

        return this.productId - p.productId;
    }

    @Override
    public String toString() {

        return "Product ID: " + productId +
               ", Name: " + productName +
               ", Category: " + category +
               ", Price: " + price;
    }
}