package corejava.oop.polymorphism;

public class MovieTicket {
	 int tickets;
	  int ticketPrice;  
	  double finalTicketPrice;
	  double discountAmount;
	
	  /*public void  settickets(int tickets) {
		  if(tickets>0) {
		  this.tickets=tickets;
		  }else {
			  System.out.println("Invalid Tickets!!!");
		  }
	  }*/
	  
      public double bookTicket(int tickets) {	 
    	int ticketPrice=tickets*200;
    	return ticketPrice;
    	}
    
    public double bookTicket(int tickets,boolean isPremium) {
    	
    	if(isPremium==true) {
    		ticketPrice=tickets*350;
    	}else {
    		ticketPrice=tickets*200;
    	}
    	return ticketPrice;
    }
    
    public double  bookTicket(int tickets,boolean isPremium,int discount) {  	
    	bookTicket(tickets,isPremium);
    	discountAmount = ticketPrice*discount/100;
    	finalTicketPrice=ticketPrice-discountAmount;
    	return finalTicketPrice;
    	} 
}
