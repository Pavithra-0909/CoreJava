package corejava.oop.abstraction.onlinefooddeliverysystem;

public class PreparationMain {

	public static void main(String[] args) {
		Restaurant pizza=new PizzaRestaurant("Dominos","Ecil",1,"Paneer Paprika");
		Restaurant biryani=new BiryaniRestaurant("Paradise","AS Rao Nagar",10,"Panner Biryani");
		Restaurant cake=new BiryaniRestaurant("KS Bakers","Secundrabad",5,"Pineapple Cake");
		
		pizza.displayRestaurantDetails();
		pizza.prepareFood();
		
		biryani.displayRestaurantDetails();
		biryani.prepareFood();
				
		cake.displayRestaurantDetails();
		cake.prepareFood();
	}

}
