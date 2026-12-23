package corejava.oop.polymorphism;

class BankAccountMain {

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount("Pavi");
        BankAccount b2 = new BankAccount("Ravi", "Savings");
        BankAccount b3 = new BankAccount("Priya", "Current", 10000);

        b1.display();
        b2.display();
        b3.display();
    }
}
