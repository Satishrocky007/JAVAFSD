package Day3;

class Bankaccount {

	private double balance;

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void deposit(double amount) {
		balance += amount;
	}
}

public class TC_Encapsulation {

	public static void main(String[] args) {
		Bankaccount b = new Bankaccount();
		b.setBalance(1000);
		b.deposit(400);
		System.out.println(b.getBalance());
	}

}
