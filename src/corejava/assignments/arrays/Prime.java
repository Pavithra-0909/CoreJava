package corejava.assignments.arrays;

public class Prime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a[]={13,4,56,32,99,11};
	        for(int i=0;i<a.length;i++) {
	            int count=0;
	            for(int j=1;j<=a[i];j++) {
	                if(a[i]%j==0) {
	                    count++;
	                }
	            }
	            if(count==2) {
	                System.out.print(a[i]+" ");
	            }
	        }

	}

}
