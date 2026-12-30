package corejava.dsa.defaultmethodpractice;

public class Truck implements Vehicle{

	@Override
	public void start() {
		System.out.println("Truck Started");
	}
	
	@Override
	public void fuelType() {
		System.out.println("Fuel Type enabled");
	}
}
