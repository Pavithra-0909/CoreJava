package corejava.fundamentals.operators.incrementanddecrement;

public class MixedIncrementDecrement {

	public static void main(String[] args) {
		
		int num1=10,num2=20;
		System.out.println("------1------");
		System.out.println("Before:");
		System.out.println(num1);
		System.out.println(num2);
		int num3= num1++ + ++num2 + --num1 + num2--;
		System.out.println("After:");
		System.out.println(num1);
		System.out.println(num2);
		System.out.println("Result:");
		System.out.println(num3);
		

		int num4=5,num5;
		System.out.println("------2------");
		System.out.println("Before:");
		System.out.println(num4);
		num5 = num4++ + ++num4 + num4++ + --num4;
		System.out.println("After:");
		System.out.println(num4);
		System.out.println("Result:");
		System.out.println(num5);
		
		
		int num6=8,num7=6;
		System.out.println("------3------");
		System.out.println("Before:");
		System.out.println(num6);
		System.out.println(num7);
		int num8 = ++num6 + num7++ - --num6 + ++num7;
		System.out.println("After:");
		System.out.println(num6);
		System.out.println(num7);
		System.out.println("Result:");
		System.out.println(num8);
		
		
		int num9=15,num10=10;
		System.out.println("------4------");
		System.out.println("Before:");
		System.out.println(num9);
		System.out.println(num10);
		int num11 = num9-- + ++num10 + --num9 - num10++;
		System.out.println("After:");
		System.out.println(num9);
		System.out.println(num10);
		System.out.println("Result:");
		System.out.println(num11);
		
		int num12=4;
		System.out.println("------5------");
		System.out.println("Before:");
		System.out.println(num12);
		int num13= num12++ + num12++ + ++num12 + --num12;
		System.out.println("After:");
		System.out.println(num12);
		System.out.println("Result:");
		System.out.println(num13);
		
		int num14=25,num15=15;
		System.out.println("------6------");
		System.out.println("Before:");
		System.out.println(num14);
		System.out.println(num15);
		int num16 = ++num14 + num15-- + --num14 + ++num15 + num14++;
		System.out.println("After:");
		System.out.println(num14);
		System.out.println(num15);
		System.out.println("Result:");
		System.out.println(num16);
		
		int num17=12;
		System.out.println("------7------");
		System.out.println("Before:");
		System.out.println(num17);
		int num18= --num17 + num17++ + ++num17 + num17--;
		System.out.println("After:");
		System.out.println(num17);
		System.out.println("Result:");
		System.out.println(num18);
		
		int num19=2,num20=3;
		System.out.println("------8------");
		System.out.println("Before:");
		System.out.println(num19);
		System.out.println(num20);
		int num21= num19++ * ++num20 + --num19 * num20--;
		System.out.println("After:");
		System.out.println(num19);
		System.out.println(num20);
		System.out.println("Result:");
		System.out.println(num21);
		
		int num22=30,num23=20;
		System.out.println("------9------");
		System.out.println("Before:");
		System.out.println(num22);
		System.out.println(num23);
		int num24= num22-- - --num23 + ++num22 + num23++;
		System.out.println("After:");
		System.out.println(num22);
		System.out.println(num23);
		System.out.println("Result:");
		System.out.println(num24);
		
		int num25=7;
		System.out.println("------10------");
		System.out.println("Before:");
		System.out.println(num25);
		int num26= ++num25 + num25++ + --num25 + num25--;
		System.out.println("After:");
		System.out.println(num25);
		System.out.println("Result:");
		System.out.println(num26);
		
		int num27=5,num28=8,num29=10;
		System.out.println("------11-----");
		System.out.println("Before:");
		System.out.println(num27);
		System.out.println(num28);
		System.out.println(num29);
		int num30= num27++ + ++num28 + num29-- - --num27 + ++num29;
		System.out.println("After:");
		System.out.println(num27);
		System.out.println(num28);
		System.out.println(num29);
		System.out.println("Result:");
		System.out.println(num30);
		
		int num31=5,num32=10,num33=15;
		System.out.println("------12-----");
		System.out.println("Before:");
		System.out.println(num31);
		System.out.println(num32);
		System.out.println(num33);
		int num34= num31++ + ++num32 + num33-- + --num31 + num32++ - ++num33 + num31-- + --num32;
		System.out.println("After:");
		System.out.println(num31);
		System.out.println(num32);
		System.out.println(num33);
		System.out.println("Result:");
		System.out.println(num34);
		
		int num35=1;
		System.out.println("------13------");
		System.out.println("Before:");
		System.out.println(num35);
		int num36= num35++ + ++num35 + num35++ + --num35 + num35-- + ++num35;
		System.out.println("After:");
		System.out.println(num35);
		System.out.println("Result:");
		System.out.println(num36);	
	}

}
