package corejava.oop.polymorphism;

public class ProductMain {

	public static void main(String[] args) {
        Product p1 = new Product("Laptop");
        Product p2 = new Product("Mobile", 20000);
        Product p3 = new Product("Shoes", 1500, "Fashion");

        p1.display();
        p2.display();
        p3.display();


	}

}
