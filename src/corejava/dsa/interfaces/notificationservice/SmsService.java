package corejava.dsa.interfaces.notificationservice;

public class SmsService implements NotificationService{
	@Override
	public void  sendNotification(String customerName,String message) {
		System.out.println("\nSending a SMS...");
		System.out.println("Customer Name: "+customerName);
		System.out.println("Message: \n"+message);
	}

}
