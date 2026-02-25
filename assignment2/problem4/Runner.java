package assignment2.problem4;

public class Runner {

	public static void main(String[] args) {
		BankAccount b= new BankAccount(10000);
		BankAccount.Transaction t=new BankAccount.Transaction();
		b.viewBalance();
		t.deposit(500);
		b.viewBalance();
		t.withdraw(1000);
		b.viewBalance();
		
	}

}

