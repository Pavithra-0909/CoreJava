package corejava.fundamentals.loops;

public class PrintEvenfrom1to50 {

	public static void main(String[] args) {
		System.out.println("Even Numbers from 1 to 50");
		for(int i=0;i<=50;i++) {
			if(i%2==0) {
				System.out.print(i+" ");
			}
		}

	}

}
