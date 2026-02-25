package assignment2.problem4;

public class BankAccount{
	 private static double balance;
	public BankAccount(double balance) {
		BankAccount.balance=balance;
	}
	
	 
	static class Transaction{
		
		public void deposit(int amt)
		{
			balance+=amt;
		}
		public void withdraw(int amt)
		{
			if(balance-500>=amt)
			{
				balance-=amt;
			}
			else {
				System.out.println("Insufficient Balance !");
			}
		}
		
	}
	public void viewBalance() {
		System.out.println(balance);
	}
}
