package corejava.oop.abstraction.onlinefooddeliverysystem;

public class BiryaniRestaurant extends Restaurant{
		int biryaniorderId;
		String biryaniName;
		
		public BiryaniRestaurant(String restaurantName,String location,int biryaniorderId,String biryaniName) {
			super(restaurantName,location);
			this.biryaniorderId=biryaniorderId;
			this.biryaniName=biryaniName;;
			
		}
		
		@Override
		public void prepareFood(){
			System.out.println("Your "+biryaniName+" is Preparing....\n");		
		}
		
		@Override
		public void displayRestaurantDetails() {
			super.displayRestaurantDetails();
			System.out.println("Pizza Order Id: "+biryaniorderId);
			System.out.println("Pizza Name: "+biryaniName);	
		}
}
