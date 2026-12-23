package corejava.oop.abstraction.ottvideostreamingplatform;

public class Standard extends Subscription{

	public Standard(int subscriberId,String customerName,String emailAddress,int subscriptionStartDate) {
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
		System.out.println("Number of Supported Devices: 3 Devices\n");	
	}
	
	@Override
	public void watchContent() {
		System.out.println("Offline Download Availability: 5 Videos\n");			
	}
	
	@Override
	public void monthlySubscriptionCost() {
		System.out.println("Monthly Subscription Cost Details: ");
		double monthlyCost=500;
		double cost=subscriptionStartDate*monthlyCost;
		System.out.println("Subscription Cost: Rs. "+cost+"\n\n");		
	}

}
