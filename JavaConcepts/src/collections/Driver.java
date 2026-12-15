package collections;

public class Driver {

	public static void main(String[] args) {
		
		//store data -->container box which holds the integer values
		int price[] = { 400,5500,332,5555,6666,856,7777,99};
		
		//process data
		for(int i=0;i<price.length;i++) {
			int currentPrice = price[i];
			
			if(currentPrice>1000) {
				System.out.println("the values are :"+ currentPrice);
			}
			
		}
	
	
	}

}
