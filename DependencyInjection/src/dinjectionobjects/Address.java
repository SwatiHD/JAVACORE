package dinjectionobjects;

public class Address {
	private int pincode;
	private String city;
	private String country;
	
	
	public Address() {
		System.out.println("Address is created");
	}
	public int getPincode() {
		return pincode;
	}
	public void setPincode(int pincode) {
		this.pincode = pincode;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	public void getAddressInfomration() {
		System.out.println("Address is"+ pincode+","+city+","+country);
	}
	@Override
	public String toString() {
		return "Address [pincode=" + pincode + ", city=" + city + ", country=" + country + "]";
	}
	
}
