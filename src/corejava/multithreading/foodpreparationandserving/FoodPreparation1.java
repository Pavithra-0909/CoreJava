package corejava.multithreading.foodpreparationandserving;

public class FoodPreparation1 {
	
		int food=0;
		
		synchronized void waiter() throws InterruptedException {
			System.out.println("Waiter: Received customer order.");
			
			while(food==0) {
				System.out.println("Waiter: Food is not ready. Waiting...");
		         wait();
		}
			System.out.println("Waiter: Received notification.");
		    System.out.println("Waiter: Serving food to customer.");
		    System.out.println("Customer: Enjoying the food.");
		}
		synchronized void chef() {
			System.out.println("Chef: Started preparing food.");
		    food=1;
		    System.out.println("Chef: Food preparation completed.");
		    System.out.println("Chef: Notifying waiter.");
		    notify();
		}
		
		public static void main(String[] args) {
			FoodPreparation1 r=new FoodPreparation1();
		    Thread t1=new Thread(()->{
		    try {
		    	r.waiter();
		     }
		    catch(InterruptedException e) {
		    	System.out.println(e);
		     }
		    });
		    Thread t2=new Thread(()->{
		    try {
		    	Thread.sleep(1000);
		     }
		     catch(InterruptedException e) {
		       System.out.println(e);
		      
		     }
		      r.chef();
		     });
		     t1.start();
		     t2.start();
		     }
		}