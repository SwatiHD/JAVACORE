package exceptionhandling6;

public class PaymentMgt {
	public void doPayment(String account, int amount) throws FundTransferException {
		System.out.println("PaymentMgt.doPayment() START");
		try {
			checkBalance(account, amount);
		}catch(InsuffiecientBalException e)
		{
			throw new FundTransferException("the account is not havong enough"
					+ " balance Or account is opened recently.."
					+ "wait 24 hrs");
		}finally {
		
		System.out.println("PaymentMgt.doPayment() END");
		}
		
	}
	
	public boolean checkBalance(String account, int amount) {
		boolean checkstatusbalance= false;
		int balance= 1000;
		if(amount >balance) {
			// insufficient balance
			throw new InsuffiecientBalException("balance is not suffucient to tanfser"); // this is unchecked no need to use throws but u can
		}
		else {
			// can transfer funds
			checkstatusbalance = true;
			
		}
		return checkstatusbalance;
	}
}
