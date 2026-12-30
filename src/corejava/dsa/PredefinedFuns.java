package corejava.dsa;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Supplier;


public class PredefinedFuns {

	public static void main(String[] args) {
		Predicate<Integer> p = n -> n % 2 == 0;
		System.out.println(p.test(35));
		System.out.println(p.test(30));
		System.out.println(p.test(32));
		
		String[] names = {"Pavithra","Arnavi","Arnav","Avi"};
		
		Predicate<String> p1= name -> name.length()>8;
		for(String str:names) {
			if(p1.test(str)) {
				System.out.println(str);
			}
		}
		
		//add,or,negete
		Predicate<Integer> p2 = n -> n > 10;
		Predicate<Integer> p3 = n -> n % 2 == 0;
		System.out.println(p2.and(p3).test(20));
		System.out.println(p2.or(p3).test(2));
		System.out.println(p2.negate().test(2));
		
		//Function:input,output-->produce result
		
		Function<Integer,Integer> f1=val->val*val;
		System.out.println(f1.apply(2));
		System.out.println(f1.apply(22));
		System.out.println(f1.apply(24));
		
		//String--->Integer
		Function<String,Integer> f2 = st->st.length();
		System.out.println(f2.apply("Pavithra"));
		System.out.println(f2.apply("Pavi"));
		System.out.println(f2.apply("Pavihra G"));
		
		Function<String,Integer> f3 = r -> Integer.parseInt(r);
		System.out.println(f2.apply("800"));
		System.out.println(f2.apply("200"));
		System.out.println(f2.apply("400"));
		//String---String
		Function<String,String> f4 = sr -> sr.toUpperCase();
		System.out.println(f4.apply("pavithra"));
		System.out.println(f4.apply("pavi"));
		//Consumer---Not return Anything
		Consumer<String> c1=c->System.out.println(c);
		c1.accept("Welcome to India");
		Consumer<String> c2=emp->System.out.println("Name is: "+emp);
		c2.accept("Rina");
		c2.accept("Arjun");
		//Supplier-->Not produce any result---Passing objects
		Supplier<Date> s1=()->new Date();
		System.out.println(s1.get());
		//OTP
		Supplier<String> s2=()->{
			String otp="";
			for(int i=0;i<6;i++) {
				otp=otp+(int)(Math.random()*10);
			}
			return otp;
		};
		System.out.println(s2.get());
	}

}
