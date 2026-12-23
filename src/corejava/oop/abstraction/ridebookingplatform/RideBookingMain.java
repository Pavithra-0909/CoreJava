package corejava.oop.abstraction.ridebookingplatform;

public class RideBookingMain {

	public static void main(String[] args) {
		Ride bike = new BikeRide("Raju","TS09 AJ 1234","Uppal","Tarnaka");
		Ride auto = new AutoRide("Mohan","TS10 ZA 4321","Uppal","Tarnaka");
		Ride car = new CarRide("Vinay","TS90 RS 8621","Uppal","Tarnaka");
		
		bike.calculateFare();
		bike.displayDetails();
		
		auto.calculateFare();
		auto.displayDetails();
		
		car.calculateFare();
		car.displayDetails();
	}
}
