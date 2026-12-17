package autowiring;

public class Cart {
	private int noOfItems;
	private Product product;
	
	public Cart() {
		
	}

	public int getNoOfItems() {
		return noOfItems;
	}

	public void setNoOfItems(int noOfItems) {
		this.noOfItems = noOfItems;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		System.out.println("conatiner product injected into cart using setter method");
		this.product = product;
	}

	public Cart(int noOfItems, Product product) {
		super();
		this.noOfItems = noOfItems;
		this.product = product;
	}
	
}
