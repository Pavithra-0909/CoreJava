package corejava.dsa.interfaces.mobilephone;

public class Mobile implements Camara,Calculator,Clock{
	@Override
	public void camara() {
		System.out.println("Mobile has a Camera.");
	}
	
	@Override
	public void calculator() {
		System.out.println("\nMobile has a Calculator.");
	}
	
	@Override
	public void clock() {
		System.out.println("\nMobile has a Clock.");
	}
	
	public static void main(String[] args) {
		Mobile m = new Mobile();
		m.camara();
		m.calculator();
		m.clock();
	
	}

}
