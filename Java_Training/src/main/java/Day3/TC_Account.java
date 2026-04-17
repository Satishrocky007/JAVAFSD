package Day3;

public class TC_Account {
	private int accNum;
	protected double balance;
	private TC_Person accHolder;

	public TC_Account(int accNum, TC_Person accHolder, double balance) {
		this.accNum = accNum;
		this.accHolder = accHolder;
		this.balance = balance;
	}

	public void deposit(double amount) {
		balance = balance + amount;
	}

	public void withdraw(double amount) {
		if (balance - amount >= 100) {
			balance = balance - amount;
		} else {
			System.out.println("Minimum balance 500 required");
		}
	}

	public double getBalance() {
		return balance;
	}

	public String toString() {
		return accNum + "  " + accHolder.getName() + " " + balance;
	}
}
