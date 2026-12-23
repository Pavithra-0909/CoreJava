package corejava.oop.abstraction.ridebookingplatform;

public class CarRide extends Ride{
	public CarRide(String driverName, String vehicleNumber,String dropLocation,String pickUpLocation) {
		super(driverName,vehicleNumber,dropLocation,pickUpLocation);
	}
	
	@Override
	public double calculateFare() {
		double fare=80;
		return fare;	
	}
	
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Total Fare for your Car Ride= Rs."+calculateFare()+"\n");
	}
}
