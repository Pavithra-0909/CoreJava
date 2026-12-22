package corejava.dsa.interfaces.notificationservice;

public class NotificationServiceMain {
	public static void main(String[ ] args) {
	NotificationService sms = new SmsService();
	sms.sendNotification("Pavithra", "Hi, Pavithra!\nYou got a SMS.");
	
	NotificationService email = new EmailService();
	email.sendNotification("Pavithra", "Hi, Pavithra!\nYou got an Email.");
	
	NotificationService whatsApp = new WhatsAppService();
	whatsApp.sendNotification("Pavithra", "Hi, Pavithra!\nYou got a WhatsApp Message.");
	
	
	
	}
}
