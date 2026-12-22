package corejava.assignments.exceptionhandling.onlineshoppingorder;

public class OnlineShoppingOrder {
	static int stock=50;
	public static void checkStock(int quantity) {
		if(quantity>stock) {
			throw new UnavailableStockException("Product of Out of Stock!");
		}
		System.out.println("Order Placed!");
	}

	public static void main(String[] args) {
		try {
			checkStock(100); 
		}catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
		

	}

}
