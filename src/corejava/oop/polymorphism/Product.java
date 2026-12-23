package corejava.oop.polymorphism;

public class Product {
	 String productName;
	    double price;
	    String category;

	    public Product(String productName) {
	        this.productName = productName;
	    }

	    public Product(String productName, double price) {
	        this.productName = productName;
	        this.price = price;
	    }

	    public Product(String productName, double price, String category) {
	        this.productName = productName;
	        this.price = price;
	        this.category = category;
	    }

	    public void display() {
	        System.out.println("Product Name: " + productName);
	        System.out.println("Price: " + price);
	        System.out.println("Category: " + category);
	        System.out.println("----------------");
	    }
}
