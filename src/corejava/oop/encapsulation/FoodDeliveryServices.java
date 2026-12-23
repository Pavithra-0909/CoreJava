package corejava.oop.encapsulation;

public class FoodDeliveryServices {
	private int orderId;
	private String customerName;
	private double totalAmount;
	private String orderStatus;
	
	public void setorderId(int orderId) {
		this.orderId=orderId;
	}
	
	public int getorderId() {
		return orderId;
	}
	
	public void setcustomerName(String customerName) {
		this.customerName=customerName;
	}
	public String getcustomerName() {
		return customerName;
	}

	public void settotalAmount(double totalAmount) {
		if(totalAmount>0) {
			this.totalAmount=totalAmount;
		}else {
			System.out.println("Invalid amount!");
		}
	}
	public double gettotalAmount() {
		return totalAmount;
	}
	
	public void setorderStatus(String orderStatus) {
		if(orderStatus=="Pending" || orderStatus=="Preparing" || orderStatus=="Delivered" || orderStatus=="Cancelled") {
			this.orderStatus=orderStatus;
		}else {
			System.out.println("Invalid Status!!!");
		}
	}
	public String getorderStatus() {
		return orderStatus;
	}
	
}
