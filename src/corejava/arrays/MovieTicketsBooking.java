package corejava.arrays;

public class MovieTicketsBooking {

	public static void main(String[] args) {
		int[][] seats= {
				{1,0,0,0},
				{0,1,1,1},
				{1,1,1,1},
				{0,1,0,1}
		};
		
		for(int i=0;i<seats.length;i++) {
			
			for(int j=0;j<seats[i].length;j++) {
				if(seats[i][j]==1) {
					System.out.print("Ticket Booked ");
				}else {
					System.out.print("Seat Available ");
				}
			}
			System.out.println(" ");
		}

	}

}
