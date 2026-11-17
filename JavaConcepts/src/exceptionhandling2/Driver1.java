package exceptionhandling2;

public class Driver1 {

	public static void main(String[] args) {
		Account acc= new Account();
		String accNo=null;
		String[] addr= {"BTM Bangalore","PJnagar"};
		acc.activateAcc(accNo,addr);
		

	}

}

class Account{
	void activateAcc(String accNo, String[] addr) {
		System.out.println("Account.activateAcc() START");
		validateAccDetails(accNo,addr);
		System.out.println("Account.activateAcc() END");
	}
	
	boolean validateAccDetails(String accNo, String[] addr){
		System.out.println("Account.validateAccDetails()STart");
		
		
		System.out.println("Account.validateAccDetails()END");
		boolean isBooleanValid= false;
		try {
			String newVal=addr[4];
			boolean isValid= accNo.startsWith("SBI");
			int amount= 100/0;
		}catch(NullPointerException e) {
			System.out.println("value is null");
			e.printStackTrace();
		
		}catch(ArithmeticException e) {
			System.out.println("devide by zero");
			e.printStackTrace();
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("trying to access invalid index");
			e.printStackTrace();
		}
		return true;
	}
}
