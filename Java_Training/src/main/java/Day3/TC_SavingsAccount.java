package Day3;

public class TC_SavingsAccount extends TC_Account{
	public TC_SavingsAccount(int accNum,TC_Person accHolder,double balance)
	{
		super(accNum,accHolder,balance);
	}
	
public void withdraw(double amount)
{
	if(balance>=amount+500)
	{
		balance-=amount;
	}
	else
	{
		System.out.println("Minimum balance of 500 should be maintained");
	}
}
}

