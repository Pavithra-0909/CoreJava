package corejava.fundamentals.loops;
import java.util.Scanner;
public class FibonacciSeries {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number of terms: ");
	        int num=sc.nextInt();
	        int first_term=0;
	        int second_term=1;
	        for(int i=1;i<=num;i++) {
	            System.out.print(first_term+ " ");
            int next_term=first_term+second_term;
	            first_term=second_term;
	            second_term=next_term;
	        }
            sc.close();
	}

}
