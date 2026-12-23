package corejava.oop.abstraction.onlinefooddeliverysystem;

public class Bakery extends Restaurant{
	int cakeorderId;
	String cakeName;
	
	public Bakery(String restaurantName,String location,int cakeorderId,String cakeName) {
		super(restaurantName,location);
		this.cakeorderId=cakeorderId;
		this.cakeName=cakeName;
		
	}
	
	@Override
	public void prepareFood(){
		System.out.println("Your "+cakeName+" is Preparing....\n");		
	}
	
	@Override
	public void displayRestaurantDetails() {
		super.displayRestaurantDetails();
		System.out.println("Pizza Order Id: "+cakeorderId);
		System.out.println("Pizza Name: "+cakeName);	
	}
}
