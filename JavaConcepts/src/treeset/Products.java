package treeset;

public class Products implements Comparable<Products>{
	String productName;
	String productType;
	
	Products(String productName, String productType){
		this.productName= productName;
		this.productType=productType;
	}

	@Override
	public int compareTo(Products o) {
		
		
//		System.out.println("comparing(new)"+ this.productName +" "+ "existing product"+ o.productName);
//		System.out.println("result is : "+ this.productName.compareTo(o.productName));
//		return this.productName.compareTo(o.productName);
		
		int result = this.productName.compareTo(o.productName);
		if(result==0) {
			return this.productType.compareTo(o.productType);
		}
		return this.productName.compareTo(o.productName);
	}
	
	
}
