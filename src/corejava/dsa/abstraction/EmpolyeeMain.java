package corejava.dsa.abstraction;

public class EmpolyeeMain {

	public static void main(String[] args) {
		Employee dev = new Developer(101,"Pavithra",50000);
		Employee manager= new Manager(102,"Pavi",100000);
		Employee test = new Tester(103,"Pallavi",40000);
		
		dev.display();
		dev.work();
		
		manager.display();
		manager.work();
		
		test.display();
		test.work();
		

	}

}
