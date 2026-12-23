package corejava.oop.abstraction.ridebookingplatform;

public class BikeRide extends Ride{
	
	public BikeRide(String driverName, String vehicleNumber,String dropLocation,String pickUpLocation) {
		super(driverName,vehicleNumber,dropLocation,pickUpLocation);
	}
	
	@Override
	public double calculateFare() {
		double fare=20;
		return fare;	
	}
	
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Total Fare for your Bike Ride= Rs."+calculateFare()+"\n");
	}

}
