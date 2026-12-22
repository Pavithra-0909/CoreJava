package corejava.assignments.exceptionhandling.productinventorypractice;

public class Inventory {
	Product[] products = new Product[5];
	int count=0;

	public void addProduct(Product p) {
		if(p.price<=0 || p.quantity<0) {
			throw new  InvalidProductException("Invalid Product!");
		}
		
		for(int i=0;i<count;i++) {
			if(products[i].productId==p.productId) {
				System.out.println("Duplicate Product ID!");
                return;
			}
		}
		
		if(count==products.length) {
			System.out.println("Inventory Full!");
			return;
		}
		
		products[count]=p;
		count++;
		
		System.out.println("Product Added Successfully!");
	}
	

	public void sellProduct(int productId,int quantity) throws ProductNotFoundException, InsufficientStockException {
		for(int i=0;i<count;i++) {
			if(products[i].productId==productId) {
				if(quantity>products[i].quantity) {
					 System.out.println("Error: Insufficient Stock!");
	                 System.out.println();
	                 System.out.println("Requested Quantity: " + quantity);
	                 System.out.println("Available Quantity: " + products[i].quantity);
	                 throw new  InsufficientStockException("Insufficient Stock!");
				}
				
				products[i].quantity = products[i].quantity - quantity;
				 System.out.println("Product Sold Successfully!");
	             System.out.println();
	             System.out.println("Sold Quantity: " + quantity);
	             System.out.println("Remaining Stock: " + products[i].quantity);
	               
	             return;
			}
		}
		  throw new ProductNotFoundException("Product Not Found!");
	}
	
	void displayProducts() {

        System.out.println("\n----- Product Inventory -----");

        for (int i = 0; i < count; i++) {

            System.out.println(
                products[i].productId + "   " +
                products[i].productName + "   " +
                products[i].price + "   " +
                products[i].quantity
            );
        }
	}
}
