package corejava.assignments.exceptionhandling.productinventorymanagementsystem;

public class Inventory {

    Product[] products=new Product[5];
    int count=0;

    public void addProduct(Product p) {
        if (p.price<=0 || p.quantity<0) {
            throw new InvalidProductException("Error: Invalid Product Details!");
        }

        if (count==products.length) {
            throw new InvalidProductException("Error: Inventory is Full!");
        }

        for (int i=0;i<count;i++) {
            if (products[i].productId==p.productId) {
                throw new InvalidProductException("Error: Duplicate Product ID!");
            }
        }

        products[count]=p;
        count++;

        System.out.println("Product Added Successfully!");
        System.out.println();
        System.out.println("Product ID: "+p.productId);
        System.out.println("Product Name: "+p.productName);
        System.out.println("Price: "+(int)p.price);
        System.out.println("Quantity: "+p.quantity);
    }

  
    public void sellProduct(int productId,int quantity) {

        if (quantity<=0) {
            throw new InvalidProductException("Error: Selling quantity must be positive!");
        }

        for (int i=0;i<count;i++) {
            if (products[i].productId==productId) {
                if (quantity>products[i].quantity) {
                    throw new InsufficientStockException("Error: Insufficient Stock!\n\n"
                        +"Requested Quantity: "+quantity + "\n"
                        +"Available Quantity: "+products[i].quantity);
                }

                products[i].quantity=products[i].quantity-quantity;

                System.out.println();
                System.out.println("Product Sold Successfully!");
                System.out.println();
                System.out.println("Sold Quantity: " + quantity);
                System.out.println("Remaining Stock: " + products[i].quantity);
                return;
            }
        }
        throw new ProductNotFoundException("Error: Product Not Found!");
    }

    public void displayProducts() {
        System.out.println();
        System.out.println("----- Product Inventory -----");
        for (int i=0;i<count;i++) {
            System.out.println(products[i].productId+"  "+products[i].productName + "  "+(int)products[i].price + "  "+products[i].quantity);
        }
    }
}