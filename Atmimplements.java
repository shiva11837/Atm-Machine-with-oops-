package atm;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
public class Atmimplements implements AtmInterface{
	Atm atm = new Atm();
	Map<Double,String> ministate = new HashMap<>();
	public void viewBalance() {
		System.out.println("your balance is :"+ atm.getBalance());
	}
	@Override
	public void withdraw(double amount) {
		if(amount%500==0) {
			if(amount<=atm.getBalance()) {
				atm.setBalance(atm.getBalance()-amount);
				ministate.put(amount, "withdrawamount");
				viewBalance();
			}
		}
		else {
			System.out.println("enter amount in terms 500 notes");
		}
	}
	@Override
	public void deposit(double amount) {
		System.out.println("amount deposited amount is:"+ atm.getDeposit());
		atm.setBalance(atm.getBalance()+amount); 
		ministate.put(amount,"deposited amount sucessfully");
		viewBalance();
	}
	@Override
	public void viewministatement() {
		Set<Double> set=ministate.keySet();
		for(Double d:set) {
			System.out.println(d+"="+ministate.get(d));
		}
	}

}
