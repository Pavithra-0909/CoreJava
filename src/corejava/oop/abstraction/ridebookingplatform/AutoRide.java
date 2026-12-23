package corejava.oop.abstraction.ridebookingplatform;

public class AutoRide extends Ride{
	public AutoRide(String driverName, String vehicleNumber,String dropLocation,String pickUpLocation) {
		super(driverName,vehicleNumber,dropLocation,pickUpLocation);
	}
	
	@Override
	public double calculateFare() {
		double fare=40;
		return fare;	
	}
	
	@Override
	public void displayDetails() {
		super.displayDetails();
		System.out.println("Total Fare for your Auto Ride= Rs."+calculateFare()+"\n");
	}
}
