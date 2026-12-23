package corejava.oop.interfaces.notificationservice;

public class NotificationMain {
	public static void main(String[] args) {
	Notification email = new Email();
	email.notification();
	
	Notification sms = new Sms();
	sms.notification();
	
	Notification whatsapp = new Whatsapp();
	whatsapp.notification();

}
}
