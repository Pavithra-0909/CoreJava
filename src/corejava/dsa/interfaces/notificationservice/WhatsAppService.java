package corejava.dsa.interfaces.notificationservice;

public class WhatsAppService implements NotificationService{
	@Override
	public void  sendNotification(String customerName,String message) {
		System.out.println("\nSending a WhatsApp Message...");
		System.out.println("Customer Name: "+customerName);
		System.out.println("Message: \n"+message);
	}
}
