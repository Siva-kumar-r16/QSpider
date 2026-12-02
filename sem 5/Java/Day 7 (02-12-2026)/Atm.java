package pec.sem_5.day7;

public class Atm{
	
	private int balance;
	public int getBalance() {
		return balance;
	}
	
	public void setBalance(int balance) {
		
		if(balance>0)
			this.balance=balance;
		
		else
			System.out.println("Invalid amount");
	}
}