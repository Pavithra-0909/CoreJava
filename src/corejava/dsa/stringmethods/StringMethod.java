package corejava.dsa.stringmethods;

public class StringMethod {

	public static void main(String[] args) {
		String n1="Pavithra";
		String n2 = new String("Gollapalli");
		String n3= new String("Software Developer");
		
		System.out.println(n1==n2);
		System.out.println(n2.equals(n3));
		System.out.println(n1.charAt(0));
		System.out.println(n1.codePointAt(1));
				
	}

}
