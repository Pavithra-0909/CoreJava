package corejava.oop.polymorphism;


class StudentMain {

    public static void main(String[] args) {

        Student s1 = new Student("Pavi");
        Student s2 = new Student("Ravi", "Java");
        Student s3 = new Student("Priya", "Python", 25000);

        s1.display();
        s2.display();
        s3.display();
    }
}
