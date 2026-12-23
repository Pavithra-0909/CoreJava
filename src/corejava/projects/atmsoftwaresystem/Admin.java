package corejava.projects.atmsoftwaresystem;

public class Admin extends User {

	private final String ADMIN_PIN="1234";

	public boolean login(String enteredPin) {
		return ADMIN_PIN.equals(enteredPin);
	}

	@Override
	public void showMenu() {
		System.out.println("\n===== ADMIN MENU =====");
		System.out.println("1.View All Accounts");
		System.out.println("2.Delete Account");
		System.out.println("3.Logout");
	}
}
