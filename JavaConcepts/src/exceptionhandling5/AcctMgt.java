package exceptionhandling5;

public class AcctMgt {
	String AccNo;
	
	public void openAcct(String AccNo) {
		System.out.println("AcctMgt.createAcct() START");
		createAcct("33455600");
		System.out.println("AcctMgt.createAcct() END");
	}
	
	private void createAcct(String AccNo) {
		System.out.println("AcctMgt.createAcct() START");
		try {
			checkStatus(null);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("AcctMgt.createAcct()END");
	}
	
	private boolean checkStatus(String AccNo) throws Exception
	{
		try {
		AccNo.startsWith("SBI");
		}catch(Exception e) {
			throw new Exception("Account no doesnot start with SBI");
		}
		return false;
	}
}
