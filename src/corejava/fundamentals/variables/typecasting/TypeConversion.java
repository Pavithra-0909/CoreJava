package corejava.fundamentals.variables.typecasting;
import java.util.Scanner;
public class TypeConversion {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("1.Enter a DOUBLE value: ");     
		double d=sc.nextDouble();
		int i=(int)d;
		System.out.println("Type conversion of the given DOUBLE value to INTEGER value= "+i);
		
		
		
		System.out.print("2.Enter an INTEGER value: ");
		int i1=sc.nextInt();
		double d1=i1;
		System.out.println("Type conversion of the given INTEGER value to DOUBLE value= "+d1);
		
		
		
		System.out.print("3.Enter a FLOAT value: ");
		float f=sc.nextFloat();
		long l=(long)f;
		System.out.println("Type conversion of the given FLOAT value to LONG value= "+l);
		
		
		
		System.out.print("4.Enter a LONG value: ");
		long l1=sc.nextLong();
		short s=(short)l1;
		System.out.println("Type conversion of the given LONG value to SHORT value= "+s);
		
		
		
		System.out.print("5.Enter a CHARACTER: ");
		char ch=sc.next().charAt(0);
        int i2=ch;
        System.out.println("ASCII value of the given CHARACTER: "+i2);
        
        System.out.print("6.Enter an ASCII value: ");
        int i3=sc.nextInt();
        char ch1=(char)i3;
        System.out.println("CHARACTER of the given ASCII value: "+ch1);
        
        
        
        System.out.print("7.Enter a DOUBLE value: ");
        double d2=sc.nextDouble();
        byte b=(byte)d2;
        System.out.println("BYTE of the given DOUBLE value: "+b);
        
        
        System.out.print("8.Enter an INTEGER value: ");
        int i4=sc.nextInt();
        char ch2=(char)i4;
        System.out.println("CHAR VALUE of the given INTEGER value: "+ch2);
        
        
        
        System.out.print("9.Enter a LONG INTEGER value: ");
        long l2=sc.nextLong();
        byte b1=(byte)l2;
        System.out.println("BYTE VALUE of the given LONG  value: "+b1);
        
        
        System.out.print("10.Enter FIRST BYTE value: ");
        byte b2=sc.nextByte();
        System.out.print("Enter SECOND BYTE value: ");
        byte b3=sc.nextByte();
        
        int i5=b2+b3;
        System.out.println("Addition of the two byte values(INTEGER RESULT): "+i5);
        sc.close();    
	}
}
