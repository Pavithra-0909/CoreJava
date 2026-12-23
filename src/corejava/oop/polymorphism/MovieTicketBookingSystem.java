package corejava.oop.polymorphism;
//import java.util.Scanner;
public class MovieTicketBookingSystem {

	public static void main(String[] args) {
		//Scanner sc=new Scanner(System.in);
		MovieTicket mt=new MovieTicket();
		
		//System.out.println("Enter number of tickets: ");
		//int tickets=sc.nextInt();
		
		System.out.println("Tickets booked: "+mt.bookTicket(5));
		System.out.println("\nTickets booked using Subscription Plan: "+mt.bookTicket(5,false));
		System.out.println("\nTickets booked using Subscription Plan with discount: "+mt.bookTicket(5,false,20));

	}

}
