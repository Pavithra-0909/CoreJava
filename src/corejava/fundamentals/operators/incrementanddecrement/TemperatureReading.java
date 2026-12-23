package corejava.fundamentals.operators.incrementanddecrement;

public class TemperatureReading {

	public static void main(String[] args) {
		int temperature=35;
		System.out.println("Temperature: "+temperature+"°C");
		temperature++;
		System.out.println("Temperature Increase: "+temperature+"°C");
        --temperature;
		System.out.println("Temperature Decrease: "+temperature+"°C");

	}

}
