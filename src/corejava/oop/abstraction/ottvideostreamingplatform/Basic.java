package corejava.oop.abstraction.ottvideostreamingplatform;

public class Basic extends Subscription{
	
	public Basic(int subscriberId,String customerName,String emailAddress,int subscriptionStartDate) {
		super(subscriberId,customerName,emailAddress,subscriptionStartDate);
	}
	
	@Override
	public void userlogin(){
		System.out.println("User Login Details: ");
		super.userlogin();		
	}
	
	@Override
	public void viewProfile() {	
		System.out.println("Profile Details: ");
		super.viewProfile();
		System.out.println("Number of Supported Devices: 1 Device\n");	
	}
	
	@Override
	public void watchContent() {
		System.out.println("Content Details: ");
		System.out.println("Offline Download Availability: NO");			
	}
	
	@Override
	public void monthlySubscriptionCost() {
		System.out.println("Monthly Subscription Cost Details: ");
		double monthlyCost=150;
		double cost=subscriptionStartDate*monthlyCost;
		System.out.println("Subscription Cost: Rs. "+cost+"\n\n");		
	}
}
