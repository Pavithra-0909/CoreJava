package corejava.dsa.defaultmethodpractice;

public class Car implements Vehicle{
	@Override
	public void start() {
		System.out.println("Car Started");
	}
	
	@Override
	public void fuelType() {
		System.out.println("Fuel Type enabled");
	}

}
