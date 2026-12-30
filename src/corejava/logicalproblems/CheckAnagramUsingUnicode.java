package corejava.logicalproblems;

public class CheckAnagramUsingUnicode {

	public static void main(String[] args) {
		String s1="pea";
		String s2="ape";
		
		if(s1.length()!=s2.length()) {
			System.out.println("Not Anogram");
			return;
		}
		
		int[] arr=new int[256];
		for(int i=0;i<s1.length();i++) {
			arr[s1.charAt(i)]++;
			arr[s2.charAt(i)]--;
		}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				System.out.println("Not Anogram");
				return;
			}	
		}
		System.out.println("Anogram");
	}
}
