package corejava.oop.encapsulation;

public class FoodDeliveryApp {

	public static void main(String[] args) {
		FoodDeliveryServices fds1=new FoodDeliveryServices();
		fds1.setorderId(101);
		System.out.println("Order Id: "+fds1.getorderId());
		fds1.setcustomerName("Pavithra");
		System.out.println("Customer Name: "+fds1.getcustomerName());
        fds1.settotalAmount(2000);
        System.out.println("Total Amount: "+fds1.gettotalAmount());
        fds1.setorderStatus("Delivered");
        System.out.println("Order Status: "+fds1.getorderStatus());
        
        FoodDeliveryServices fds2=new FoodDeliveryServices();
        fds2.setorderId(102);
		System.out.println("\nOrder Id: "+fds2.getorderId());
		fds2.setcustomerName("Arnavi");
		System.out.println("Customer Name: "+fds2.getcustomerName());
        fds2.settotalAmount(5000);
        System.out.println("Total Amount: "+fds2.gettotalAmount());
        fds2.setorderStatus("Preparing");
        System.out.println("Order Status: "+fds2.getorderStatus());
        
	}

}
