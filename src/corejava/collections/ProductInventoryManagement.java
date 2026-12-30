package corejava.collections;

import java.util.*;

public class ProductInventoryManagement {

    public static void main(String[] args) {

        // TreeSet sorts products based on Product ID
        TreeSet<Product> products = new TreeSet<Product>();

        // Adding products
        products.add(new Product(105, "Laptop", "Electronics", 55000));
        products.add(new Product(102, "Mobile", "Electronics", 20000));
        products.add(new Product(103, "Keyboard", "Accessories", 1500));
        products.add(new Product(104, "Mouse", "Accessories", 1500));
        products.add(new Product(101, "Headphones", "Electronics", 2000));

        // Duplicate Product ID with different details
        products.add(new Product(102, "Tablet", "Electronics", 30000));

        // Display unique products
        System.out.println("Products based on Product ID:");

        for (Product p : products) {
            System.out.println(p);
        }

        // Total unique products
        System.out.println("\nTotal Unique Products: " + products.size());

        // Sorting based on Price
        TreeSet<Product> priceSet = new TreeSet<Product>(new PriceComparator());

        priceSet.addAll(products);

        System.out.println("\nProducts sorted by Price:");

        for (Product p : priceSet) {
            System.out.println(p);
        }

        // Sorting based on Product Name
        TreeSet<Product> nameSet = new TreeSet<Product>(new NameComparator());

        nameSet.addAll(products);

        System.out.println("\nProducts sorted by Name:");

        for (Product p : nameSet) {
            System.out.println(p);
        }

        // Original collection remains unchanged
        System.out.println("\nOriginal Collection:");

        for (Product p : products) {
            System.out.println(p);
        }
    }
}