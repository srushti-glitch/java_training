package oopsconcepts;


	
	
	class BankAccount {
	    private double balance;

	    public void deposit(double amount) {
	        balance += amount;
	    }

	    public void withdraw(double amount) {
	        if(amount <= balance) {
	            balance -= amount;
	        }
	    }

	    public double getBalance() {
	        return balance;
	    }
	}

	public class Encapsulation_bank {
	    public static void main(String[] args) {
	        BankAccount b = new BankAccount();

	        b.deposit(1000);
	        b.withdraw(300);

	        System.out.println("Balance: " + b.getBalance());
	    }
	}


