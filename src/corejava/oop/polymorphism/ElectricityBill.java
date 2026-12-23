package corejava.oop.polymorphism;

public class ElectricityBill {
	 public void calculateBill(int units) {
	        double bill = units * 8;
	        System.out.println("Total Bill: " + bill);
	    }

	    public void calculateBill(int units, double serviceCharge) {
	        double bill = units * 8;
	        double total = bill + serviceCharge;
	        System.out.println("Final Bill: " + total);
	    }

	    public void calculateBill(int units, double serviceCharge, double tax) {
	        double bill = units * 8;
	        double total = bill + serviceCharge;
	        double finalBill = total + (total * tax / 100);

	        System.out.println("Final Amount: " + finalBill);
	    }
}
