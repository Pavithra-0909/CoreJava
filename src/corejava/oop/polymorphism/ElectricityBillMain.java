package corejava.oop.polymorphism;

public class ElectricityBillMain {

	public static void main(String[] args) {
        ElectricityBill e1 = new ElectricityBill();

        e1.calculateBill(100);
        e1.calculateBill(100, 50.0);
        e1.calculateBill(100, 50.0, 5.0);

	}

}
