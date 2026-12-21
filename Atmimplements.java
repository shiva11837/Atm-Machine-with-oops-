package atm;

public class Atmimplements implements AtmInterface{
	Atm atm = new Atm();
	public void viewBalance() {
		System.out.println("your balance is :"+ atm.getBalance());
	}

	@Override
	public void withdraw(double amount) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deposit(double amount) {
		System.out.println("amount deposited amount is:"+ atm.getDeposit());
		atm.setBalance(atm.getBalance()+amount); 	
	}

	@Override
	public void viewministatement() {
		// TODO Auto-generated method stub
		
	}

}
