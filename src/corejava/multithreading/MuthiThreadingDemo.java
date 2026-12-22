package corejava.multithreading;

public class MuthiThreadingDemo extends Thread{
	
	public void add() {
		
		System.out.println("Hi Pavithra");
		System.out.println("Welcome");
	}
	
	public void run() {
	  add();
	}

	public static void main(String[] args) {
		MuthiThreadingDemo t1 = new MuthiThreadingDemo();
		MuthiThreadingDemo t2 = new MuthiThreadingDemo();
		t1.setName("Message 1");
		t2.setName("Message 2");
		t1.start();
		t2.start();
		
	}

}
