package corejava.assignments.exceptionhandling.railwayorflightbooking;

public class TicketBooking {
	static int availableSeats=200;
	public static void bookTicket(String selectedClass,int tickets) {
		if(tickets>availableSeats) {
			throw new UnavailableSeatsException("We're Sorry, Seats Unavailable!");
		}
		System.out.println("------Welcome to Ticket Booking!-----");
		System.out.println("\nSelected Class: "+selectedClass);
		System.out.println("Number of Tickets Booked: "+tickets);
		System.out.println("\nThank You for Visiting!");
	}

	public static void main(String[] args) {
		try {
			bookTicket("D4",2000);
		}catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
	}

}
