package corejava.oop.inheritance.scenarios.onlineshoppingmanagementsystem;

public class Order {
	int orderId;
	String customerName;
	int productId,productQuantity;
	String productName;
	
	double price,amount;
	
	public Order(int orderId,String customerName,int productId,String productName) {
		this.orderId=orderId;
		this.customerName=customerName;
		this.productId=productId;
		this.productName=productName;
	}
	
	public double calculateTotalAmount() {
		return amount=price*productQuantity;
	}

	
}
