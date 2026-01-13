package ExpBasics;

public class MinimumBalanceException {
	public static void main(String[]args) {
		int amount = 500;
		int balance = 1000;
		int minibalance = 1000;
		try {
			 // condition
		if(amount>= balance-minibalance){
			// exception
			throw new InvalidAgeExp ("Invalid Withdraw!");
			
		}

		// normal flow
		System.out.println("Valid Withdraw!");
balance-= amount;
System.out.println("Available Balance: "+ balance);
		 }
		    catch( Exception  ob) {
		    	
		    	ob.printStackTrace();
		    }

			}	
		
	}
class MinimumBalanceExp extends RuntimeException{
	
	public MinimumBalanceExp (String msg) {
		super(msg);
		
	}
	
	
	
	
}
