package corejava.oop.abstraction.ottvideostreamingplatform;

public class SubscriptionMain {
	public static void main(String[] args) {
	Subscription basic = new Basic(101,"Pavithra","pavithragollapalli@gmail.com",5);
	Subscription standard = new Standard(102,"Avi","avi0707@gmail.com",1);
	Subscription premium= new Premium(103,"Pallavi","pallavi@gmail.com",15);
	
	System.out.println("----- Basic Plan User Details -----");
    basic.userlogin();
    basic.viewProfile();
    basic.monthlySubscriptionCost();
    
    System.out.println("----- Standard Plan User Details -----");
    standard.userlogin();
    standard.viewProfile();
    standard.monthlySubscriptionCost();
    
    System.out.println("----- Premium Plan User Details -----");
    premium.userlogin();
    premium.viewProfile();
    premium.monthlySubscriptionCost();
	}
}
