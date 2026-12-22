package corejava.assignments.arrays;
import java.util.Scanner;
public class MissingNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
        int a[]={22,17,4,66,8,2,87};
        for(int i=1;i<=100;i++) {
            int count=0;
            for(int j=0;j<a.length;j++) {
                if(i==a[j]) {
                    count++;
                    break;
                }
            }
            if(count==0) {
                System.out.print(i+" ");
            }
        }
        sc.close();
	}
}
