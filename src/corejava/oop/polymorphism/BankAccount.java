package corejava.oop.polymorphism;


class BankAccount {

    String name;
    String accountType;
    double deposit;

    BankAccount(String name) {
        this.name = name;
    }

    BankAccount(String name, String accountType) {
        this.name = name;
        this.accountType = accountType;
    }

    BankAccount(String name, String accountType, double deposit) {
        this.name = name;
        this.accountType = accountType;
        this.deposit = deposit;
    }

    void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Account Type: " + accountType);
        System.out.println("Initial Deposit: " + deposit);
        System.out.println("----------------");
    }
}
