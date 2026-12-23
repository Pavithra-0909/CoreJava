package corejava.oop.inheritance.scenarios.onlineshoppingmanagementsystem;

public class RegularOrder extends Order{
	
	final double deliveryCharge=50;
	
	public RegularOrder(int orderId,String customerName,int productId,String productName) {
		super(orderId,customerName,productId,productName);
	}
	
	@Override
	public double calculateTotalAmount() {
		return amount=(price*productQuantity)+deliveryCharge;
	}
}
