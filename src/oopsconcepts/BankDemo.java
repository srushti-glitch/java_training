package oopsconcepts;

class SharedBankAccount {

    private int balance = 1000;

    synchronized void withdraw(int amount) {

        if (balance >= amount) {

            System.out.println(
                    Thread.currentThread().getName()
                    + " withdrawing " + amount);

            balance -= amount;

            System.out.println(
                    "Remaining Balance : " + balance);
        } else {
            System.out.println(
                    Thread.currentThread().getName()
                    + " - Insufficient Balance");
        }
    }
}

class Customer extends Thread {

    SharedBankAccount account;

    Customer(SharedBankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        account.withdraw(700);
    }
}

public class BankDemo {

    public static void main(String[] args) {

        SharedBankAccount account = new SharedBankAccount();

        Customer c1 = new Customer(account);
        Customer c2 = new Customer(account);

        c1.setName("Customer-1");
        c2.setName("Customer-2");

        c1.start();
        c2.start();
    }
}