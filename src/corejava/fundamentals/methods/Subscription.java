package corejava.fundamentals.methods;

public class Subscription {
	int userId,months;
    String userName,platformName;
    String subscriptionPlan;
    double monthlyPrice;
    double subscriptionprice;
    double discount;
    double gst;
    double totalBill;
    
    public Subscription(int userId,String userName,String platformName,String subscriptionPlan,double monthlyPrice,int months) {
    	this.userId =userId; 
    	this.userName=userName;
    	this.platformName=platformName;
    	this.subscriptionPlan= subscriptionPlan;
    	this.monthlyPrice=monthlyPrice;
    	this.months=months;
    	}
    
   public double calculateSubscriptionAmount() {
	   subscriptionprice=monthlyPrice*months;
	   return  subscriptionprice;
    	
    }
   
   public double calculateDiscount() {
	   if(months>=12) {
		   discount=(subscriptionprice*20/100);
	   }else {
		   discount=0;
	   }
	   return discount;
   }
   
   public double applyGst() {
	   gst=((subscriptionprice-discount)*18)/100;
       return gst;
   }
   
   public void displayDetails() {
	   calculateSubscriptionAmount();
	   calculateDiscount();
	   applyGst();
	   
       totalBill= subscriptionprice - discount + gst;
       
	   System.out.println("\nUser ID: " + userId);
       System.out.println("User Name: " + userName);
       System.out.println("Platform Name: " + platformName);
       System.out.println("Subscription Plan: " + subscriptionPlan);
       System.out.println("Monthly Price: " + monthlyPrice);
       System.out.println("Number of Months: " + months);
       System.out.println("Subscription Amount: " + subscriptionprice);
       System.out.println("Promotional Discount: " + discount);
       System.out.println("GST after 18% applied: " + gst);
       System.out.println("Final Payable Amount: " + totalBill);
       
   }
    
   
	public static void main(String[] args) {
	Subscription s1=new Subscription(101,"Pavithra","Netflix","Premium",250,12);	
	Subscription s2=new Subscription(102,"Avi","Prime","Pro",200,5);	
	Subscription s3=new Subscription(103,"Arpitha","Hotstar","Premium",200,10);	
	
	s1.displayDetails();
	s2.displayDetails();
	s3.displayDetails();
    
	}
}

