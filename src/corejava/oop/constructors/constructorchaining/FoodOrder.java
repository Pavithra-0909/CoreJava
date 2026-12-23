package corejava.oop.constructors.constructorchaining;

public class FoodOrder {
	int orderId;
	String restaurantName;
	String foodItem;
	String deliveryAddress;
	
	public FoodOrder(int orderId) {
		this.orderId=orderId;
		System.out.println("Food Order Started");
	}
	
	public FoodOrder(int orderId,String restaurantName) {
		this(orderId);
		this.restaurantName=restaurantName;
	}
	
	public FoodOrder(int orderId,String restaurantName,String foodItem) {
		this(orderId,restaurantName);
		this.foodItem=foodItem;
	}
	public FoodOrder(int orderId,String restaurantName,String fooditem, String deliveryAddress) {
		this(orderId,restaurantName,fooditem);
		this.deliveryAddress=deliveryAddress;
	}
	
	public void display() {
		System.out.println("Order ID: "+orderId);
		System.out.println("Restaurant: "+restaurantName);
		System.out.println("Food Item: "+foodItem);
		System.out.println("Delivery Address: "+deliveryAddress);
		
	}
	
	public static void main(String[] args) {
		FoodOrder f=new FoodOrder(101,"Swagath Grand","Paneer Butter Masala","Hyderabad");
        f.display();
	}

}
