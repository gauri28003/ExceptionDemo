package ExpBasics;

public class VoterEligibleException {
	
	public static void main(String[]args) {
int age = 12;
    try {
	 // condition
if(age<=18) {
	// exception
	throw new VoterEligibleExp ("Is Not Eligible");
	
}

// normal flow
System.out.println("Is Eligible");

 }
    catch( Exception  ob) {
    	
    	ob.printStackTrace();
    }

	}
}
// my exception
class VoterEligibleExp extends RuntimeException{
	
	public VoterEligibleExp(String msg) {
		super(msg);
		
	}
	
	
	
	
}