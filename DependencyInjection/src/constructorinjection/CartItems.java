package constructorinjection;

import java.util.List;

public class CartItems {
	private String name;
	private List<String> itemNames;
	
	public CartItems() {
		System.out.println("CartItems objct created with no args");
	}

	public CartItems(String name, List<String> itemNames) {
		System.out.println("CartItems objct created with 2 args");
		this.name = name;
		this.itemNames = itemNames;
	}

	public CartItems(String name) {
		System.out.println("CartItems objct created with name args");
		super();
		this.name = name;
	}

	public CartItems(List<String> itemNames) {
		System.out.println("CartItems objct created with list args");
		super();
		this.itemNames = itemNames;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<String> getItemNames() {
		return itemNames;
	}

	public void setItemNames(List<String> itemNames) {
		this.itemNames = itemNames;
	}
	
	
}
