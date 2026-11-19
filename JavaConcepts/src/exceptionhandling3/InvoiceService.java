package exceptionhandling3;

public class InvoiceService {
	public void generateInvoice() {
		try {
			connectDB();
			String name=null;
			name.lastIndexOf("e");
			System.out.println("accessing index");
			closeDB();
		}catch(Exception e) {
			System.out.println("nullpointer exception");
			e.printStackTrace();
		}finally //mandatory executable block with exception or without exception
		{
			System.out.println("Im inside finally block");
		}
	}
	
	private void connectDB() {
		System.out.println("connecting to db");
	}
	
	private void closeDB() {
		System.out.println("closing db");
	}
}

