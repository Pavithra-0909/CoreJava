package corejava.multithreading.foodpreparationandserving;

public class FoodPreparation2 {
	    
		int food=0;
		int count=0;
		
		synchronized void waiter(String name) throws InterruptedException {
			System.out.println(name+": Waiting for food.");
			count++;
		    notifyAll();
		while(food==0) {
			wait();
		}
		
		System.out.println(name+": Woke up. Collecting food.");
		System.out.println(name+": Serving food to Customer-"+name.charAt(name.length()-1)+".");
		}
		
		synchronized void chef() throws InterruptedException {
		while(count<3) {
		wait();
		}
		System.out.println("Chef: Preparing food...");
		food=1;
		System.out.println("Chef: Food is ready.");
		System.out.println("Chef: Notifying all waiters.");
		notifyAll();
		}
		
		public static void main(String[] args) {
			FoodPreparation2 r=new FoodPreparation2();
		    Thread t1=new Thread(()->{
		try {
		     r.waiter("Waiter-1");
		}
		catch(InterruptedException e) {
			System.out.println(e);
		}
		});
		    Thread t2=new Thread(()->{
		    	try {
		              r.waiter("Waiter-2");
		           }
		    	catch(InterruptedException e) {
		    		System.out.println(e);
		    		}
		    	});
		    Thread t3=new Thread(()->{
		    	try {
		    		r.waiter("Waiter-3");
		    		}
		    	catch(InterruptedException e) {
		    		System.out.println(e);
		    		}
		    	});
		Thread t4=new Thread(()->{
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
		
		}
}