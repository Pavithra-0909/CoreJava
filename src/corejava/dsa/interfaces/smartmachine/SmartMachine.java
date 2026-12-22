package corejava.dsa.interfaces.smartmachine;

public class SmartMachine implements Print,Scan,Fax{
	@Override
	public void print() {
		System.out.println("\nPrinting....\n");
	}
	
	@Override
	public void scan() {
		System.out.println("Scanning...\n");
	}
	
	@Override
	public void fax() {
		System.out.println("Fax....\n");
	}
	
	public static void main(String[] args) {
		SmartMachine smart= new SmartMachine();
		smart.print();
		smart.scan();
		smart.fax();
	}

	
}
