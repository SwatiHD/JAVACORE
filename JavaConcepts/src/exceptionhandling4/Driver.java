package exceptionhandling4;

public class Driver {

	public static void main(String[] args) {
		Driver driver= new Driver();
		int res= driver.calculateDiscount(100, 10);
		System.out.println("the final amount is :"+res);

	}
	
	private int calculateDiscount(int amount, int disc) {
		int finalAmt=0;
		try {
			finalAmt= amount -(amount * disc)/100;
			//return finalAmt;// return value is decided already
		}catch(Exception e) {
			System.out.println("some exception");
			e.printStackTrace();
		}finally {
			finalAmt=110;
		//	return finalAmt;//overrides finalAmt of try block finalAmt and again returning new value
		}
		return finalAmt;//doesnot override
	}

}
