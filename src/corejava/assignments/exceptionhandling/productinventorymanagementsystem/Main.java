package corejava.assignments.exceptionhandling.productinventorymanagementsystem;

public class Main {

    public static void main(String[] args) {

        Inventory inv = new Inventory();

        Product p1=new Product(101,"Laptop",45000,10);
        Product p2=new Product(102,"Mouse",500,20);
        Product p3=new Product(103,"Keyboard",1200,15);

        try {
            inv.addProduct(p1);
            inv.addProduct(p2);
            inv.addProduct(p3);

            System.out.println();
            inv.sellProduct(101, 3);

            System.out.println();
            inv.sellProduct(101, 10);

        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        
        inv.displayProducts();
    }
}