package corejava.oop.abstraction.ridebookingplatform;

public abstract class Ride {
	String driverName;
	String vehicleNumber;
	String dropLocation;
	String pickUpLocation;
		
	public Ride(String driverName, String vehicleNumber,String dropLocation,String pickUpLocation) {
		this.driverName=driverName;
		this.vehicleNumber=vehicleNumber;
		this.pickUpLocation=pickUpLocation;
		this.dropLocation=dropLocation;
	}
	
	public abstract double calculateFare();
	
	public void displayDetails() {
		System.out.println("Driver Name: "+driverName);
		System.out.println("Vehicle Number: "+vehicleNumber);
		System.out.println("PickUp Location: "+pickUpLocation);
		System.out.println("Drop Location: "+dropLocation);
	}

}
