package corejava.oop.encapsulation;

public class CalculateOverdue {

	private int bookId;
	private int overDueDays;
	
	public void setbookId(int bookId) {
		this.bookId=bookId;
	}
	public int getbookId() {
		return bookId;
	}
	
	public void setoverDueDays(int overDueDays) {
		this.overDueDays=overDueDays;
	}
	public int getoverDueDays() {
		return overDueDays;
	}
	
	public int checkFine(int fine) {
	    if (fine>1000) {
	        return 1000;
	    }else{
	        return fine;
	    }
	}
	
	public int fineByDays(int days) {
		int fine=days*5;
		return checkFine(fine);
	}
	
	public int fixedFine() {
		int fine=10;
		return checkFine(fine);
	}
	
	public int fineByDaysPlusFixed(int days){
	    int fine=(days*5)+10;
	    return checkFine(fine);
	} 

}
