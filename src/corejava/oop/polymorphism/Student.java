package corejava.oop.polymorphism;

public class Student {
	  String name;
	    String course;
	    double fee;

	    Student(String name) {
	        this.name = name;
	    }

	    Student(String name, String course) {
	        this.name = name;
	        this.course = course;
	    }

	    Student(String name, String course, double fee) {
	        this.name = name;
	        this.course = course;
	        this.fee = fee;
	    }

	    void display() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Course: " + course);
	        System.out.println("Fee: " + fee);
	        System.out.println("----------------");
	    }
}
