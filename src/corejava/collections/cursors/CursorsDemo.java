package corejava.collections.cursors;
import java.util.*;

public class CursorsDemo {

	public static void main(String[] args) {
		ArrayList<String> listStrings= new ArrayList<>();
		listStrings.add("java");
		listStrings.add("java");
		listStrings.add("python");
		listStrings.add("c");
		listStrings.add("javascript");

		Iterator<String> it=listStrings.iterator();
		while(it.hasNext()) {
			String s=it.next();

		}

		ArrayList<Integer> listIntegers= new ArrayList<>();
		listIntegers.add(10);
		listIntegers.add(20);
		listIntegers.add(30);
		listIntegers.add(40);

		ListIterator<Integer> lt1 =listIntegers.listIterator();

		ListIterator<Integer> lt2 =listIntegers.listIterator(listIntegers.size());
		System.out.println("Forward Direction");
		while(lt1.hasNext()) {
			System.out.println(lt1.next());
		}

		System.out.println("Backward Direction");
		while(lt2.hasPrevious()) {
			System.out.println(lt2.previous());
		}




	}

}
