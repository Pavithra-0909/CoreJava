package corejava.collections.linkedlist;
import java.util.*;

public class TrainCoachManagement {

	public static void main(String[] args) {
		LinkedList<String> coach = new LinkedList<String>();
		coach.add("D1");
		coach.add("D2");
		coach.add("D3");
		coach.add("D4");
		coach.add("D5");
		coach.add("D6");
		
		System.out.println("Train Coaches: "+coach);
		
		coach.addFirst("Sleeper 1");
		System.out.println("Adding Train Coaches from Beginning: "+coach);
		
		coach.addLast("AC-1");
		System.out.println("Adding Train Coaches from Last: "+coach);
		
		coach.removeFirst();
		System.out.println("Removing Train Coaches from Beginning: "+coach);
		
		coach.removeLast();
		System.out.println("Removing Train Coaches from Last: "+coach);
	}

}
