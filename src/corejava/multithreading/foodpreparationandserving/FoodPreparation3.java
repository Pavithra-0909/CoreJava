package corejava.multithreading.foodpreparationandserving;

public class FoodPreparation3 {
	int food=0;
	int count=0;
	synchronized void customer(String name) throws InterruptedException {
		System.out.println(name+": Checking food availability.");
		count++;
		notifyAll();
		while(food==0) {
			System.out.println(name+": Food is unavailable. Waiting...");
			wait();
			}
		System.out.println(name+": Food is available.");
		food--;
		System.out.println(name+": Collected one food item.");
		System.out.println("Remaining food: "+food);
		}

	synchronized void chef() throws InterruptedException {
		while(count<5) {
			wait();
			}
		System.out.println("Chef: Preparing food.");
		food=food+5;
		System.out.println("Chef: Added 5 food items to counter.");
		System.out.println("Chef: Notifying all customers.");
		notifyAll();
		}
	public static void main(String[] args) {
		FoodPreparation3 r=new FoodPreparation3();
		Thread t1=new Thread(()->{
			try {
				r.customer("Customer-1");
				}
			catch(InterruptedException e) {
				System.out.println(e);
				}
			});
		Thread t2=new Thread(()->{
			try {
				r.customer("Customer-2");
				}
			catch(InterruptedException e) {
				System.out.println(e);
				}
			});
		Thread t3=new Thread(()->{
			try {
				r.customer("Customer-3");
				}
			catch(InterruptedException e) {
				System.out.println(e);
				}
			});
		Thread t4=new Thread(()->{
			try {
				r.customer("Customer-4");
				}
			catch(InterruptedException e) {
				System.out.println(e);
				}
			});
		Thread t5=new Thread(()->{
			try {
				r.customer("Customer-5");
				}
			catch(InterruptedException e) {
				System.out.println(e);
				}
			});
		Thread t6=new Thread(()->{
			try {
				r.chef();
				}
			catch(InterruptedException e) {
				System.out.println(e);
				}
			});
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		t5.start();
		t6.start();
		}
	}