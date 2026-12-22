package corejava.dsa.methods;

public class Restaurant {
     
	public void restaurantdetails() {
		System.out.println("*****Restaurant Details******");
		System.out.println("Name: Swagath Grand");
		System.out.println("Location: Hyderabad");
		System.out.println("Category: Veg and Non-Veg");
	}
	
	public double foodbill(int quantity, double price) {
		
		return(quantity*price);
	}
	
	public double gstcalculation(int gst,double price) {
		double gst_amount=(price*gst)/100;
		double final_amount=price+gst_amount;
		return(final_amount);
	}
	
	public void restaurantavailability(boolean open) {
		if(open==true) {
			System.out.println("Restaurant is Open!");		
			}else {
				System.out.println("Restaurant is Closed!");	
			}
	}
	
	public void delivery(int code) {
		if(code==1) {
			System.out.println("Food Delivered");
		}
		if(code==0){
		    System.out.println("Food Not Delivered");
		}
	}
	
	public static void main(String[] args) {
	   

	}

}
