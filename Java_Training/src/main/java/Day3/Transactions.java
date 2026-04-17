package Day3;

public class Transactions {

	public static void main(String[] args) {
		TC_Person smith = new TC_Person("Smith",30);
		TC_Person kathy = new TC_Person("Kathy",28);
		
		TC_Account acc1=new TC_SavingsAccount(1234, smith, 2000);
		TC_Account acc2=new TC_SavingsAccount(5678,kathy,3000);
		
	acc1.deposit(2000);
	acc2.withdraw(2000);
	
	System.out.println(acc1);
	System.out.println(acc2);
	}

}
