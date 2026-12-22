package corejava.dsa.interfaces.notificationservice;

public class EmailService implements NotificationService{
	@Override
	public void  sendNotification(String customerName,String message) {
		System.out.println("\nSending an Email...");
		System.out.println("Customer Name: "+customerName);
		System.out.println("Message: \n"+message);
	}

}
