package corejava.oop.abstraction.onlinefooddeliverysystem;

public abstract class Restaurant {
	String restaurantName;
	String location;
	
	public Restaurant(String restaurantName,String location) {
		this.restaurantName=restaurantName;
		this.location=location;
	}
	
	public abstract void prepareFood();
	
	public void displayRestaurantDetails() {
		System.out.println("Restaurant Name: "+restaurantName);
		System.out.println("Location: "+location);
		
	}
}
