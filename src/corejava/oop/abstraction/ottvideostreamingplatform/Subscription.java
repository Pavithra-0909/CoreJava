package corejava.oop.abstraction.ottvideostreamingplatform;

public abstract class Subscription {
	int subscriberId;
	String customerName;
	String emailAddress;
	int subscriptionStartDate;
	
	
	public Subscription(int subscriberId,String customerName,String emailAddress,int subscriptionStartDate) {
		this.subscriberId=subscriberId;
		this.customerName=customerName;
		this.emailAddress=emailAddress;
		this.subscriptionStartDate=subscriptionStartDate;
	}
	
	public void userlogin() {
		System.out.println("Subcriber ID: "+subscriberId);
		System.out.println("Name: "+customerName+"\n");		
	}
	public void viewProfile()
	{
		System.out.println("Name: "+customerName);	
		System.out.println("Email Address: "+emailAddress);	
		System.out.println("Subscription Start Date: "+subscriptionStartDate);
	}
	public abstract void watchContent();
	
	public abstract void monthlySubscriptionCost();	
}
