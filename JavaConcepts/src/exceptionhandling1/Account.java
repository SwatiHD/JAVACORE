package exceptionhandling1;

public class Account {
	

	public static void main(String[] args) {
		Account account= new Account();
		System.out.println("Account.main()----START");
		account.doSomething();

	}
	
	public void doSomething() {
		System.out.println("Account.doSomething()====START");
		String name=null;
		int amount=100;
		
		try {
			amount=amount/0;
			System.out.println("NPE"+name.length());
			System.out.println("Account.doSomething()++++try");
			
			
		}catch(NullPointerException e) {
			System.out.println("null");
			e.printStackTrace();
		}catch(ArithmeticException e) {
			System.out.println("arithemntic");
			e.printStackTrace();
		}
	}

}
