package springconcept;

public class Address {
	private String Location;
	private int pincode;
	public String getLocation() {
		return "Location";
	}
	public void setLocation(String location) {
		Location = location;
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public void printMyAddress() {
		System.out.println("Address.printMyAddress()");
		
	}
	
	
}
