package corejava.dsa.defaultmethodpractice;

public interface Vehicle {
	void start();
	default void fuelType() {
		System.out.println("Fuel is enabled");
	}
}
