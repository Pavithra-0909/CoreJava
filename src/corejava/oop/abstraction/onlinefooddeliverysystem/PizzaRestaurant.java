package corejava.oop.abstraction.onlinefooddeliverysystem;

public class PizzaRestaurant extends Restaurant{
	int pizzaorderId;
	String pizzaName;
	
	public PizzaRestaurant(String restaurantName,String location,int pizzaorderId,String pizzaName) {
		super(restaurantName,location);
		this.pizzaorderId=pizzaorderId;
		this.pizzaName=pizzaName;
		
	}
	
	@Override
	public void prepareFood(){
		System.out.println("Your "+pizzaName+" is Preparing....\n");		
	}
	
	@Override
	public void displayRestaurantDetails() {
		super.displayRestaurantDetails();
		System.out.println("Pizza Order Id: "+pizzaorderId);
		System.out.println("Pizza Name: "+pizzaName);	
	}
}
