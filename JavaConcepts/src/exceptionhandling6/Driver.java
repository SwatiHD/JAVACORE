package exceptionhandling6;

public class Driver {

	public static void main(String[] args) {
		PaymentMgt mgt = new PaymentMgt();
		try {
			mgt.doPayment("343225237092", 1200);
		} catch (FundTransferException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
